package com.voidjam.wmc.port.orb;

import java.util.UUID;
import com.voidjam.wmc.port.deviltrigger.DevilTrigger;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "wmc")
public final class OrbProgress {
    private static final String KEY = "wmc.orbs";
    private static final UUID HEALTH_ID = UUID.fromString("d48aec9c-d21c-4cc0-afc5-5c6256a7e043");

    private static CompoundTag data(ServerPlayer player) {
        return player.getPersistentData().getCompound(KEY);
    }
    public static long red(ServerPlayer player) { return Math.max(0, data(player).getLong("red")); }
    public static int gold(ServerPlayer player) { return Math.max(0, data(player).getInt("gold")); }
    public static int blue(ServerPlayer player) { return Math.max(0, data(player).getInt("blue")); }
    public static int purple(ServerPlayer player) { return Math.max(0, data(player).getInt("purple")); }
    public static int capacity(ServerPlayer player, int base) {
        return (int)Math.min(999L, (long)base + 25L * purple(player));
    }

    private static void save(ServerPlayer player, CompoundTag tag) {
        player.getPersistentData().put(KEY, tag);
    }
    private static int add(int value, int increment) {
        return (int)Math.min(Integer.MAX_VALUE, (long)value + increment);
    }
    private static void applyHealth(ServerPlayer player) {
        var attribute = player.getAttribute(Attributes.MAX_HEALTH);
        if (attribute == null) return;
        int bonus = Math.min(1004, blue(player));
        var existing = attribute.getModifier(HEALTH_ID);
        if (existing != null && existing.getAmount() == bonus) return;
        attribute.removeModifier(HEALTH_ID);
        if (bonus > 0) attribute.addPermanentModifier(new AttributeModifier(
            HEALTH_ID, "WMC Blue Orb max health", bonus, AttributeModifier.Operation.ADDITION));
    }
    public static void collect(ServerPlayer player, OrbKind kind, int amount) {
        if (amount <= 0) return;
        CompoundTag tag = data(player);
        switch (kind) {
            case RED -> {
                long balance = red(player);
                tag.putLong("red", balance > Long.MAX_VALUE - amount ? Long.MAX_VALUE : balance + amount);
            }
            case GREEN -> player.heal(6F * amount);
            case WHITE -> DevilTrigger.grantCharge(player, 50.0 * amount);
            case BLUE -> tag.putInt("blue", add(blue(player), amount));
            case PURPLE -> tag.putInt("purple", add(purple(player), amount));
            case GOLD -> tag.putInt("gold", add(gold(player), amount));
        }
        save(player, tag);
        if (kind == OrbKind.BLUE) applyHealth(player);
        if (kind == OrbKind.PURPLE) DevilTrigger.refreshCapacity(player);
        OrbNetwork.sync(player);
    }

    /** Atomically spend the collected currency for future merchant integrations. */
    public static boolean spendRed(ServerPlayer player, long cost) {
        if (cost < 0 || red(player) < cost) return false;
        CompoundTag tag = data(player);
        tag.putLong("red", red(player) - cost);
        save(player, tag);
        OrbNetwork.sync(player);
        return true;
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void revive(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.isSpectator() || gold(player) == 0) return;
        CompoundTag tag = data(player);
        tag.putInt("gold", gold(player) - 1);
        save(player, tag);
        event.setCanceled(true);
        player.setHealth(player.getMaxHealth());
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 600, 1));
        player.invulnerableTime = 20;
        DevilTrigger.grantCharge(player, DevilTrigger.meter(player).capacity());
        OrbNetwork.sync(player);
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void clone(PlayerEvent.Clone event) {
        if (event.getEntity() instanceof ServerPlayer player
            && event.getOriginal() instanceof ServerPlayer original) {
            save(player, data(original).copy());
            applyHealth(player);
            if (event.isWasDeath()) player.setHealth(player.getMaxHealth());
        }
    }
    @SubscribeEvent public static void login(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) { applyHealth(player); OrbNetwork.sync(player); }
    }
    @SubscribeEvent public static void respawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) { applyHealth(player); OrbNetwork.sync(player); }
    }
    @SubscribeEvent public static void dimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) OrbNetwork.sync(player);
    }
    private OrbProgress() {}
}

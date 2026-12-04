package com.voidjam.wmc.port.deviltrigger;

import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public final class DevilTrigger {
    private static final String KEY = "occ.devil_trigger";
    private static final UUID DAMAGE_ID = UUID.fromString("e5bcd7e3-1f42-44cc-adb8-7dcb763911e0");
    private static final UUID SPEED_ID = UUID.fromString("660c309b-8d42-4775-8e78-1b73476ab3ae");

    public static DevilTriggerMeter meter(ServerPlayer player) {
        CompoundTag tag = player.getPersistentData().getCompound(KEY);
        return new DevilTriggerMeter(tag.getDouble("charge"), tag.getBoolean("active"), tag.getInt("elapsed"),
            com.voidjam.wmc.port.orb.OrbProgress.capacity(player, DevilTriggerSettings.get(player.getServer()).capacity()));
    }
    public static void refreshCapacity(ServerPlayer player) {
        var state = meter(player);
        save(player, state);
        attributes(player, state.active());
        DevilTriggerEquipment.update(player, state.active());
        DevilTriggerNetwork.syncTracking(player);
    }
    private static void save(ServerPlayer player, DevilTriggerMeter state) {
        CompoundTag tag = new CompoundTag();
        tag.putDouble("charge", state.charge());
        tag.putBoolean("active", state.active());
        tag.putInt("elapsed", state.elapsed());
        player.getPersistentData().put(KEY, tag);
    }
    public static void grantCharge(ServerPlayer player, double amount) {
        var state = meter(player);
        state.grantCharge(amount);
        save(player, state);
        DevilTriggerNetwork.syncTracking(player);
    }
    public static boolean toggle(ServerPlayer player) {
        if (!player.isAlive() || player.isSpectator()) return false;
        var state = meter(player);
        if (!state.toggle()) return false;
        save(player, state);
        attributes(player, state.active());
        DevilTriggerEquipment.update(player, state.active());
        DevilTriggerNetwork.syncTracking(player);
        return true;
    }
    private static void attributes(ServerPlayer player, boolean active) {
        boolean sin = active && SinDevilTrigger.hasSword(player);
        double damageBonus = SinDevilTriggerRules.damageBonus(sin);
        double speedBonus = SinDevilTriggerRules.speedBonus(sin);
        var damage = player.getAttribute(Attributes.ATTACK_DAMAGE);
        var speed = player.getAttribute(Attributes.MOVEMENT_SPEED);
        if (damage != null) {
            if (active && (damage.getModifier(DAMAGE_ID) == null || damage.getModifier(DAMAGE_ID).getAmount() != damageBonus)) {
                damage.removeModifier(DAMAGE_ID);
                damage.addTransientModifier(new AttributeModifier(
                DAMAGE_ID, "WMC Devil Trigger damage", damageBonus, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
            if (!active) damage.removeModifier(DAMAGE_ID);
        }
        if (speed != null) {
            if (active && (speed.getModifier(SPEED_ID) == null || speed.getModifier(SPEED_ID).getAmount() != speedBonus)) {
                speed.removeModifier(SPEED_ID);
                speed.addTransientModifier(new AttributeModifier(
                SPEED_ID, "WMC Devil Trigger speed", speedBonus, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
            if (!active) speed.removeModifier(SPEED_ID);
        }
    }
    private static void stop(ServerPlayer player, boolean death) {
        var state = meter(player);
        if (death) state.die(); else state.stop();
        save(player, state);
        attributes(player, false);
        DevilTriggerEquipment.update(player, false);
        DevilTriggerNetwork.syncTracking(player);
    }
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void damage(LivingDamageEvent event) {
        if (event.isCanceled() || !(event.getSource().getEntity() instanceof ServerPlayer player)
            || event.getEntity() == player || player.isSpectator() || !player.isAlive()) return;
        var state = meter(player);
        double before = state.charge();
        // Post-armor/effect damage, capped to health actually available on the target.
        state.gain(Math.min(event.getAmount(), event.getEntity().getHealth()));
        if (state.charge() != before) { save(player, state); DevilTriggerNetwork.syncOwner(player); }
    }
    @SubscribeEvent
    public static void tick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player)) return;
        var state = meter(player);
        if (!state.active()) { attributes(player, false); DevilTriggerEquipment.update(player, false); return; }
        if (!player.isAlive() || player.isSpectator()) { stop(player, !player.isAlive()); return; }
        boolean heal = state.tick();
        save(player, state);
        attributes(player, state.active());
        DevilTriggerEquipment.update(player, state.active());
        if (heal) player.heal(DevilTriggerMeter.HEAL_PER_SECOND);
        if (!state.active()) DevilTriggerNetwork.syncTracking(player);
        else if (player.tickCount % 4 == 0) DevilTriggerNetwork.syncOwner(player);
    }
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void jump(net.minecraftforge.event.entity.living.LivingEvent.LivingJumpEvent event) {
        if (event.getEntity() instanceof ServerPlayer player && meter(player).active() && SinDevilTrigger.hasSword(player))
            SinDevilTrigger.jump(player);
    }
    @SubscribeEvent(priority = EventPriority.LOWEST) public static void death(LivingDeathEvent event) {
        if (!event.isCanceled() && event.getEntity() instanceof ServerPlayer player) stop(player, true);
    }
    @SubscribeEvent public static void login(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) stop(player, false);
    }
    @SubscribeEvent public static void logout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) stop(player, false);
    }
    @SubscribeEvent public static void clone(PlayerEvent.Clone event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            CompoundTag old = event.getOriginal().getPersistentData().getCompound(KEY);
            var state = new DevilTriggerMeter(event.isWasDeath() ? 0 : old.getDouble("charge"), false, 0,
                com.voidjam.wmc.port.orb.OrbProgress.capacity(player, DevilTriggerSettings.get(player.getServer()).capacity()));
            save(player, state); attributes(player, false);
            if (event.getOriginal() instanceof ServerPlayer original) DevilTriggerEquipment.recoverClone(original, player);
        }
    }
    @SubscribeEvent public static void respawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) DevilTriggerNetwork.syncTracking(player);
    }
    @SubscribeEvent public static void dimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) DevilTriggerNetwork.syncTracking(player);
    }
    @SubscribeEvent public static void tracking(PlayerEvent.StartTracking event) {
        if (event.getEntity() instanceof ServerPlayer observer && event.getTarget() instanceof ServerPlayer target)
            DevilTriggerNetwork.syncTo(target, observer);
    }
    private DevilTrigger() {}
}

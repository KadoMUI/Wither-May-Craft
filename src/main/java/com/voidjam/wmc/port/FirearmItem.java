package com.voidjam.wmc.port;

import java.util.List;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public final class FirearmItem extends LegacyWeaponItem {
    private static final String CHARGING = "occFirearmCharging";
    private final GunProfile profile;

    public FirearmItem(String id, GunProfile profile, int bonus, float speed, boolean fireproof) {
        super(id, 2000, -1, bonus, speed, fireproof);
        this.profile = profile;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.isSpectator() || !player.isAlive()) {
            return InteractionResultHolder.fail(stack);
        }
        if (com.voidjam.wmc.port.epicfight.EnderblasterFireInput.handles(player, stack)) {
            if (level instanceof ServerLevel server) fire(server, player, stack, 1);
            // Native attack state must not be blocked by vanilla startUsingItem.
            return InteractionResultHolder.consume(stack);
        }
        if (player.getCooldowns().isOnCooldown(this)) return InteractionResultHolder.fail(stack);
        boolean charging = wantsCharge(player);
        if (!level.isClientSide) player.getPersistentData().putBoolean(CHARGING, charging);
        player.startUsingItem(hand);
        if (!charging && level instanceof ServerLevel server) fire(server, player, stack, 1);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public int getUseDuration(ItemStack stack) { return 72000; }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) { return UseAnim.NONE; }

    @Override
    public void onUseTick(Level level, LivingEntity user, ItemStack stack, int remaining) {
        if (!(level instanceof ServerLevel server) || !(user instanceof Player player) || player.isSpectator()) return;
        if (!player.getPersistentData().getBoolean(CHARGING)) {
            fire(server, player, stack, 1);
        } else if ((getUseDuration(stack) - remaining) % 5 == 0) {
            Vec3 muzzle = player.getEyePosition().add(player.getLookAngle().scale(0.7));
            server.sendParticles(ParticleTypes.ELECTRIC_SPARK, muzzle.x, muzzle.y, muzzle.z, 2, 0.04, 0.04, 0.04, 0);
        }
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity user, int remaining) {
        if (!(user instanceof Player player) || !(level instanceof ServerLevel server)) return;
        boolean wasCharging = player.getPersistentData().getBoolean(CHARGING);
        player.getPersistentData().remove(CHARGING);
        if (profile == GunProfile.BLUE_ROSE && wasCharging && player.isAlive() && !player.isSpectator()) {
            fire(server, player, stack, chargeMultiplier(getUseDuration(stack) - remaining, FirearmConfig.CHARGE_TICKS.get()));
        }
    }

    public static double chargeMultiplier(int heldTicks, int fullChargeTicks) {
        return heldTicks >= fullChargeTicks ? 2.25 : heldTicks >= fullChargeTicks / 2 ? 1.5 : 1;
    }

    boolean wantsCharge(Player player) { return profile == GunProfile.BLUE_ROSE && player.isShiftKeyDown()
        && !com.voidjam.wmc.port.epicfight.EnderblasterFireInput.handles(player, player.getMainHandItem()); }

    void beginHeld(ServerLevel level, Player player, ItemStack stack, boolean charging) {
        // Key input deliberately does not set vanilla's use-item flag.
        if (!charging) fire(level, player, stack, 1);
    }

    void tickHeld(ServerLevel level, Player player, ItemStack stack, boolean charging, int heldTicks) {
        if (!charging) fire(level, player, stack, 1);
        else if (heldTicks % 5 == 0) {
            Vec3 muzzle = player.getEyePosition().add(player.getLookAngle().scale(0.7));
            level.sendParticles(ParticleTypes.ELECTRIC_SPARK, muzzle.x, muzzle.y, muzzle.z, 2, 0.04, 0.04, 0.04, 0);
        }
    }

    void endHeld(ServerLevel level, Player player, ItemStack stack, boolean charging, int heldTicks) {
        if (charging) fire(level, player, stack, chargeMultiplier(heldTicks, FirearmConfig.CHARGE_TICKS.get()));
    }

    /** All damage, rate limiting and durability changes happen on the server. */
    private void fire(ServerLevel level, Player player, ItemStack stack, double multiplier) {
        if (com.voidjam.wmc.port.epicfight.EnderblasterFireInput.fire(player, stack)) return;
        if (stack.isEmpty() || stack.getItem() != this || !player.isAlive() || player.getCooldowns().isOnCooldown(this)) return;
        FirearmConfig.Settings settings = FirearmConfig.GUNS.get(profile);
        if (profile == GunProfile.BAZOOKA) {
            RocketEntity rocket = new RocketEntity(level, player);
            rocket.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, FirearmConfig.ROCKET_SPEED.get().floatValue(), 0);
            level.addFreshEntity(rocket);
        } else {
            Ballistics.fire(level, player, settings.damage().get() * multiplier, settings.range().get(),
                settings.pellets().get(), settings.spread().get(), profile == GunProfile.COYOTE);
        }
        int cooldown = settings.cooldown().get();
        if (multiplier > 1) cooldown = (int) Math.ceil(cooldown * 1.5);
        player.getCooldowns().addCooldown(this, cooldown);
        // A hand switch cannot bypass rapid-pistol recovery.
        if (profile == GunProfile.EBONY || profile == GunProfile.EBONY_IVORY) {
            player.getCooldowns().addCooldown(WMCContentPort.EBONY.get(), cooldown);
            player.getCooldowns().addCooldown(WMCContentPort.IVORY.get(), cooldown);
        }
        player.awardStat(net.minecraft.stats.Stats.ITEM_USED.get(this));
        stack.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(p.getUsedItemHand()));
        Vec3 muzzle = player.getEyePosition().add(player.getLookAngle().scale(0.7));
        level.sendParticles(ParticleTypes.SMOKE, muzzle.x, muzzle.y, muzzle.z, 2, 0.04, 0.04, 0.04, 0.005);
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
            profile == GunProfile.BAZOOKA ? SoundEvents.FIREWORK_ROCKET_LAUNCH : SoundEvents.CROSSBOW_SHOOT,
            SoundSource.PLAYERS, 0.9F, profile == GunProfile.COYOTE ? 0.65F : profile == GunProfile.BLUE_ROSE ? 1.1F : 1.6F);
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.translatable("item.wmc.firearm.controls"));
        if (profile == GunProfile.BLUE_ROSE) tooltip.add(Component.translatable("item.wmc.bluerose.charge"));
        tooltip.add(Component.translatable("item.wmc.firearm.ammo"));
    }
}

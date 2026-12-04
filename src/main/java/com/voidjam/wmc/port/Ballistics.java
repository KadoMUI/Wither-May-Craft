package com.voidjam.wmc.port;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public final class Ballistics {
    public static final ResourceKey<DamageType> BULLET = ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("wmc", "bullet"));

    public static void fire(ServerLevel level, LivingEntity shooter, double damage, double range,
                            int bullets, double spreadDegrees, boolean falloff) {
        Vec3 start = shooter.getEyePosition();
        Vec3 aim = shooter.getLookAngle();
        double spread = Math.tan(Math.toRadians(spreadDegrees));
        Map<Entity, Double> hits = new LinkedHashMap<>();
        for (int i = 0; i < bullets; i++) {
            Vec3 direction = spread == 0 ? aim : aim.add(level.random.nextGaussian() * spread,
                level.random.nextGaussian() * spread, level.random.nextGaussian() * spread).normalize();
            Vec3 end = level.clip(new ClipContext(start, start.add(direction.scale(range)),
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, shooter)).getLocation();
            EntityHitResult hit = trace(level, shooter, start, end);
            if (hit != null) {
                end = hit.getLocation();
                double scaled = falloff ? damage * Math.max(0.25, 1 - start.distanceTo(end) / Math.max(range, 0.01) * 0.75) : damage;
                hits.merge(hit.getEntity(), scaled, Double::sum);
            }
            if (FirearmConfig.TRACERS.get()) trail(level, start, end);
        }
        DamageSource source = new DamageSource(level.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(BULLET), shooter, shooter);
        // Apply all pellets together so vanilla hurt immunity does not discard them.
        hits.forEach((entity, amount) -> entity.hurt(source, amount.floatValue()));
    }

    public static EntityHitResult trace(ServerLevel level, LivingEntity shooter, Vec3 start, Vec3 end) {
        return ProjectileUtil.getEntityHitResult(level, shooter, start, end,
            shooter.getBoundingBox().expandTowards(end.subtract(start)).inflate(1),
            entity -> entity != shooter && entity.isAlive() && entity.isPickable() && !entity.isSpectator()
                && !entity.isPassengerOfSameVehicle(shooter));
    }

    private static void trail(ServerLevel level, Vec3 start, Vec3 end) {
        Vec3 offset = end.subtract(start);
        int steps = Math.min(24, Math.max(1, (int) Math.ceil(offset.length() / 2)));
        for (int i = 1; i <= steps; i++) {
            Vec3 point = start.add(offset.scale((double) i / steps));
            level.sendParticles(ParticleTypes.CRIT, point.x, point.y, point.z, 1, 0, 0, 0, 0);
        }
    }

    private Ballistics() {}
}

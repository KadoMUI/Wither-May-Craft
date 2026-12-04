package com.voidjam.wmc.port;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;

public final class RocketEntity extends ThrowableItemProjectile {
    private int life;

    public RocketEntity(EntityType<? extends RocketEntity> type, Level level) { super(type, level); }

    public RocketEntity(ServerLevel level, LivingEntity owner) {
        super(WMCEntities.ROCKET.get(), owner, level);
    }

    @Override
    protected Item getDefaultItem() { return Items.FIRE_CHARGE; }

    @Override
    protected float getGravity() { return 0; }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() { return NetworkHooks.getEntitySpawningPacket(this); }

    @Override
    public void tick() {
        Vec3 velocity = getDeltaMovement();
        super.tick();
        if (isRemoved()) return;
        // Keep rocket speed constant instead of inheriting thrown-item drag.
        setDeltaMovement(velocity);
        if (level() instanceof ServerLevel server) {
            if (++life >= FirearmConfig.ROCKET_LIFETIME.get()) { discard(); return; }
            server.sendParticles(ParticleTypes.SMOKE, getX(), getY(), getZ(), 1, 0.02, 0.02, 0.02, 0);
        }
    }

    @Override
    protected void onHit(HitResult hit) {
        super.onHit(hit);
        if (level().isClientSide || isRemoved() || hit.getType() == HitResult.Type.MISS) return;
        setPos(hit.getLocation());
        level().explode(this, level().damageSources().explosion(this, getOwner()), null,
            getX(), getY(), getZ(), FirearmConfig.ROCKET_POWER.get().floatValue(), false,
            FirearmConfig.ROCKET_BLOCK_DAMAGE.get() ? Level.ExplosionInteraction.MOB : Level.ExplosionInteraction.NONE);
        discard();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) { super.addAdditionalSaveData(tag); tag.putInt("Life", life); }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) { super.readAdditionalSaveData(tag); life = tag.getInt("Life"); }
}

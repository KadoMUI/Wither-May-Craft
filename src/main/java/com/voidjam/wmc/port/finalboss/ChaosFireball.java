package com.voidjam.wmc.port.finalboss;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;

/** Non-explosive projectile with vanilla wither-skull base impact damage. */
public final class ChaosFireball extends ThrowableItemProjectile {
    private int life;
    public ChaosFireball(EntityType<? extends ChaosFireball> type, Level level) { super(type, level); }
    @Override protected Item getDefaultItem() { return Items.FIRE_CHARGE; }
    @Override protected float getGravity() { return 0; }
    @Override public boolean isPickable() { return true; }
    @Override public float getPickRadius() { return .3F; }
    @Override public Packet<ClientGamePacketListener> getAddEntityPacket() { return NetworkHooks.getEntitySpawningPacket(this); }

    @Override public boolean hurt(DamageSource source, float amount) {
        if (!(level() instanceof ServerLevel) || !(source.getEntity() instanceof Player player)
            || !player.isAlive() || player.isSpectator() || amount <= 0) return false;
        return reflect(player);
    }

    public boolean reflect(Player player) {
        if (level().isClientSide || getOwner()==player || !player.isAlive() || player.isSpectator()) return false;
        setOwner(player);
        setDeltaMovement(player.getLookAngle().normalize().scale(1.15));
        hurtMarked = true;
        return true;
    }

    @Override protected boolean canHitEntity(Entity entity) { return entity != getOwner() && super.canHitEntity(entity); }

    @Override public void tick() {
        Vec3 velocity = getDeltaMovement();
        super.tick();
        if (isRemoved()) return;
        setDeltaMovement(velocity);
        if (level() instanceof ServerLevel server) {
            if (++life > 160) { discard(); return; }
            server.sendParticles(net.minecraft.core.particles.ParticleTypes.FLAME, getX(), getY(), getZ(), 3, .1, .1, .1, .01);
        }
    }

    @Override protected void onHit(HitResult hit) {
        super.onHit(hit);
        if (level().isClientSide) return;
        if (hit instanceof EntityHitResult entityHit) {
            var type=level().registryAccess().registryOrThrow(net.minecraft.core.registries.Registries.DAMAGE_TYPE)
                .getHolderOrThrow(net.minecraft.world.damagesource.DamageTypes.WITHER_SKULL);
            Entity owner=getOwner();
            boolean hitPlayer=entityHit.getEntity().hurt(new DamageSource(type,this,owner),8F);
            if (hitPlayer && owner instanceof FinalBossEntity boss && entityHit.getEntity() instanceof Player player)
                boss.onFireballHit(player);
        }
        discard();
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) { super.addAdditionalSaveData(tag); tag.putInt("Life", life); }
    @Override public void readAdditionalSaveData(CompoundTag tag) { super.readAdditionalSaveData(tag); life = tag.getInt("Life"); }
}

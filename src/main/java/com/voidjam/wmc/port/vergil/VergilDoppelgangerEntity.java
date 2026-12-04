package com.voidjam.wmc.port.vergil;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/** Mob-owned mirror: Nightfall's own Doppelganger constructor requires ServerPlayer. */
public final class VergilDoppelgangerEntity extends VergilEntity {
    private java.util.UUID ownerId;
    private int missingOwnerTicks;
    public VergilDoppelgangerEntity(EntityType<? extends VergilDoppelgangerEntity> type, Level level) { super(type, level); }
    public void bind(VergilEntity owner) {
        ownerId = owner.getUUID();
        for (var attribute : new net.minecraft.world.entity.ai.attributes.Attribute[] {
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_KNOCKBACK,
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR }) {
            getAttribute(attribute).setBaseValue(owner.getAttribute(attribute).getBaseValue());
        }
    }
    @Override public boolean hurt(net.minecraft.world.damagesource.DamageSource source, float amount) { return false; }
    public VergilEntity owner() {
        if (ownerId == null || !(level() instanceof ServerLevel server)) return null;
        return server.getEntity(ownerId) instanceof VergilEntity owner && !owner.isEcho() ? owner : null;
    }
    @Override protected void registerGoals() { /* Driven only by its owner; never independent combat AI. */ }
    @Override public void tick() {
        super.tick();
        if (level().isClientSide) return;
        var owner = owner();
        if (owner == null) { if (++missingOwnerTicks > 100) discard(); return; }
        missingOwnerTicks = 0;
        if (!owner.isAlive() || owner.phase() != 4) { discard(); return; }
        setTarget(owner.getTarget());
        if (getTarget() != null) {
            getLookControl().setLookAt(getTarget(), 30, 30);
            var patch = yesman.epicfight.world.capabilities.EpicFightCapabilities.getEntityPatch(this, VergilPatch.class);
            if (patch != null && patch.getEntityState().inaction()) getNavigation().stop();
            else if (!getNavigation().isInProgress()) getNavigation().moveTo(getTarget(), 1.2);
        }
        if (distanceToSqr(owner) > 144) teleportTo(owner.getX() + 1.5, owner.getY(), owner.getZ());
    }
    @Override public boolean isAlliedTo(net.minecraft.world.entity.Entity entity) {
        return entity instanceof VergilEntity || super.isAlliedTo(entity);
    }
    @Override public void addAdditionalSaveData(CompoundTag tag) { super.addAdditionalSaveData(tag); if (ownerId != null) tag.putUUID("OCCVergilOwner", ownerId); }
    @Override public void readAdditionalSaveData(CompoundTag tag) { super.readAdditionalSaveData(tag); if (tag.hasUUID("OCCVergilOwner")) ownerId = tag.getUUID("OCCVergilOwner"); }
}

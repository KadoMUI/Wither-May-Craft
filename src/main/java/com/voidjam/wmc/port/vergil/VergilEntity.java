package com.voidjam.wmc.port.vergil;

import com.hm.efn.registries.EFNItem;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;

public class VergilEntity extends Monster {
    private static final EntityDataAccessor<Integer> PHASE = SynchedEntityData.defineId(VergilEntity.class, EntityDataSerializers.INT);
    private final VergilEncounterState encounter = new VergilEncounterState();
    private final VergilAbilityState abilities = new VergilAbilityState();
    private final ServerBossEvent boss = new ServerBossEvent(Component.literal("Vergil — Phase 1 / 4"), BossEvent.BossBarColor.BLUE, BossEvent.BossBarOverlay.PROGRESS);
    private int transitionTicks;
    private java.util.UUID cloneId;

    public VergilEntity(EntityType<? extends VergilEntity> type, Level level) {
        super(type, level);
        xpReward = 0;
        setPersistenceRequired();
    }
    @Override protected void defineSynchedData() { super.defineSynchedData(); entityData.define(PHASE, 1); }
    public int phase() { return entityData.get(PHASE); }
    public boolean isEcho() { return getType() == VergilEntities.DOPPELGANGER.get(); }
    public boolean isTransitioning() { return transitionTicks > 0; }
    public VergilAbilityState abilities() { return abilities; }
    @Override protected void jumpFromGround() {
        super.jumpFromGround();
        if (!level().isClientSide) abilities.groundJump();
    }
    public void combatJump() { if (onGround()) jumpFromGround(); }
    public void launchPhantomAscent() {
        var velocity = getDeltaMovement();
        // Stationary jump input: retain horizontal momentum, use EF's jump power.
        setDeltaMovement(velocity.x, .6D + getJumpBoostPower(), velocity.z);
        hasImpulse = true;
    }
    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes().add(Attributes.MOVEMENT_SPEED, .3)
            .add(Attributes.MAX_HEALTH, 500).add(Attributes.ARMOR, 25)
            .add(Attributes.ATTACK_DAMAGE, 6).add(Attributes.FOLLOW_RANGE, 32)
            .add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.ATTACK_KNOCKBACK, 3);
    }
    @Override protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new VergilCombatGoal(this));
        goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1,new com.voidjam.wmc.port.boss.ProvokedPlayerGoal(this));
    }
    @Override public boolean removeWhenFarAway(double distance) { return false; }
    @Override public MobType getMobType() { return MobType.UNDEAD; }
    @Override protected net.minecraft.sounds.SoundEvent getDeathSound() { return VergilSounds.VERGIL_DEATH.get(); }
    @Override public boolean isPushable() { return false; }
    @Override protected void doPush(Entity entity) {}
    @Override protected void pushEntities() {}
    @Override public boolean canChangeDimensions() { return false; }
    @Override public SpawnGroupData finalizeSpawn(net.minecraft.world.level.ServerLevelAccessor level,
            net.minecraft.world.DifficultyInstance difficulty, MobSpawnType reason, SpawnGroupData group, CompoundTag tag) {
        SpawnGroupData result = super.finalizeSpawn(level, difficulty, reason, group, tag);
        equipYamato();
        return result;
    }
    public void equipYamato() {
        setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(EFNItem.YAMATO_DMC.get()));
        setDropChance(EquipmentSlot.MAINHAND, 0);
    }
    @Override public boolean hurt(DamageSource source, float amount) {
        // BEGIN NEUTRAL BOSS PROVOCATION
        com.voidjam.wmc.port.boss.BossProvocation.hit(this,source,amount);
        // END NEUTRAL BOSS PROVOCATION

        if (isTransitioning() || source.getEntity() instanceof VergilEntity) return false;
        if (!level().isClientSide) {
            if (source.is(net.minecraft.tags.DamageTypeTags.IS_FALL) && abilities.protectFall(amount)) return false;
            var patch = EpicFightCapabilities.getEntityPatch(this, VergilPatch.class);
            if (patch != null && patch.tryParry(source, amount)) return false;
        }
        boolean accepted = super.hurt(source, amount);
        if (accepted && !isEcho() && !level().isClientSide && getRandom().nextFloat() < .3F) {
            var sound = switch (getRandom().nextInt(4)) {
                case 0 -> VergilSounds.VERGIL_HURT1.get(); case 1 -> VergilSounds.VERGIL_HURT2.get();
                case 2 -> VergilSounds.VERGIL_HURT3.get(); default -> VergilSounds.VERGIL_HURT4.get();
            };
            level().playSound(null, blockPosition(), sound, net.minecraft.sounds.SoundSource.MASTER, .4F, 1);
        }
        return accepted;
    }
    @Override public void die(DamageSource source) {
        // LivingEntity has already applied armor/resistance and accepted the hit.
        if (!isEcho() && !level().isClientSide && !source.is(net.minecraft.world.damagesource.DamageTypes.GENERIC_KILL) && encounter.advance()) {
            entityData.set(PHASE, encounter.phase());
            setHealth(getMaxHealth()); deathTime = 0; transitionTicks = 40;
            getAttribute(Attributes.ARMOR).setBaseValue(30);
            getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(8);
            getAttribute(Attributes.ATTACK_KNOCKBACK).setBaseValue(4);
            getNavigation().stop();
            var patch = EpicFightCapabilities.getEntityPatch(this, VergilPatch.class);
            if (patch != null) patch.resetCombat();
            updateBoss();
            return;
        }
        removeEcho();
        super.die(source);
    }
    @Override public void tick() {
        super.tick();
        if (!level().isClientSide) abilities.tick(onGround() && getDeltaMovement().y <= 0);
        if (!level().isClientSide && !isEcho()) {
            if (transitionTicks > 0) --transitionTicks;
            if (phase() == 4 && !isTransitioning() && isAlive()) ensureEcho();
            updateBoss();
        }
    }
    private void updateBoss() {
        boss.setName(Component.literal(getName().getString() + " — Phase " + phase() + " / 4"));
        boss.setProgress(getHealth() / getMaxHealth());
    }
    public VergilDoppelgangerEntity echo() {
        if (cloneId == null || !(level() instanceof net.minecraft.server.level.ServerLevel server)) return null;
        return server.getEntity(cloneId) instanceof VergilDoppelgangerEntity echo && echo.isAlive() ? echo : null;
    }
    private void ensureEcho() {
        if (echo() != null) return;
        var echo = VergilEntities.DOPPELGANGER.get().create(level());
        if (echo == null) return;
        echo.bind(this); echo.moveTo(getX() + 1.5, getY(), getZ(), getYRot(), getXRot());
        echo.equipYamato();
        if (level().addFreshEntity(echo)) cloneId = echo.getUUID();
    }
    private void removeEcho() { var echo = echo(); if (echo != null) echo.discard(); cloneId = null; }
    @Override public void remove(RemovalReason reason) { if (!isEcho()) removeEcho(); super.remove(reason); }
    @Override public void startSeenByPlayer(ServerPlayer player) { super.startSeenByPlayer(player); if (!isEcho()) boss.addPlayer(player); }
    @Override public void stopSeenByPlayer(ServerPlayer player) { super.stopSeenByPlayer(player); boss.removePlayer(player); }
    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag); tag.putInt("OCCVergilPhase", phase()); tag.putInt("OCCVergilTransition", transitionTicks);
        tag.putInt("OCCVergilJumpCount", abilities.jumpCount());
        tag.putInt("OCCVergilStepJumpCount", abilities.stepJumpCount());
        tag.putInt("OCCVergilParryCooldown", abilities.parryCooldown());
        tag.putBoolean("OCCVergilProtectNextFall", abilities.protectsNextFall());
        if (cloneId != null) tag.putUUID("OCCVergilEcho", cloneId);
    }
    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag); encounter.restore(tag.getInt("OCCVergilPhase")); entityData.set(PHASE, encounter.phase());
        abilities.restore(tag.getInt("OCCVergilJumpCount"), tag.getInt("OCCVergilStepJumpCount"),
            tag.getInt("OCCVergilParryCooldown"), tag.getBoolean("OCCVergilProtectNextFall"));
        transitionTicks = Math.max(0, Math.min(40, tag.getInt("OCCVergilTransition")));
        if (tag.hasUUID("OCCVergilEcho")) cloneId = tag.getUUID("OCCVergilEcho");
        updateBoss();
    }
}

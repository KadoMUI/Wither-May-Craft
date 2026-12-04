package com.voidjam.wmc.port.epicfight.solar;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.entity.PartEntity;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.animation.types.EntityState;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.client.camera.EpicFightCameraAPI;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.api.utils.AttackResult;
import yesman.epicfight.api.utils.HitEntityList;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.HurtableEntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.world.damagesource.EpicFightDamageTypeTags;
import yesman.epicfight.world.damagesource.StunType;
import yesman.epicfight.world.effect.EpicFightMobEffects;
/** WoM 2.0.171 dispatch specialized to Brasero's one HOLD phase. */
public final class SolarBraseroAnimation extends AttackAnimation {
 public SolarBraseroAnimation(float transition, AnimationAccessor<? extends AttackAnimation> accessor, AssetAccessor<? extends Armature> armature, Phase phase) {
  super(transition, accessor, armature, phase);
  newTimePair(0.0f, phase.recovery); addStateRemoveOld(EntityState.TURNING_LOCKED, false);
  newTimePair(phase.recovery, Float.MAX_VALUE); addState(EntityState.TURNING_LOCKED, true);
 }
 @Override public boolean shouldPlayerMove(LocalPlayerPatch patch) { return true; }
 @Override public boolean isBasicAttackAnimation() { return true; }
 @Override public Vec3 getCoordVector(LivingEntityPatch<?> patch, AssetAccessor<? extends DynamicAnimation> animation) {
  if (patch.isLogicalClient()) EpicFightCameraAPI.getInstance().setLockOn(false);
  Vec3 move=super.getCoordVector(patch, animation);
  return patch.shouldBlockMoving() && getProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE).orElse(false) ? move.scale(0.0) : move;
 }
    protected void hurtCollidingEntities(LivingEntityPatch<?> entitypatch, float prevElapsedTime, float elapsedTime, EntityState prevState, EntityState state, AttackAnimation.Phase phase) {
        LivingEntity entity = (LivingEntity)entitypatch.getOriginal();
        float prevPoseTime = prevState.attacking() ? prevElapsedTime : phase.preDelay;
        float poseTime = state.attacking() ? elapsedTime : phase.contact;
        List list = this.getPhaseByTime(elapsedTime).getCollidingEntities(entitypatch, (AttackAnimation)this, prevPoseTime, poseTime, this.getPlaySpeed(entitypatch, (DynamicAnimation)this));
        if (list.size() > 0) {
            HitEntityList hitEntities = new HitEntityList(entitypatch, list, phase.getProperty(AnimationProperty.AttackPhaseProperty.HIT_PRIORITY).orElse(HitEntityList.Priority.DISTANCE));
            int maxStrikes = this.getMaxStrikes(entitypatch, phase);
            if (phase.getProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER).isPresent()) {
                maxStrikes = (int)ValueModifier.calculator().attach((ValueModifier)phase.getProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER).get()).getResult((float)entitypatch.getMaxStrikes(phase.hand));
            }
            while (entitypatch.getCurrentlyActuallyHitEntities().size() <= (maxStrikes == Integer.MAX_VALUE ? maxStrikes : maxStrikes + 3) && hitEntities.next()) {
                boolean CanImpact;
                Entity hitten = hitEntities.getEntity();
                LivingEntity truehittenEntity = this.getTrueEntity(hitten);
                if (truehittenEntity == null || !truehittenEntity.isAlive() || entitypatch.getCurrentlyActuallyHitEntities().contains(truehittenEntity) || entitypatch.isTargetInvulnerable(hitten) || !(hitten instanceof LivingEntity) && !(hitten instanceof PartEntity) || !entity.hasLineOfSight(hitten)) continue;
                HurtableEntityPatch hitHurtableEntityPatch = (HurtableEntityPatch)EpicFightCapabilities.getEntityPatch((Entity)hitten, HurtableEntityPatch.class);
                LivingEntityPatch TargetEntityPatch = (LivingEntityPatch)EpicFightCapabilities.getEntityPatch((Entity)hitten, LivingEntityPatch.class);
                EpicFightDamageSource source = this.getEpicFightDamageSource(entitypatch, hitten, phase);
                float anti_stunlock = 1.0f;
                boolean bl = CanImpact = !truehittenEntity.hasEffect((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get()) || source.is(EpicFightDamageTypeTags.FINISHER);
                if (hitHurtableEntityPatch != null) {
                    if (phase.getProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE).isPresent()) {
                        if (phase.getProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE).get() == StunType.NONE) {
                            if (truehittenEntity instanceof Player) {
                                source.setStunType(StunType.NONE);
                            }
                        } else if (phase.getProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE).get() == StunType.HOLD && !CanImpact) {
                            source.setStunType(StunType.NONE);
                        } else if (phase.getProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE).get() == StunType.FALL && !CanImpact) {
                            source.setStunType(StunType.NONE);
                        } else if (phase.getProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE).get() == StunType.KNOCKDOWN && !CanImpact) {
                            source.setStunType(StunType.NONE);
                        } else {
                            source = this.getEpicFightDamageSource(entitypatch, hitten, phase);
                        }
                    } else {
                        source = this.getEpicFightDamageSource(entitypatch, hitten, phase);
                    }
                    if (hitHurtableEntityPatch.isStunned()) {
                        for (String tag : hitten.getTags()) {
                            if (!((String)tag).contains("anti_stunlock:")) continue;
                            anti_stunlock = this.applyAntiStunLock(hitten, anti_stunlock, source, phase, (String)tag, elapsedTime);
                            break;
                        }
                    } else {

                        boolean firstAttack = true;
                        var tags = hitten.getTags().iterator();
                        while (tags.hasNext()) {
                            String tag2 = tags.next();
                            if (!tag2.contains("anti_stunlock:")) continue;
                            if (!((float)hitten.tickCount - Float.valueOf(tag2.split(":")[2]).floatValue() <= 20.0f)) break;
                            anti_stunlock = this.applyAntiStunLock(hitten, anti_stunlock, source, phase, tag2, elapsedTime);
                            firstAttack = false;
                            break;
                        }
                        if (firstAttack) {
                            int i = 0;
                            while (i < hitten.getTags().size()) {
                                if ((String)hitten.getTags().toArray()[i] == null) continue;
                                if (((String)hitten.getTags().toArray()[i]).contains("anti_stunlock:")) {
                                    hitten.getTags().remove(hitten.getTags().toArray()[i]);
                                    continue;
                                }
                                ++i;
                            }
                            anti_stunlock = this.applyAntiStunLock(hitten, anti_stunlock, source, phase, null, elapsedTime);
                        }
                    }
                    if (anti_stunlock <= 0.0f) {
                        for (String tag : hitten.getTags()) {
                            if (!tag.contains("anti_stunlock:")) continue;
                            hitten.removeTag(tag);
                            LivingEntityPatch livingEntityPatch = (LivingEntityPatch)EpicFightCapabilities.getEntityPatch((Entity)hitten, LivingEntityPatch.class);
                            if (livingEntityPatch == null) break;
                            livingEntityPatch.setStunShield(0.0f);
                            livingEntityPatch.setMaxStunShield(0.0f);
                            break;
                        }
                        source.setStunType(StunType.KNOCKDOWN);
                    }
                }
                int prevInvulTime = hitten.invulnerableTime;
                hitten.invulnerableTime = 0;
                AttackResult attackResult = entitypatch.attack(source, hitten, phase.hand);
                hitten.invulnerableTime = prevInvulTime;
                if (attackResult.resultType.dealtDamage() && !truehittenEntity.hasEffect((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get())) {
                    if (source.getStunType() == StunType.KNOCKDOWN) {
                        truehittenEntity.addEffect(new MobEffectInstance((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get(), 60, 0, true, false, false));
                        if (truehittenEntity.hasEffect(MobEffects.MOVEMENT_SLOWDOWN)) {
                            truehittenEntity.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
                        }
                        if (truehittenEntity.hasEffect(MobEffects.LEVITATION)) {
                            truehittenEntity.removeEffect(MobEffects.LEVITATION);
                        }
                    }
                    hitten.level().playSound(null, hitten.getX(), hitten.getY(), hitten.getZ(), this.getHitSound(entitypatch, phase), hitten.getSoundSource(), 1.0f, 1.0f);
                    this.spawnHitParticle((ServerLevel)hitten.level(), entitypatch, hitten, phase);
                }
                entitypatch.getCurrentlyActuallyHitEntities().add(truehittenEntity);
                if (!attackResult.resultType.shouldCount()) continue;
                entitypatch.getCurrentlyActuallyHitEntities().add(truehittenEntity);
            }
        }
    }

    public float applyAntiStunLock(Entity hitten, float anti_stunlock, EpicFightDamageSource source, AttackAnimation.Phase phase, String tag, float poseTime) {
        boolean isPhaseFromSameAnimnation = false;
        float anti_stun_multiplier = 1.0f;
        if (tag != null) {
            if (hitten.level().getBlockState((BlockPos)new BlockPos.MutableBlockPos(hitten.getX(), hitten.getY() - 1.0, hitten.getZ())).isAir()) {
                if (String.valueOf(getAccessor().id()).equals(tag.split(":")[3].split("-")[0]) && (float)hitten.tickCount / 20.0f - poseTime < Float.valueOf(tag.split(":")[3].split("-")[1]).floatValue()) {
                    anti_stunlock = Float.valueOf(tag.split(":")[1]).floatValue() - 0.005f * anti_stun_multiplier;
                    isPhaseFromSameAnimnation = true;
                } else {
                    anti_stunlock = Float.valueOf(tag.split(":")[1]).floatValue() - 0.1f * anti_stun_multiplier;
                    isPhaseFromSameAnimnation = false;
                }
            } else if (String.valueOf(getAccessor().id()).equals(tag.split(":")[3].split("-")[0]) && (float)hitten.tickCount / 20.0f - poseTime < Float.valueOf(tag.split(":")[3].split("-")[1]).floatValue()) {
                anti_stunlock = Float.valueOf(tag.split(":")[1]).floatValue() - 0.01f * anti_stun_multiplier;
                isPhaseFromSameAnimnation = true;
            } else {
                anti_stunlock = Float.valueOf(tag.split(":")[1]).floatValue() - 0.2f * anti_stun_multiplier;
                isPhaseFromSameAnimnation = false;
            }
        } else {
            anti_stunlock = 1.0f;
            hitten.addTag("anti_stunlock:" + anti_stunlock + ":" + hitten.tickCount + ":" + getAccessor().id() + "-" + ((float)hitten.tickCount / 20.0f - poseTime + this.phases[this.phases.length - 1].recovery));
            return anti_stunlock;
        }
        hitten.removeTag(tag);
        int maxSavedAttack = 6;
        if (((LivingEntity)hitten).hasEffect((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get())) {
            anti_stunlock = Float.valueOf(tag.split(":")[1]).floatValue();
            isPhaseFromSameAnimnation = true;
        }
        String replaceTag = "anti_stunlock:" + anti_stunlock + ":" + hitten.tickCount;
        if (isPhaseFromSameAnimnation) {
            maxSavedAttack = 7;
        } else if (true) {
            String phaseID = String.valueOf(getAccessor().id());
            for (int i = 3; i < tag.split(":").length && i < maxSavedAttack; ++i) {
                if (!tag.split(":")[i].split("-")[0].equals(phaseID) || !(anti_stun_multiplier > 0.0f)) continue;
                anti_stunlock -= 0.8f;
            }
            replaceTag = "anti_stunlock:" + anti_stunlock + ":" + hitten.tickCount + ":" + getAccessor().id() + "-" + ((float)hitten.tickCount / 20.0f - poseTime + this.phases[this.phases.length - 1].recovery);
        }
        for (int i = 3; i < tag.split(":").length && i < maxSavedAttack; ++i) {
            replaceTag = ((String)replaceTag).concat(":" + tag.split(":")[i]);
        }
        hitten.addTag((String)replaceTag);
        return anti_stunlock;
    }
}

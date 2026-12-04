package com.voidjam.occ.port.epicfight.acg;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.entity.PartEntity;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.JointTransform;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.animation.types.EntityState;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.client.animation.Layer;
import yesman.epicfight.api.client.animation.property.JointMaskEntry;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.api.utils.AttackResult;
import yesman.epicfight.api.utils.HitEntityList;
import yesman.epicfight.api.utils.datastruct.TypeFlexibleHashMap;
import yesman.epicfight.api.utils.math.MathUtils;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.QuaternionUtils;
import yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.world.gamerule.EpicFightGameRules;
import com.voidjam.occ.port.epicfight.animation.LegacyAttackAnimation;
import com.voidjam.occ.port.epicfight.animation.LegacyAttackSupport;
import com.voidjam.occ.port.epicfight.animation.LegacyPostDamageEvent;
/** ACG 18.5.21.3.fix3 phase rebinding plus inherited EF 18.5.26 basic-attack behavior. */
public final class LegacyACGBasicAttackAnimation extends LegacyAttackAnimation {
 public LegacyACGBasicAttackAnimation(float transition, AnimationAccessor<? extends AttackAnimation> accessor,
     AssetAccessor<? extends Armature> armature, Phase... phases) {
  super(transition, accessor, armature, phases);
  addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true);
  addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, false);
  addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, (self, pose, patch, time, partialTicks) -> {
   if (!self.isStaticAnimation() || patch instanceof PlayerPatch<?> player && player.isFirstPerson()) return;
   float pitch = patch.getAttackDirectionPitch();
   pose.orElseEmpty("Chest").frontResult(JointTransform.rotation(QuaternionUtils.XP.rotationDegrees(-pitch)), OpenMatrix4f::mulAsOriginInverse);
   if (patch instanceof PlayerPatch<?>) {
    var head = pose.orElseEmpty("Head");
    MathUtils.mulQuaternion(QuaternionUtils.XP.rotationDegrees(pitch), head.rotation(), head.rotation());
   }
  });
  rebind(false);
 }
 public LegacyACGBasicAttackAnimation lockTurning() { rebind(true); return this; }
 private void rebind(boolean always) {
  stateSpectrumBlueprint.clear();
  for (int i = 0; i < phases.length; i++) if (!phases[i].noStateBind) bindOriginal(phases[i], always || i != 0);
 }
 private void bindOriginal(Phase phase, boolean always) {
  float preDelay = phase.preDelay;
  if (preDelay == 0.0f) preDelay += 0.01f;
  stateSpectrumBlueprint.newTimePair(phase.start, preDelay).addState(EntityState.PHASE_LEVEL, 1)
   .newTimePair(phase.start, phase.contact + 0.01f).addState(EntityState.CAN_SKILL_EXECUTION, false)
   .newTimePair(phase.start, phase.recovery).addState(EntityState.MOVEMENT_LOCKED, true)
   .addState(EntityState.UPDATE_LIVING_MOTION, false).addState(EntityState.CAN_BASIC_ATTACK, false)
   .newTimePair(phase.start, phase.end).addState(EntityState.INACTION, true)
   .newTimePair(preDelay, phase.contact + 0.01f).addState(EntityState.ATTACKING, true).addState(EntityState.PHASE_LEVEL, 2)
   .newTimePair(phase.contact + 0.01f, phase.end).addState(EntityState.PHASE_LEVEL, 3);
  stateSpectrumBlueprint.newTimePair(always ? phase.start : phase.antic, phase.end).addState(EntityState.TURNING_LOCKED, true);
 }
 @Override public void loadAnimation() {
  super.loadAnimation();
  if (!properties.containsKey(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED))
   addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.parseFloat(String.format(Locale.US, "%.2f", 1.0f / getTotalTime())));
 }
 @Override public void end(LivingEntityPatch<?> patch, AssetAccessor<? extends DynamicAnimation> next, boolean isEnd) {
  super.end(patch, next, isEnd);
  boolean stiff = EpicFightGameRules.STIFF_COMBO_ATTACKS.getRuleValue(patch.getOriginal().level());
  if (!isEnd && !next.get().isMainFrameAnimation() && patch.isLogicalClient() && !stiff) {
   float playback = 0.05f * getPlaySpeed(patch, this);
   patch.getClientAnimator().baseLayer.copyLayerTo(patch.getClientAnimator().baseLayer.getLayer(Layer.Priority.HIGHEST), playback);
  }
 }
 @Override @SuppressWarnings("unchecked") public TypeFlexibleHashMap<EntityState.StateFactor<?>> getStatesMap(LivingEntityPatch<?> patch, float time) {
  TypeFlexibleHashMap states = super.getStatesMap(patch, time);
  if (!EpicFightGameRules.STIFF_COMBO_ATTACKS.getRuleValue(patch.getOriginal().level())) {
   states.put(EntityState.MOVEMENT_LOCKED, false); states.put(EntityState.UPDATE_LIVING_MOTION, true);
  }
  return states;
 }
 @Override protected Vec3 getCoordVector(LivingEntityPatch<?> patch, AssetAccessor<? extends DynamicAnimation> animation) {
  Vec3 move = super.getCoordVector(patch, animation);
  return patch.shouldBlockMoving() && getProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE).orElse(false) ? move.scale(0.0) : move;
 }
 @Override public Optional<JointMaskEntry> getJointMaskEntry(LivingEntityPatch<?> patch, boolean useCurrentMotion) {
  if (patch.isLogicalClient() && patch.getClientAnimator().getPriorityFor(getAccessor()) == Layer.Priority.HIGHEST) return Optional.of(JointMaskEntry.BASIC_ATTACK_MASK);
  return super.getJointMaskEntry(patch, useCurrentMotion);
 }
 @Override public boolean isBasicAttackAnimation() { return true; }
 @Override public boolean shouldPlayerMove(LocalPlayerPatch patch) {
  return !patch.isLogicalClient() || EpicFightGameRules.STIFF_COMBO_ATTACKS.getRuleValue(patch.getOriginal().level())
    || patch.getOriginal().input.forwardImpulse == 0.0f && patch.getOriginal().input.leftImpulse == 0.0f;
 }
    protected void hurtCollidingEntities(LivingEntityPatch<?> entitypatch, float prevElapsedTime, float elapsedTime, EntityState prevState, EntityState state, Phase phase) {
        LivingEntity entity = (LivingEntity)entitypatch.getOriginal();
        float prevPoseTime = prevState.attacking() ? prevElapsedTime : phase.preDelay;
        float poseTime = state.attacking() ? elapsedTime : phase.contact;
        List<Entity> list = this.getPhaseByTime(elapsedTime).getCollidingEntities(entitypatch, this, prevPoseTime, poseTime, this.getPlaySpeed(entitypatch, this));
        if (list.size() > 0) {
            HitEntityList hitEntities = new HitEntityList(entitypatch, list, phase.getProperty(AnimationProperty.AttackPhaseProperty.HIT_PRIORITY).orElse(HitEntityList.Priority.DISTANCE));
            int maxStrikes = this.getMaxStrikes(entitypatch, phase);
            while (entitypatch.getCurrentlyActuallyHitEntities().size() < maxStrikes && hitEntities.next()) {
                Entity hitten = hitEntities.getEntity();
                LivingEntity trueEntity = this.getTrueEntity(hitten);
                if (trueEntity == null || !trueEntity.isAlive() || entitypatch.getCurrentlyAttackTriedEntities().contains(trueEntity) || LegacyAttackSupport.isTeammate(entitypatch, hitten) || !(hitten instanceof LivingEntity) && !(hitten instanceof PartEntity) || !entity.hasLineOfSight(hitten)) continue;
                EpicFightDamageSource source = this.getEpicFightDamageSource(entitypatch, hitten, phase);
                int prevInvulTime = hitten.invulnerableTime;
                hitten.invulnerableTime = 0;
                AttackResult attackResult = entitypatch.attack(source, hitten, phase.hand);
                hitten.invulnerableTime = prevInvulTime;
                if (attackResult.resultType.dealtDamage()) {
                    if (entitypatch instanceof ServerPlayerPatch) {
                        ServerPlayerPatch playerpatch = (ServerPlayerPatch)entitypatch;
                        playerpatch.getEventListener().triggerEvents(LegacyPostDamageEvent.TYPE, new LegacyPostDamageEvent(playerpatch, trueEntity, source, attackResult.damage));
                    }
                    hitten.level().playSound(null, hitten.getX(), hitten.getY(), hitten.getZ(), this.getHitSound(entitypatch, phase), hitten.getSoundSource(), 1.0f, 1.0f);
                    this.spawnHitParticle((ServerLevel)hitten.level(), entitypatch, hitten, phase);
                }
                entitypatch.getCurrentlyAttackTriedEntities().add(trueEntity);
                if (!attackResult.resultType.shouldCount()) continue;
                entitypatch.getCurrentlyActuallyHitEntities().add(trueEntity);
            }
        }
    }

}

package com.voidjam.wmc.port.epicfight.redqueen;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityDimensions;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.property.AnimationEvent;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.types.*;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.utils.AttackResult;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
/** The three-time constructor used by all original Dodgemaster clips. */
public final class CancelableDodgeAnimation extends ActionAnimation {
 public CancelableDodgeAnimation(float transition, float delay, float attackLock,
   AnimationAccessor<? extends CancelableDodgeAnimation> accessor, float width, float height) {
  super(transition, delay, accessor, Armatures.BIPED);
  stateSpectrumBlueprint.clear().newTimePair(0.0f, Float.MAX_VALUE)
   .addState(EntityState.PHASE_LEVEL, 1).addState(EntityState.TURNING_LOCKED, false)
   .addState(EntityState.MOVEMENT_LOCKED, true).addState(EntityState.CAN_BASIC_ATTACK, true)
   .addState(EntityState.CAN_SKILL_EXECUTION, true).addState(EntityState.INACTION, true)
   .newTimePair(0.0f, Float.MAX_VALUE).addState(EntityState.ATTACK_RESULT, source -> {
    // EF18 EntityDamageSource, excluding explosion, magic, armor bypass and invulnerability bypass.
    return source.getDirectEntity() != null && !source.is(DamageTypeTags.IS_EXPLOSION)
      && !source.is(DamageTypes.MAGIC) && !source.is(DamageTypes.INDIRECT_MAGIC)
      && !source.is(DamageTypes.THORNS) && !source.is(DamageTypeTags.BYPASSES_ARMOR)
      && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)
      ? AttackResult.ResultType.MISSED : AttackResult.ResultType.SUCCESS;
   }).newTimePair(0.0f, attackLock).addState(EntityState.PHASE_LEVEL, 2)
   .addState(EntityState.TURNING_LOCKED, false).addState(EntityState.CAN_BASIC_ATTACK, false);
  addProperty(AnimationProperty.ActionAnimationProperty.AFFECT_SPEED, true);
  addEvents(AnimationProperty.StaticAnimationProperty.ON_END_EVENTS,
   AnimationEvent.SimpleEvent.create(Animations.ReusableSources.RESTORE_BOUNDING_BOX, AnimationEvent.Side.BOTH));
  addEvents(AnimationProperty.StaticAnimationProperty.TICK_EVENTS,
   AnimationEvent.SimpleEvent.create(Animations.ReusableSources.RESIZE_BOUNDING_BOX, AnimationEvent.Side.BOTH)
    .params(EntityDimensions.scalable(width, height)));
 }
 @Override public void end(LivingEntityPatch<?> patch, AssetAccessor<? extends DynamicAnimation> next, boolean ended) {
  super.end(patch, next, ended);
  if (patch.isLogicalClient() && patch instanceof yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch player) player.disableModelYRot(true);
 }
}

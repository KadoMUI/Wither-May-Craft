package com.voidjam.occ.port.epicfight.acg;
import java.awt.Color;
import net.minecraft.world.InteractionHand;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.AnimationManager.AnimationBuilder;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.property.AnimationEvent;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.utils.TimePairList;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.world.damagesource.StunType;
import com.voidjam.occ.port.epicfight.LegacyParticles;
public final class LegacyACGAnimations {
 private LegacyACGAnimations() {}
 public static AnimationAccessor<LegacyACGBasicAttackAnimation> BATTLE_SCYTHE_SA1;
 public static void register(AnimationBuilder builder) {
  var biped = Armatures.BIPED.get();
  BATTLE_SCYTHE_SA1 = builder.nextAccessor("legacy/biped/battle_scythe/battle_scythe_sa1", accessor -> {
        LegacyACGBasicAttackAnimation animation = new LegacyACGBasicAttackAnimation(0.05f, accessor, Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.1833f, 0.2666f, 0.35f, 0.355f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.BLACK_KNIGHT), new AttackAnimation.Phase(0.355f, 0.4333f, 0.4833f, 0.5416f, 0.5416f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.BLACK_KNIGHT), new AttackAnimation.Phase(0.5416f, 0.58f, 0.6667f, 0.6667f, 0.6667f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.BLACK_KNIGHT), new AttackAnimation.Phase(0.6667f, 0.7666f, 0.8833f, 0.8833f, 0.8833f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.BLACK_KNIGHT), new AttackAnimation.Phase(0.8833f, 0.8833f, 1.05f, 1.05f, 1.05f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.BLACK_KNIGHT), new AttackAnimation.Phase(1.05f, 1.05f, 1.15f, 1.6f, 1.6f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.BLACK_KNIGHT), new AttackAnimation.Phase(1.6f, 1.65f, 1.7666f, 1.9666f, Float.MAX_VALUE, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.BLACK_KNIGHT)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NEUTRALIZE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.BLACK_KNIGHT).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, Float.valueOf(0.0f)).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, TimePairList.create((float[])new float[]{0.0f, 1.7f})).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, null).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, LegacyACGMoveCoord.TraceLockedTargetEx(3.0f)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, patch, speed, prevTime, time) -> 0.7f);
   animation.addEvents(
    AnimationEvent.InTimeEvent.create(0.4833f, afterImage(0.5, 35L), AnimationEvent.Side.CLIENT),
    AnimationEvent.InTimeEvent.create(0.6666f, afterImage((double)0.67f, 30L), AnimationEvent.Side.CLIENT),
    AnimationEvent.InTimeEvent.create(1.4666f, afterImage((double)1.4666f, 20L), AnimationEvent.Side.CLIENT));
   return animation;
  });
 }
 private static AnimationEvent.E0 afterImage(double poseTime, long lifetime) {
  return (patch, animation, args) -> {
   var entity = patch.getOriginal();
   // Modern EF has a global ID in place of the old namespace-ID / animation-ID pair.
   entity.level().addParticle(LegacyParticles.ENTITY_AFTER_IMAGE.get(),
    Double.longBitsToDouble(entity.getId()), Double.longBitsToDouble(0), Double.longBitsToDouble(BATTLE_SCYTHE_SA1.id()),
    poseTime, Double.longBitsToDouble(new Color(84, 16, 167, 50).getRGB()), Double.longBitsToDouble(lifetime));
  };
 }
}

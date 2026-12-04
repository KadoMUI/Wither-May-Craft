package com.voidjam.wmc.port.epicfight.heartpiercer;
import net.minecraft.world.InteractionHand;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.AnimationManager.AnimationBuilder;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.gameasset.Armatures;
/** Exact supplied RobertOn Heartpiercer constructor, migrated to modern accessors. */
public final class HeartpiercerAnimations {
 public static AnimationAccessor<AttackAnimation> HEARTPIERCER;
 public static void register(AnimationBuilder builder) {
  HEARTPIERCER=builder.nextAccessor("heartpiercer/biped/asanginxst_heartpiercer",accessor ->
   new MillionStabsAnimation(0.3f,accessor,Armatures.BIPED,
    new AttackAnimation.Phase(0.0f,0.1f,0.15f,0.34f,0.36f,0.38f,InteractionHand.MAIN_HAND,Armatures.BIPED.get().toolR,null),
    new AttackAnimation.Phase(0.38f,0.38f,0.4f,0.64f,0.66f,0.68f,InteractionHand.MAIN_HAND,Armatures.BIPED.get().toolR,null),
    new AttackAnimation.Phase(0.68f,0.68f,0.7f,0.9f,1.25f,1.25f,InteractionHand.MAIN_HAND,Armatures.BIPED.get().toolR,null)));
 }
 private HeartpiercerAnimations() {}
}

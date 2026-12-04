package com.voidjam.wmc.port.epicfight.animation;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.collider.Collider;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.api.animation.types.AttackAnimation;
/** EF 18 base attack behavior for WMC's original Tsunami. */
public final class LegacyPlainAttackAnimation extends LegacyAttackAnimation {
 public LegacyPlainAttackAnimation(float transition,float antic,float preDelay,float contact,float recovery,
     Collider collider,Joint joint,AnimationAccessor<? extends AttackAnimation> accessor,AssetAccessor<? extends Armature> armature) {
  super(transition,accessor,armature,new Phase(0,antic,preDelay,contact,recovery,Float.MAX_VALUE,joint,collider));
 }
}

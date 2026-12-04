package com.voidjam.wmc.port.lady;
import reascer.wom.gameasset.animations.weapons.AnimsNapoleon;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.types.StaticAnimation;
/** Exact six base-combo slots from WOMWeaponCapabilityPresets.NAPOLEON. */
public final class LadyMoves {
 public static java.util.List<AnimationAccessor<? extends StaticAnimation>> ground(){return java.util.List.of(AnimsNapoleon.NAPOLEON_AUTO_1,AnimsNapoleon.NAPOLEON_AUTO_2,AnimsNapoleon.NAPOLEON_AUTO_3,AnimsNapoleon.NAPOLEON_AUTO_4);}
 public static AnimationAccessor<? extends StaticAnimation> dash(){return AnimsNapoleon.NAPOLEON_AUSTERLITZ;}
 public static AnimationAccessor<? extends StaticAnimation> air(){return AnimsNapoleon.NAPOLEON_WATERLOW;}
 private LadyMoves(){}
}

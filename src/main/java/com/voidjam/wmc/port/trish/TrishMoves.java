package com.voidjam.wmc.port.trish;
import com.voidjam.wmc.port.epicfight.*;
import reascer.wom.gameasset.WOMAnimations;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.types.StaticAnimation;
/** All normal DSS and native Antitheus scythe ground slots woven into one sequence. */
public final class TrishMoves {
 public static java.util.List<AnimationAccessor<? extends StaticAnimation>> ground(){return java.util.List.of(
  Animations.TACHI_AUTO1,Animations.TACHI_AUTO2,WOMAnimations.ANTITHEUS_AUTO_1,WOMAnimations.ANTITHEUS_AUTO_2,
  LegacyCombatAnimations.RUINE_AUTO_2,LegacyCombatAnimations.RUINE_AUTO_3,WOMAnimations.ANTITHEUS_AUTO_3,WOMAnimations.ANTITHEUS_AUTO_4,SwordAnimations.TORMENT_AUTO_4);}
 public static AnimationAccessor<? extends StaticAnimation> dash(boolean scythe){return scythe?WOMAnimations.ANTITHEUS_AGRESSION:LegacyCombatAnimations.AGONY_CLAWSTRIKE;}
 public static AnimationAccessor<? extends StaticAnimation> air(boolean scythe){return scythe?WOMAnimations.ANTITHEUS_GUILLOTINE:SwordAnimations.TORMENT_CHARGED_ATTACK_3;}
 private TrishMoves(){}
}

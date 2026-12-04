package com.voidjam.wmc.port.nero;
import com.voidjam.wmc.port.epicfight.*;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.types.StaticAnimation;
public final class NeroMoves {
 public static java.util.List<AnimationAccessor<? extends StaticAnimation>> ground(){return java.util.List.of(SwordAnimations.TORMENT_BERSERK_AUTO_2,
  SwordAnimations.TORMENT_BERSERK_AUTO_1,
  LegacyCombatAnimations.TORMENT_AUTO_1,
  RedQueenAnimations.SOLAR_AUTO_2,
  SwordAnimations.TORMENT_BERSERK_AUTO_1,
  SwordAnimations.TORMENT_BERSERK_DASH,
  LegacyCombatAnimations.AGONY_CLAWSTRIKE,
  SwordAnimations.TORMENT_BERSERK_AUTO_2,
  SwordAnimations.TORMENT_BERSERK_AUTO_1,
  RedQueenAnimations.SOLAR_AUTO_4,
  RedQueenAnimations.SOLAR_AUTO_4_POLVORA,
  LegacyCombatAnimations.TORMENT_AUTO_2,
  LegacyCombatAnimations.TORMENT_AUTO_1,
  RedQueenAnimations.SOLAR_AUTO_1,
  SwordAnimations.TORMENT_BERSERK_AUTO_1,
  SwordAnimations.TORMENT_BERSERK_AUTO_2,
  LegacyCombatAnimations.TORMENT_AUTO_1,
  RedQueenAnimations.SOLAR_AUTO_2,
  RedQueenAnimations.SOLAR_AUTO_2_POLVORA);}
 public static AnimationAccessor<? extends StaticAnimation> dash(){return RedQueenAnimations.RUINE_COMET;}
 public static AnimationAccessor<? extends StaticAnimation> air(){return LegacyCombatAnimations.HERRSCHER_AUSROTTUNG;}
 private NeroMoves(){}
}

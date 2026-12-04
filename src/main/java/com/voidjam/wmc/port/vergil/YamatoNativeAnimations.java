package com.voidjam.wmc.port.vergil;

import com.hm.efn.gameasset.animations.EFNYamatoAnimations;
import com.hm.efn.gameasset.animations.EFNDodgeAnimations;
import com.hm.efn.gameasset.EFNAnimations;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.types.StaticAnimation;

final class YamatoNativeAnimations {
    static AnimationAccessor<? extends StaticAnimation> resolve(YamatoRepertoire.Move move) {
        return switch (move.animation()) {
            case "BIPED_PHANTOM_ASCENT_BACKWARD" -> Animations.BIPED_PHANTOM_ASCENT_BACKWARD;
            case "BIPED_PHANTOM_ASCENT_FORWARD" -> Animations.BIPED_PHANTOM_ASCENT_FORWARD;
            case "DMC5_V_JC" -> EFNAnimations.DMC5_V_JC;
            case "YAMATO_AERIALRAVE_AUTO1" -> EFNYamatoAnimations.YAMATO_AERIALRAVE_AUTO1;
            case "YAMATO_AERIALRAVE_AUTO2" -> EFNYamatoAnimations.YAMATO_AERIALRAVE_AUTO2;
            case "YAMATO_AERIALRAVE_AUTO3" -> EFNYamatoAnimations.YAMATO_AERIALRAVE_AUTO3;
            case "YAMATO_AIRFLUSH" -> EFNYamatoAnimations.YAMATO_AIRFLUSH;
            case "YAMATO_DIVORCE_AUTO1" -> EFNYamatoAnimations.YAMATO_DIVORCE_AUTO1;
            case "YAMATO_DIVORCE_AUTO2" -> EFNYamatoAnimations.YAMATO_DIVORCE_AUTO2;
            case "YAMATO_DIVORCE_AUTO3" -> EFNYamatoAnimations.YAMATO_DIVORCE_AUTO3;
            case "YAMATO_DRIVE" -> EFNYamatoAnimations.YAMATO_DRIVE;
            case "YAMATO_DRIVE_MOB" -> EFNYamatoAnimations.YAMATO_DRIVE_MOB;
            case "YAMATO_EXTEND_AUTO3" -> EFNYamatoAnimations.YAMATO_EXTEND_AUTO3;
            case "YAMATO_EXTEND_AUTO4" -> EFNYamatoAnimations.YAMATO_EXTEND_AUTO4;
            case "YAMATO_EXTEND_AUTO5" -> EFNYamatoAnimations.YAMATO_EXTEND_AUTO5;
            case "YAMATO_FLARECUT" -> EFNYamatoAnimations.YAMATO_FLARECUT;
            case "YAMATO_FLARECUT_REPAID" -> EFNYamatoAnimations.YAMATO_FLARECUT_REPAID;
            case "YAMATO_FLARECUT_RISING" -> EFNYamatoAnimations.YAMATO_FLARECUT_RISING;
            case "YAMATO_HELMBREAKER" -> EFNYamatoAnimations.YAMATO_HELMBREAKER;
            case "YAMATO_JUDEMENCUT" -> EFNYamatoAnimations.YAMATO_JUDEMENCUT;
            case "YAMATO_JUDEMENCUT_ALL" -> EFNYamatoAnimations.YAMATO_JUDEMENCUT_ALL;
            case "YAMATO_JUDEMENCUT_CHARGE" -> EFNYamatoAnimations.YAMATO_JUDEMENCUT_CHARGE;
            case "YAMATO_JUDEMENCUT_JUST" -> EFNYamatoAnimations.YAMATO_JUDEMENCUT_JUST;
            case "YAMATO_JUDEMENCUT_JUST_MOB" -> EFNYamatoAnimations.YAMATO_JUDEMENCUT_JUST_MOB;
            case "YAMATO_KILLERBEE" -> EFNYamatoAnimations.YAMATO_KILLERBEE;
            case "YAMATO_KILLERBEE_HIT" -> EFNYamatoAnimations.YAMATO_KILLERBEE_HIT;
            case "YAMATO_NORMAL_AUTO1" -> EFNYamatoAnimations.YAMATO_NORMAL_AUTO1;
            case "YAMATO_NORMAL_AUTO2" -> EFNYamatoAnimations.YAMATO_NORMAL_AUTO2;
            case "YAMATO_NORMAL_AUTO3" -> EFNYamatoAnimations.YAMATO_NORMAL_AUTO3;
            case "YAMATO_ORBIT_1" -> EFNYamatoAnimations.YAMATO_ORBIT_1;
            case "YAMATO_ORBIT_2" -> EFNYamatoAnimations.YAMATO_ORBIT_2;
            case "YAMATO_REPAIDSLASH" -> EFNYamatoAnimations.YAMATO_REPAIDSLASH;
            case "YAMATO_REPAIDSLASH_MOB" -> EFNYamatoAnimations.YAMATO_REPAIDSLASH_MOB;
            case "YAMATO_STEP_B" -> EFNDodgeAnimations.YAMATO_STEP_B;
            case "YAMATO_STEP_D" -> EFNDodgeAnimations.YAMATO_STEP_D;
            case "YAMATO_STEP_F" -> EFNDodgeAnimations.YAMATO_STEP_F;
            case "YAMATO_STEP_L" -> EFNDodgeAnimations.YAMATO_STEP_L;
            case "YAMATO_STEP_R" -> EFNDodgeAnimations.YAMATO_STEP_R;
            case "YAMATO_STEP_U" -> EFNDodgeAnimations.YAMATO_STEP_U;
            case "YAMATO_STOMP" -> EFNYamatoAnimations.YAMATO_STOMP;
            case "YAMATO_UPPERSLASH" -> EFNYamatoAnimations.YAMATO_UPPERSLASH;
            case "YAMATO_UPPERSLASH_HOLD" -> EFNYamatoAnimations.YAMATO_UPPERSLASH_HOLD;
            case "YAMATO_VOLCANOL" -> EFNYamatoAnimations.YAMATO_VOLCANOL;
            case "YAMATO_VOLCANOL_ALL" -> EFNYamatoAnimations.YAMATO_VOLCANOL_ALL;
            case "YAMATO_VOLCANOL_CHARGE" -> EFNYamatoAnimations.YAMATO_VOLCANOL_CHARGE;
            default -> throw new IllegalArgumentException("Unknown Nightfall Yamato animation: " + move.animation());
        };
    }
    private YamatoNativeAnimations() {}
}

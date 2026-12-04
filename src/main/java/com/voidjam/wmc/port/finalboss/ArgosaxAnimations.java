package com.voidjam.wmc.port.finalboss;

import net.minecraft.world.InteractionHand;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.AnimationManager.AnimationBuilder;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.property.MoveCoordFunctions;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.collider.OBBCollider;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.gameasset.EpicFightSounds;
import yesman.epicfight.world.damagesource.StunType;

/** Ten independent native EF contact windows, driven by a single three-second sword-arm animation. */
public final class ArgosaxAnimations {
    public static AnimationAccessor<AttackAnimation> SWORD_FRENZY;

    public static void register(AnimationBuilder builder) {
        SWORD_FRENZY = builder.nextAccessor("finalboss/argosax_sword_frenzy", accessor -> {
            var biped = Armatures.BIPED.get();
            // Broad frontal sweep scaled to the oversized blade, with space behind
            // Argosax and beyond its reach for players to step out of the combo.
            var collider = new OBBCollider(2.15, 1.6, 2.15, 0, .55, -2.15);
            var phases = new AttackAnimation.Phase[FinalBossRules.ARGOSAX_STRIKES];
            for (int strike = 0; strike < phases.length; strike++) {
                float start = FinalBossRules.argosaxPhaseStart(strike);
                float end = FinalBossRules.argosaxPhaseStart(strike + 1);
                phases[strike] = new AttackAnimation.Phase(start, start + .025F, start + .10F,
                    start + .225F, end, end, InteractionHand.MAIN_HAND, biped.rootJoint, collider);
            }
            var animation = new AttackAnimation(.05F, accessor, Armatures.BIPED, phases);
            animation.addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE);
            animation.addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true);
            animation.addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, MoveCoordFunctions.RAW_COORD);
            animation.addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, MoveCoordFunctions.RAW_COORD);
            for (int strike = 0; strike < phases.length; strike++) {
                animation.addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get(), strike);
                animation.addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_HIT.get(), strike);
                // No forced hit-stun on the defender: every next hit remains defendable.
                animation.addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE, strike);
            }
            return animation;
        });
    }

    private ArgosaxAnimations() {}
}

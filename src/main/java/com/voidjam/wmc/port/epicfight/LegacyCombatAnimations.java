package com.voidjam.wmc.port.epicfight;

import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import com.voidjam.wmc.port.epicfight.animation.BasicMultipleAttackAnimation;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.AnimationManager.AnimationBuilder;
import yesman.epicfight.api.animation.Keyframe;
import yesman.epicfight.api.animation.TransformSheet;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.utils.TimePairList;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.particle.EpicFightParticles;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.damagesource.EpicFightDamageTypeTags;
import yesman.epicfight.world.damagesource.StunType;
import yesman.epicfight.gameasset.EpicFightSounds;

/** Complete original definitions for the attacks whose helper dependencies are ported. */
public final class LegacyCombatAnimations {
    private LegacyCombatAnimations() {}
    public static AnimationAccessor<BasicMultipleAttackAnimation> AGONY_CLAWSTRIKE;
    public static AnimationAccessor<BasicMultipleAttackAnimation> HERRSCHER_AUSROTTUNG;
    public static AnimationAccessor<BasicMultipleAttackAnimation> KATANA_DASH;
    public static AnimationAccessor<BasicMultipleAttackAnimation> RUINE_AUTO_2;
    public static AnimationAccessor<BasicMultipleAttackAnimation> RUINE_AUTO_3;
    public static AnimationAccessor<BasicMultipleAttackAnimation> TORMENT_AUTO_1;
    public static AnimationAccessor<BasicMultipleAttackAnimation> TORMENT_AUTO_2;
    public static AnimationAccessor<BasicMultipleAttackAnimation> TORMENT_BERSERK_CONVERT;
    public static AnimationAccessor<BasicMultipleAttackAnimation> TORMENT_CHARGED_ATTACK_2;

    public static void register(AnimationBuilder builder) {
        var biped = Armatures.BIPED.get();
        AGONY_CLAWSTRIKE = builder.nextAccessor("legacy/biped/combat/agony_clawstrike", accessor -> new BasicMultipleAttackAnimation(0.05f, accessor, Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.35f, 0.6f, 0.95f, Float.MAX_VALUE, biped.toolR, LegacyColliders.AGONY_AIRSLASH)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)2.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_RUSH_FINISHER.get()).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.BLADE_RUSH_SKILL).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.4f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false));
        HERRSCHER_AUSROTTUNG = builder.nextAccessor("legacy/biped/combat/herrscher_ausrottung", accessor -> new BasicMultipleAttackAnimation(0.05f, accessor, Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.15f, 0.3f, 0.35f, 0.35f, biped.toolR, null), new AttackAnimation.Phase(0.35f, 0.45f, 0.6f, 0.65f, 0.65f, biped.toolR, null), new AttackAnimation.Phase(0.65f, 0.85f, 1.0f, 1.0f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.8f), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.8f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)4.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)2.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.4f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, TimePairList.create((float[])new float[]{0.0f, 1.0f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, previousElapsedTime, elapsedTime) -> {
            if (elapsedTime >= 1.15f && elapsedTime < 1.5f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).getX();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).getY();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).getZ();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).level().getBlockState(BlockPos.containing(new Vec3((double)dpx, (double)dpy, (double)dpz)));
                while ((block.getBlock() instanceof BushBlock || block.isAir()) && !block.is(Blocks.VOID_AIR)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).level().getBlockState(BlockPos.containing(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
                }
                float distanceToGround = (float)Math.max(Math.abs(((LivingEntity)entitypatch.getOriginal()).getY() - (double)dpy) - 1.0, 0.0);
                return 1.0f - (1.0f / (-distanceToGround - 1.0f) + 1.0f);
            }
            return 1.0f;
        }));
        KATANA_DASH = builder.nextAccessor("legacy/biped/combat/katana_dash", accessor -> new BasicMultipleAttackAnimation(0.05f, 0.4f, 0.7f, 0.95f, null, biped.toolR, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.FALL).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.4f)));
        RUINE_AUTO_2 = builder.nextAccessor("legacy/biped/combat/ruine_auto_2", accessor -> new BasicMultipleAttackAnimation(0.1f, accessor, Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.05f, 0.25f, 0.3f, 0.3f, biped.toolR, null), new AttackAnimation.Phase(0.3f, 0.35f, 0.6f, 0.65f, 0.65f, biped.toolR, null), new AttackAnimation.Phase(0.65f, 0.65f, 0.75f, 0.8f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)1.3f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.55f)));
        RUINE_AUTO_3 = builder.nextAccessor("legacy/biped/combat/ruine_auto_3", accessor -> new BasicMultipleAttackAnimation(0.05f, accessor, Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.3f, 0.5f, 0.55f, 0.55f, biped.toolR, null), new AttackAnimation.Phase(0.55f, 0.65f, 0.85f, 1.0f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.9f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.35f)));
        TORMENT_AUTO_1 = builder.nextAccessor("legacy/biped/combat/torment_auto_1", accessor -> new BasicMultipleAttackAnimation(0.15f, 0.2f, 0.6f, 0.65f, null, biped.toolR, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.1f)));
        TORMENT_AUTO_2 = builder.nextAccessor("legacy/biped/combat/torment_auto_2", accessor -> new BasicMultipleAttackAnimation(0.2f, 0.2f, 0.5f, 0.6f, null, biped.toolR, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.1f)));
        TORMENT_BERSERK_CONVERT = builder.nextAccessor("legacy/biped/skill/torment_berserk_convert", accessor -> new BasicMultipleAttackAnimation(0.05f, 0.6f, 1.35f, 1.7f, LegacyColliders.PLUNDER_PERDITION, biped.rootJoint, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.ENDERMAN_SCREAM).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, SoundEvents.BLASTFURNACE_FIRE_CRACKLE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter((float)8.0f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.setter((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.setter((float)20.0f)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, Float.valueOf(1.5f)));
        TORMENT_CHARGED_ATTACK_2 = builder.nextAccessor("legacy/biped/combat/torment_charged_attack_2", accessor -> new BasicMultipleAttackAnimation(0.05f, 0.25f, 0.4f, 1.0f, null, biped.toolR, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.FALL).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.0f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, TimePairList.create((float[])new float[]{0.15f, 0.65f})).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (entitypatch instanceof PlayerPatch) {
                PlayerPatch playerPatch = (PlayerPatch)entitypatch;
                if (!self.getRealAnimation().get().getProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false) && attackTarget != null) {
                    TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                    Keyframe[] keyframes = transform.getKeyframes();
                    int startFrame = 0;
                    int endFrame = transform.getKeyframes().length - 1;
                    Vec3f keyLast = keyframes[endFrame].transform().translation();
                    Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).getEyePosition();
                    Vec3 targetpos = attackTarget.position();
                    float horizontalDistance = Math.max((float)targetpos.subtract(pos).horizontalDistance() * (1.0f + 1.0f / playerPatch.getAttackSpeed(InteractionHand.MAIN_HAND)) - (attackTarget.getBbWidth() + ((LivingEntity)entitypatch.getOriginal()).getBbWidth()) * 0.75f, 0.0f);
                    Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                    float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                    for (int i = startFrame; i <= endFrame; ++i) {
                        Vec3f translation = keyframes[i].transform().translation();
                        translation.z *= scale;
                    }
                    transformSheet.readFrom(transform);
                } else {
                    transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
                }
            }
        }));
    }
}

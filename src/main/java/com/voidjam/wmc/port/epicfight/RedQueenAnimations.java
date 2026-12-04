package com.voidjam.wmc.port.epicfight;
import java.util.*;
import net.minecraft.core.*;
import net.minecraft.core.particles.*;
import net.minecraft.sounds.*;
import net.minecraft.server.level.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.phys.*;
import com.voidjam.wmc.port.epicfight.animation.*;
import yesman.epicfight.api.animation.*;
import yesman.epicfight.api.animation.AnimationManager.*;
import yesman.epicfight.api.animation.property.*;
import yesman.epicfight.api.animation.types.*;
import yesman.epicfight.api.utils.*;
import yesman.epicfight.api.utils.math.*;
import yesman.epicfight.gameasset.*;
import yesman.epicfight.particle.*;
import yesman.epicfight.skill.*;
import yesman.epicfight.world.capabilities.entitypatch.*;
import yesman.epicfight.world.capabilities.entitypatch.player.*;
import yesman.epicfight.world.damagesource.*;
/** Original Red Queen attacks, migrated to accessor-based registration. */
public final class RedQueenAnimations {
 public static AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_AUTO_1;
 public static AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_AUTO_2;
 public static AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_AUTO_4;
 public static AnimationAccessor<BasicAttackNoAntiStunAnimation> SOLAR_AUTO_2_POLVORA;
 public static AnimationAccessor<BasicAttackNoAntiStunAnimation> SOLAR_AUTO_4_POLVORA;
 public static AnimationAccessor<BasicMultipleAttackAnimation> RUINE_COMET;
 public static void register(AnimationBuilder builder) {
 var biped=Armatures.BIPED.get();
SOLAR_AUTO_1 = builder.nextAccessor("legacy/biped/combat/solar_auto_1", accessor -> new BasicMultipleAttackAnimation(0.05f, 0.4f, 0.7f, 0.75f, null, biped.toolR, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)0.2f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.SOLAR_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_RUSH_FINISHER.get()).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true));
SOLAR_AUTO_2 = builder.nextAccessor("legacy/biped/combat/solar_auto_2", accessor -> new BasicMultipleAttackAnimation(0.15f, 0.65f, 0.8f, 1.0f, null, biped.toolR, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.SOLAR_HIT_UP).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_RUSH_FINISHER.get()).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.1f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false).addEvents(new AnimationEvent.InTimeEvent[]{AnimationEvent.InTimeEvent.create((float)0.8f, (AnimationEvent.E0)RedQueenEvents.SOLAR_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)}));
SOLAR_AUTO_4 = builder.nextAccessor("legacy/biped/combat/solar_auto_4", accessor -> new BasicMultipleAttackAnimation(0.15f, 0.25f, 0.4f, 0.45f, null, biped.toolR, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.SOLAR_HIT_UP).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_RUSH_FINISHER.get()).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.1f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true));
SOLAR_AUTO_2_POLVORA = builder.nextAccessor("legacy/biped/skill/solar_auto_2_polvora", accessor -> new BasicAttackNoAntiStunAnimation(0.05f, 0.3f, 0.35f, 0.35f, LegacyColliders.SOLAR_HORNO, biped.rootJoint, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)0.3f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.SOLAR_POLVORA_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, LegacySwordSounds.SOLAR_HIT.get()).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true).addEvents(new AnimationEvent.InTimeEvent[]{AnimationEvent.InTimeEvent.create((float)0.3f, (AnimationEvent.E0)SwordEvents.TORMENT_GROUNDSLAM, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)}));
SOLAR_AUTO_4_POLVORA = builder.nextAccessor("legacy/biped/skill/solar_auto_4_polvora", accessor -> new BasicAttackNoAntiStunAnimation(0.05f, 0.25f, 0.5f, 0.75f, LegacyColliders.SOLAR_CHISPEAR, biped.toolR, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.SOLAR_HIT_UP).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_RUSH_FINISHER.get()).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true).addEvents(new AnimationEvent.InTimeEvent[]{AnimationEvent.InTimeEvent.create((float)0.35f, (AnimationEvent.E0)RedQueenEvents.SOLAR_CHISPEAR, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)}));
RUINE_COMET = builder.nextAccessor("legacy/biped/combat/ruine_comet", accessor -> new BasicMultipleAttackAnimation(0.05f, 0.25f, 0.55f, 0.75f, LegacyColliders.RUINE_COMET, biped.toolR, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(LegacyExtraDamage.WOM_TARGET_CURRENT_HEALTH.create(new float[]{0.05f}))).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)1.8f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, 20).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.25f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, false).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, TimePairList.create((float[])new float[]{0.0f, 0.3f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, previousElapsedTime, elapsedTime) -> {
            if (elapsedTime >= 0.35f && elapsedTime < 0.45f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).getX();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).getY();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).getZ();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).level().getBlockState((BlockPos)BlockPos.containing((double)dpx, (double)dpy, (double)dpz));
                while ((block.getBlock() instanceof BushBlock || block.isAir()) && !block.is(Blocks.VOID_AIR)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).level().getBlockState((BlockPos)BlockPos.containing((double)dpx, (double)(dpy -= 1.0f), (double)dpz));
                }
                float distanceToGround = (float)Math.max(Math.abs(((LivingEntity)entitypatch.getOriginal()).getY() - (double)dpy) - 1.0, 0.0);
                LivingEntity livingentity = (LivingEntity)entitypatch.getOriginal();
                Vec3f direction = new Vec3f(2.5f, -0.25f, 0.0f);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yBodyRotO + 90.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                AABB box = AABB.ofSize((Vec3)((LivingEntity)entitypatch.getOriginal()).getPosition(1.0f), (double)3.0, (double)3.0, (double)3.0);
                List list = ((LivingEntity)entitypatch.getOriginal()).level().getEntities(entitypatch.getOriginal(), box);
                if (distanceToGround > 0.5f && list.size() == 0) {
                    livingentity.move(MoverType.SELF, direction.toDoubleVector());
                    return 0.05f;
                }
                return 1.0f;
            }
            return 1.0f;
        }).addEvents(new AnimationEvent.InTimeEvent[]{AnimationEvent.InTimeEvent.create((float)0.25f, (AnimationEvent.E0)RedQueenEvents.RUINE_COMET_AIRBURST, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create((float)0.5f, (AnimationEvent.E0)RedQueenEvents.RUINE_COMET_GROUNDTHRUST, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)}));
 }
}

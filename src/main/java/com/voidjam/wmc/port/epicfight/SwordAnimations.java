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
/** Original Force Edge and Sparda definitions; immutable source clips. */
public final class SwordAnimations {
 public static AnimationAccessor<BasicMultipleAttackAnimation> TORMENT_AUTO_4;
 public static AnimationAccessor<BasicMultipleAttackAnimation> TORMENT_CHARGED_ATTACK_1;
 public static AnimationAccessor<BasicMultipleAttackAnimation> TORMENT_CHARGED_ATTACK_3;
 public static AnimationAccessor<BasicMultipleAttackAnimation> TORMENT_BERSERK_AUTO_1;
 public static AnimationAccessor<BasicMultipleAttackAnimation> TORMENT_BERSERK_AUTO_2;
 public static AnimationAccessor<BasicMultipleAttackAnimation> TORMENT_BERSERK_DASH;
 public static AnimationAccessor<LegacyPlainAttackAnimation> TSUNAMI, TSUNAMI_REINFORCED;
 public static void register(AnimationBuilder builder) {
 var biped=Armatures.BIPED.get();
 TORMENT_AUTO_4 = builder.nextAccessor("legacy/biped/combat/torment_auto_4", accessor -> new BasicMultipleAttackAnimation(0.25f, accessor, Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.15f, 0.3f, 0.4f, 0.4f, biped.toolR, null), new AttackAnimation.Phase(0.4f, 0.4f, 0.55f, 0.9f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)0.7f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)).addEvents(new AnimationEvent.InTimeEvent[]{AnimationEvent.InTimeEvent.create((float)0.55f, (AnimationEvent.E0)SwordEvents.TORMENT_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)}));
 TORMENT_CHARGED_ATTACK_1 = builder.nextAccessor("legacy/biped/combat/torment_charged_attack_1", accessor -> new BasicMultipleAttackAnimation(0.05f, accessor, Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.2f, 0.5f, 0.55f, 0.55f, biped.toolR, null), new AttackAnimation.Phase(0.55f, 0.6f, 0.85f, 0.9f, 0.9f, biped.toolR, null), new AttackAnimation.Phase(0.9f, 1.2f, 1.35f, 1.55f, Float.MAX_VALUE, biped.rootJoint, LegacyColliders.TORMENT_BERSERK_AIRSLAM)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.6f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.6f), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.multiplier((float)2.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.multiplier((float)2.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)0.7f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, TimePairList.create((float[])new float[]{0.7f, 1.0f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, previousElapsedTime, elapsedTime) -> {
            if (elapsedTime >= 1.0f && elapsedTime < 1.3f) {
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
        }).addEvents(new AnimationEvent.InTimeEvent[]{AnimationEvent.InTimeEvent.create((float)1.3f, (AnimationEvent.E0)SwordEvents.TORMENT_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)}));
 TORMENT_CHARGED_ATTACK_3 = builder.nextAccessor("legacy/biped/combat/torment_charged_attack_3", accessor -> new BasicMultipleAttackAnimation(0.05f, 1.0f, 1.2f, 1.5f, LegacyColliders.TORMENT_BERSERK_AIRSLAM, biped.rootJoint, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)3.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.multiplier((float)3.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.KNOCKDOWN).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.1f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, TimePairList.create((float[])new float[]{0.35f, 0.9f})).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, previousElapsedTime, elapsedTime) -> {
            if (elapsedTime >= 0.9f && elapsedTime < 1.15f) {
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
        }).addEvents(new AnimationEvent.InTimeEvent[]{AnimationEvent.InTimeEvent.create((float)0.35f, (AnimationEvent.E0)SwordEvents.AGONY_AIRBURST_JUMP, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create((float)1.15f, (AnimationEvent.E0)SwordEvents.TORMENT_GROUNDSLAM, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)}));
 TORMENT_BERSERK_AUTO_1 = builder.nextAccessor("legacy/biped/skill/torment_berserk_auto_1", accessor -> new BasicMultipleAttackAnimation(0.2f, 0.1f, 0.35f, 0.65f, null, biped.toolR, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.1f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.multiplier((float)3.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_RUSH_FINISHER.get()).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.OVERBLOOD_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(0.75f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, Float.valueOf(1.5f)));
 TORMENT_BERSERK_AUTO_2 = builder.nextAccessor("legacy/biped/skill/torment_berserk_auto_2", accessor -> new BasicMultipleAttackAnimation(0.2f, 0.1f, 0.55f, 0.7f, null, biped.toolR, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.1f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.multiplier((float)3.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_RUSH_FINISHER.get()).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.OVERBLOOD_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(0.75f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, Float.valueOf(1.5f)));
 TORMENT_BERSERK_DASH = builder.nextAccessor("legacy/biped/skill/torment_berserk_dash", accessor -> new BasicMultipleAttackAnimation(0.15f, accessor, Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.2f, 0.3f, 0.35f, 0.35f, biped.rootJoint, LegacyColliders.TORMENT_BERSERK_DASHSLAM), new AttackAnimation.Phase(0.35f, 0.5f, 0.6f, 0.65f, 0.65f, biped.rootJoint, LegacyColliders.TORMENT_BERSERK_DASHSLAM), new AttackAnimation.Phase(0.65f, 0.9f, 1.0f, 1.2f, Float.MAX_VALUE, biped.rootJoint, LegacyColliders.TORMENT_BERSERK_DASHSLAM)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0])), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f), 2).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0])), 2).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.multiplier((float)3.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.multiplier((float)3.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.multiplier((float)3.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.0f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, false).addEvents(new AnimationEvent.InTimeEvent[]{AnimationEvent.InTimeEvent.create((float)0.4f, (AnimationEvent.E0)SwordEvents.TORMENT_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create((float)0.7f, (AnimationEvent.E0)SwordEvents.TORMENT_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create((float)1.15f, (AnimationEvent.E0)SwordEvents.TORMENT_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)}));
 TSUNAMI = builder.nextAccessor("legacy/biped/skill/tsunami", accessor -> new LegacyPlainAttackAnimation(0.2f, 0.2f, 0.35f, 1.0f, 1.8f, ColliderPreset.BIPED_BODY_COLLIDER, biped.rootJoint, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.adder(10.0f)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, MoveCoordFunctions.RAW_COORD).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, Boolean.valueOf(true)).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, TimePairList.create(0.2f, 1.1f)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE).addEvents(AnimationProperty.StaticAnimationProperty.ON_END_EVENTS, AnimationEvent.SimpleEvent.create(Animations.ReusableSources.RESTORE_BOUNDING_BOX, AnimationEvent.Side.BOTH)).addEvents(AnimationProperty.StaticAnimationProperty.TICK_EVENTS, AnimationEvent.SimpleEvent.create(Animations.ReusableSources.RESIZE_BOUNDING_BOX, AnimationEvent.Side.BOTH).params(EntityDimensions.scalable((float)0.6f, (float)1.0f))).addEvents(AnimationEvent.InPeriodEvent.create(0.35f, 1.0f, (entitypatch, animation, params) -> {
            Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).position();
            for (int x = -1; x <= 1; x += 2) {
                for (int z = -1; z <= 1; z += 2) {
                    Vec3 rand = new Vec3(Math.random() * (double)x, Math.random(), Math.random() * (double)z).normalize().scale(2.0);
                    ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)EpicFightParticles.TSUNAMI_SPLASH.get(), pos.x + rand.x, pos.y + rand.y - 1.0, pos.z + rand.z, rand.x * 0.1, rand.y * 0.1, rand.z * 0.1);
                }
            }
        }, AnimationEvent.Side.CLIENT)).addEvents(AnimationEvent.InTimeEvent.create(0.35f, (entitypatch, animation, params) -> entitypatch.playSound(SoundEvents.TRIDENT_RIPTIDE_3, 0.0f, 0.0f), AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create(0.35f, (entitypatch, animation, params) -> {
            if (((LivingEntity)entitypatch.getOriginal()).onGround()) {
                entitypatch.setAirborneState(true);
            }
        }, AnimationEvent.Side.SERVER)));
 TSUNAMI_REINFORCED = builder.nextAccessor("legacy/biped/skill/tsunami_reinforced", accessor -> new LegacyPlainAttackAnimation(0.2f, 0.2f, 0.35f, 0.65f, 1.3f, ColliderPreset.BIPED_BODY_COLLIDER, biped.rootJoint, accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.adder(10.0f)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, MoveCoordFunctions.RAW_COORD).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, Boolean.valueOf(true)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, MoveCoordFunctions.RAW_COORD_WITH_X_ROT).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, MoveCoordFunctions.RAW_COORD_WITH_X_ROT).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, TimePairList.create(0.15f, 0.85f)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, Animations.ReusableSources.ROOT_X_MODIFIER).addEvents(AnimationProperty.StaticAnimationProperty.ON_END_EVENTS, AnimationEvent.SimpleEvent.create(Animations.ReusableSources.RESTORE_BOUNDING_BOX, AnimationEvent.Side.BOTH)).addEvents(AnimationProperty.StaticAnimationProperty.TICK_EVENTS, AnimationEvent.SimpleEvent.create(Animations.ReusableSources.RESIZE_BOUNDING_BOX, AnimationEvent.Side.BOTH).params(EntityDimensions.scalable((float)0.6f, (float)1.0f))).addEvents(AnimationEvent.InPeriodEvent.create(0.35f, 1.0f, (entitypatch, animation, params) -> {
            Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).position();
            for (int x = -1; x <= 1; x += 2) {
                for (int z = -1; z <= 1; z += 2) {
                    Vec3 rand = new Vec3(Math.random() * (double)x, Math.random(), Math.random() * (double)z).normalize().scale(2.0);
                    ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)EpicFightParticles.TSUNAMI_SPLASH.get(), pos.x + rand.x, pos.y + rand.y - 1.0, pos.z + rand.z, rand.x * 0.1, rand.y * 0.1, rand.z * 0.1);
                }
            }
        }, AnimationEvent.Side.CLIENT)).addEvents(AnimationEvent.InTimeEvent.create(0.35f, (entitypatch, animation, params) -> entitypatch.playSound(SoundEvents.TRIDENT_RIPTIDE_3, 0.0f, 0.0f), AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create(0.35f, (entitypatch, animation, params) -> {
            if (((LivingEntity)entitypatch.getOriginal()).onGround()) {
                entitypatch.setAirborneState(true);
            }
        }, AnimationEvent.Side.SERVER)));
 }
}

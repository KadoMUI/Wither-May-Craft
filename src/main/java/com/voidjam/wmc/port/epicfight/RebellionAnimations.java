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
/** Original WoM 18.1.7.38 Rebellion definitions, without retiming. */
public final class RebellionAnimations {
 public static AnimationAccessor<BasicMultipleAttackAnimation> AGONY_AUTO_4;
 public static AnimationAccessor<BasicMultipleAttackAnimation> RUINE_AUTO_4;
 public static AnimationAccessor<SpecialAttackAnimation> RUINE_PLUNDER;
 public static AnimationAccessor<SpecialAttackAnimation> RUINE_EXPIATION;
 public static AnimationAccessor<SpecialAttackAnimation> RUINE_REDEMPTION;
 public static void register(AnimationBuilder builder) {
 var biped=Armatures.BIPED.get();
 AGONY_AUTO_4 = builder.nextAccessor("legacy/biped/combat/agony_auto_4", accessor -> new BasicMultipleAttackAnimation(0.05f, accessor, Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.1f, 0.2f, 0.25f, 0.25f, biped.toolR, null), new AttackAnimation.Phase(0.25f, 0.25f, 0.35f, 0.55f, 0.55f, biped.toolR, null), new AttackAnimation.Phase(0.55f, 0.55f, 0.7f, 0.95f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.6f)).addEvents(new AnimationEvent.InTimeEvent[]{AnimationEvent.InTimeEvent.create((float)1.3f, (AnimationEvent.E0)RebellionEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create((float)1.5f, (AnimationEvent.E0)RebellionEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create((float)1.7f, (AnimationEvent.E0)RebellionEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create((float)2.05f, (AnimationEvent.E0)RebellionEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)}));
 RUINE_AUTO_4 = builder.nextAccessor("legacy/biped/combat/ruine_auto_4", accessor -> new BasicMultipleAttackAnimation(0.05f, accessor, Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.3f, 0.5f, 0.55f, 0.55f, biped.toolR, LegacyColliders.RUINE_COMET), new AttackAnimation.Phase(0.55f, 0.8f, 1.05f, 1.45f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(LegacyExtraDamage.TARGET_LOST_HEALTH.create(new float[]{0.1f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)2.4f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)2.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.5f)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (!self.getRealAnimation().get().getProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false) && attackTarget != null) {
                TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                Keyframe[] keyframes = transform.getKeyframes();
                int startFrame = 0;
                int endFrame = transform.getKeyframes().length - 1;
                Vec3f keyLast = keyframes[endFrame].transform().translation();
                Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).getEyePosition();
                Vec3 targetpos = attackTarget.position();
                float horizontalDistance = Math.max((float)targetpos.subtract(pos).horizontalDistance() - (attackTarget.getBbWidth() + ((LivingEntity)entitypatch.getOriginal()).getBbWidth()) * 0.75f, 0.0f);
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
        }).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (self, entitypatch, transformSheet) -> {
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
        }).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false).addEvents(new AnimationEvent.InTimeEvent[]{AnimationEvent.InTimeEvent.create((float)0.4f, (AnimationEvent.E0)RebellionEvents.RUINE_COMET_AIRBURST, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)}));
 RUINE_PLUNDER = builder.nextAccessor("legacy/biped/skill/ruine_plunder", accessor -> new SpecialAttackAnimation(0.05f, accessor, Armatures.BIPED, new AttackAnimation.Phase(0.0f, 1.1f, 1.25f, 1.85f, 1.85f, biped.rootJoint, LegacyColliders.PLUNDER_PERDITION), new AttackAnimation.Phase(1.85f, 1.85f, 2.2f, 3.35f, Float.MAX_VALUE, biped.rootJoint, LegacyColliders.PLUNDER_PERDITION)).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_HIT.get(), 0).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.RUINE_PLUNDER_SWORD, 0).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.setter((float)20.0f), 0).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.7f), 0).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD, 0).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE, 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.3f), 0).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0])), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.setter((float)20.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_HIT.get(), 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.0f)));
 RUINE_EXPIATION = builder.nextAccessor("legacy/biped/skill/ruine_expiation", accessor -> new SpecialAttackAnimation(0.1f, accessor, Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.25f, 0.35f, 0.4f, 0.4f, biped.rootJoint, LegacyColliders.SHOULDER_BUMP), new AttackAnimation.Phase(0.4f, 0.65f, 0.8f, 1.2f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.8f), 0).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)3.0f), 0).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_HIT.get(), 0).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.RUINE_PLUNDER_SWORD, 0).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(LegacyExtraDamage.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.5f})), 0).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 0).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD, 0).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)3.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_HIT.get(), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(LegacyExtraDamage.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.5f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.3f)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (entitypatch instanceof PlayerPatch) {
                if (!self.getRealAnimation().get().getProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false) && attackTarget != null) {
                    TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                    Keyframe[] keyframes = transform.getKeyframes();
                    int startFrame = 0;
                    int endFrame = transform.getKeyframes().length - 1;
                    Vec3f keyLast = keyframes[endFrame].transform().translation();
                    Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).getEyePosition();
                    Vec3 targetpos = attackTarget.position();
                    float horizontalDistance = Math.max((float)targetpos.subtract(pos).horizontalDistance() * 1.5f - (attackTarget.getBbWidth() + ((LivingEntity)entitypatch.getOriginal()).getBbWidth()) * 0.75f, 0.0f);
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
        }).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (entitypatch instanceof PlayerPatch) {
                if (!self.getRealAnimation().get().getProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false) && attackTarget != null) {
                    TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                    Keyframe[] keyframes = transform.getKeyframes();
                    int startFrame = 0;
                    int endFrame = transform.getKeyframes().length - 1;
                    Vec3f keyLast = keyframes[endFrame].transform().translation();
                    Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).getEyePosition();
                    Vec3 targetpos = attackTarget.position();
                    float horizontalDistance = Math.max((float)targetpos.subtract(pos).horizontalDistance() * 1.5f - (attackTarget.getBbWidth() + ((LivingEntity)entitypatch.getOriginal()).getBbWidth()) * 0.75f, 0.0f);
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
        }).addEvents(new AnimationEvent.InTimeEvent[]{AnimationEvent.InTimeEvent.create((float)0.1f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                boolean hypervitality;
                LivingEntity entity = (LivingEntity)entitypatch.getOriginal();
                PlayerPatch playerPatch = (PlayerPatch)entitypatch;
                boolean bl = hypervitality = playerPatch.getSkill(EpicFightSkills.HYPERVITALITY) != null;
                if (((LivingEntity)entitypatch.getOriginal()).getLastHurtMob() != null && (playerPatch.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getStack() > 1 || ((ServerPlayer)entitypatch.getOriginal()).isCreative() || hypervitality && playerPatch.getStamina() > 6.0f)) {
                    LivingEntity target = ((LivingEntity)entitypatch.getOriginal()).getLastHurtMob();
                    if (playerPatch.getSkill(EpicFightSkills.HYPERVITALITY) != null && playerPatch.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getStack() == 1) {
                        com.voidjam.wmc.port.epicfight.rebellion.RebellionSkills.consumeStamina(playerPatch,6.0f);
                    }
                    if (target != null) {
                        double offset = 4.0;
                        double referenceX = target.getX();
                        double referenceY = target.getY();
                        double referenceZ = target.getZ();
                        float referenceYaw = entity.yHeadRot;
                        double newX = referenceX + offset * Math.sin(Math.toRadians(referenceYaw));
                        double newZ = referenceZ - offset * Math.cos(Math.toRadians(referenceYaw));
                        double newY = referenceY;
                        entity.teleportTo(newX, newY, newZ);
                        entity.setDeltaMovement(target.getDeltaMovement());
                    }
                    ((ServerLevel)entity.level()).sendParticles((ParticleOptions)ParticleTypes.REVERSE_PORTAL, entity.getX(), entity.getY() + 1.0, entity.getZ(), 60, 0.05, 0.05, 0.05, 0.5);
                    entity.level().playSound(null, entity.xo, entity.yo + 1.0, entity.zo, SoundEvents.ENDERMAN_TELEPORT, entity.getSoundSource(), 2.0f, 1.0f - (new Random().nextFloat() - 0.5f) * 0.2f);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create((float)0.05f, (entitypatch, self, params) -> {
            if (((LivingEntity)entitypatch.getOriginal()).getLastHurtMob() != null && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getStack() > 1) {
                LivingEntity entity = (LivingEntity)entitypatch.getOriginal();
                ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)LegacyParticles.WHITE_AFTER_IMAGE.get(), entity.getX(), entity.getY(), entity.getZ(), Double.longBitsToDouble(entity.getId()), 0.0, 0.0);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)}));
 RUINE_REDEMPTION = builder.nextAccessor("legacy/biped/skill/ruine_redemption", accessor -> new SpecialAttackAnimation(0.05f, accessor, Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.6f, 0.75f, 1.0f, Float.MAX_VALUE, biped.rootJoint, LegacyColliders.RUINE_REDEMPTION)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.8f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_HIT.get()).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, LegacyParticles.RUINE_PLUNDER_SWORD).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(LegacyExtraDamage.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.5f}))).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.45f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, TimePairList.create((float[])new float[]{0.0f, 0.8f})).addEvents(new AnimationEvent.InTimeEvent[]{AnimationEvent.InTimeEvent.create((float)0.15f, (entitypatch, self, params) -> {
            if (!entitypatch.isLogicalClient() && entitypatch instanceof PlayerPatch) {
                boolean hypervitality;
                LivingEntity entity = (LivingEntity)entitypatch.getOriginal();
                PlayerPatch playerPatch = (PlayerPatch)entitypatch;
                boolean bl = hypervitality = playerPatch.getSkill(EpicFightSkills.HYPERVITALITY) != null;
                if (((LivingEntity)entitypatch.getOriginal()).getLastHurtMob() != null && (playerPatch.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getStack() > 1 || ((ServerPlayer)entitypatch.getOriginal()).isCreative() || hypervitality && playerPatch.getStamina() > 6.0f)) {
                    LivingEntity target = ((LivingEntity)entitypatch.getOriginal()).getLastHurtMob();
                    if (playerPatch.getSkill(EpicFightSkills.HYPERVITALITY) != null && playerPatch.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getStack() == 1) {
                        com.voidjam.wmc.port.epicfight.rebellion.RebellionSkills.consumeStamina(playerPatch,6.0f);
                    }
                    if (target != null) {
                        double offset = 4.0;
                        double referenceX = target.getX();
                        double referenceY = target.getY();
                        double referenceZ = target.getZ();
                        double newX = referenceX;
                        double newZ = referenceZ;
                        double newY = referenceY + offset;
                        entity.teleportTo(newX, newY, newZ);
                        entity.setDeltaMovement(target.getDeltaMovement());
                    }
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create((float)0.0f, (entitypatch, self, params) -> {
            if (!entitypatch.isLogicalClient() && entitypatch instanceof PlayerPatch) {
                LivingEntity entity = (LivingEntity)entitypatch.getOriginal();
                ((ServerLevel)entity.level()).sendParticles((ParticleOptions)ParticleTypes.REVERSE_PORTAL, entity.getX(), entity.getY() + 1.0, entity.getZ(), 60, 0.05, 0.05, 0.05, 0.5);
                entity.level().playSound(null, entity.xo, entity.yo + 1.0, entity.zo, SoundEvents.ENDERMAN_TELEPORT, entity.getSoundSource(), 2.0f, 1.0f - (new Random().nextFloat() - 0.5f) * 0.2f);
            } else {
                LivingEntity entity = (LivingEntity)entitypatch.getOriginal();
                ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)LegacyParticles.WHITE_AFTER_IMAGE.get(), entity.getX(), entity.getY(), entity.getZ(), Double.longBitsToDouble(entity.getId()), 0.0, 0.0);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.BOTH), AnimationEvent.InTimeEvent.create((float)0.75f, (entitypatch, self, params) -> {
            Vec3 bodyFloorPos = RebellionEvents.getfloor(entitypatch, self.get(), new Vec3f(0.0f, 0.0f, 0.0f), Armatures.BIPED.get().rootJoint);
            ((LivingEntity)entitypatch.getOriginal()).teleportTo(bodyFloorPos.x, (double)((int)bodyFloorPos.y + 1), bodyFloorPos.z);
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)}));
 }
}

package com.voidjam.wmc.port.epicfight.animation;

import org.joml.Quaternionf;
import yesman.epicfight.api.utils.math.QuaternionUtils;
import java.util.ArrayList;
import java.util.List;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.asset.AssetAccessor;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.entity.PartEntity;
import com.voidjam.wmc.port.epicfight.LegacyColliders;
import com.voidjam.wmc.port.epicfight.projectile.LegacyEnderBullet;
import com.voidjam.wmc.port.epicfight.LegacyEntities;
import yesman.epicfight.api.animation.AnimationPlayer;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.animation.JointTransform;
import yesman.epicfight.api.animation.Keyframe;
import yesman.epicfight.api.animation.Pose;
import yesman.epicfight.api.animation.TransformSheet;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.property.MoveCoordFunctions;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.animation.types.EntityState;
import yesman.epicfight.api.animation.types.LinkAnimation;
import yesman.epicfight.api.collider.Collider;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.api.utils.AttackResult;
import yesman.epicfight.api.utils.HitEntityList;
import yesman.epicfight.api.utils.math.MathUtils;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.HurtableEntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.MobPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.world.damagesource.StunType;
import yesman.epicfight.world.effect.EpicFightMobEffects;



public class EnderblasterShootAttackAnimation
extends LegacyAttackAnimation {
    public EnderblasterShootAttackAnimation(float convertTime, float antic, float contact, float recovery, @Nullable Collider collider, Joint colliderJoint, AnimationAccessor<? extends EnderblasterShootAttackAnimation> accessor, AssetAccessor<? extends Armature> armature) {
        this(convertTime, antic, antic, contact, recovery, collider, colliderJoint, accessor, armature);
    }

    public EnderblasterShootAttackAnimation(float convertTime, float antic, float preDelay, float contact, float recovery, @Nullable Collider collider, Joint colliderJoint, AnimationAccessor<? extends EnderblasterShootAttackAnimation> accessor, AssetAccessor<? extends Armature> armature) {
        this(convertTime, accessor, armature, new AttackAnimation.Phase(0.0f, antic, preDelay, contact, recovery, Float.MAX_VALUE, colliderJoint, collider));
    }

    public EnderblasterShootAttackAnimation(float convertTime, float antic, float contact, float recovery, InteractionHand hand, @Nullable Collider collider, Joint colliderJoint, AnimationAccessor<? extends EnderblasterShootAttackAnimation> accessor, AssetAccessor<? extends Armature> armature) {
        this(convertTime, accessor, armature, new AttackAnimation.Phase(0.0f, antic, antic, contact, recovery, Float.MAX_VALUE, hand, colliderJoint, collider));
    }

    public EnderblasterShootAttackAnimation(float convertTime, AnimationAccessor<? extends EnderblasterShootAttackAnimation> accessor, AssetAccessor<? extends Armature> armature, boolean Coordsetter, AttackAnimation.Phase ... phases) {
        super(convertTime, accessor, armature, phases);
    }

    public EnderblasterShootAttackAnimation(float convertTime, AnimationAccessor<? extends EnderblasterShootAttackAnimation> accessor, AssetAccessor<? extends Armature> armature, AttackAnimation.Phase ... phases) {
        super(convertTime, accessor, armature, phases);
        this.newTimePair(0.0f, Float.MAX_VALUE);
        this.addStateRemoveOld(EntityState.TURNING_LOCKED, false);
        this.addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, LegacyAttackSupport.TRACE_LOC_TARGET);
        this.addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (!self.getRealAnimation().get().getProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false) && attackTarget != null) {
                TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                Keyframe[] keyframes = transform.getKeyframes();
                int startFrame = 0;
                int endFrame = transform.getKeyframes().length - 1;
                Vec3f keyLast = keyframes[endFrame].transform().translation();
                Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).getEyePosition();
                Vec3 targetpos = attackTarget.position();
                float horizontalDistance = Math.max((float)targetpos.subtract(pos).horizontalDistance() * 1.75f - (attackTarget.getBbWidth() + ((LivingEntity)entitypatch.getOriginal()).getBbWidth()) * 0.75f, 0.0f);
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
        });
        this.addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, (self, pose, entitypatch, time, partialticks) -> {
            if (self instanceof AttackAnimation) {
                float pitch = (float)Math.toDegrees(((LivingEntity)entitypatch.getOriginal()).getViewVector((float)1.0f).y);
                JointTransform armR = pose.orElseEmpty("Arm_R");
                armR.frontResult(JointTransform.rotation((Quaternionf)QuaternionUtils.XP.rotationDegrees(-pitch)), OpenMatrix4f::mulAsOriginInverse);
                if (((AttackAnimation)self).getPhaseByTime(1.0f).colliders[0].getFirst() != Armatures.BIPED.get().armR) {
                    JointTransform armL = pose.orElseEmpty("Arm_L");
                    armL.frontResult(JointTransform.rotation((Quaternionf)QuaternionUtils.XP.rotationDegrees(-pitch)), OpenMatrix4f::mulAsOriginInverse);
                }
                JointTransform chest = pose.orElseEmpty("Chest");
                chest.frontResult(JointTransform.rotation((Quaternionf)QuaternionUtils.XP.rotationDegrees(pitch > 35.0f ? -pitch + 35.0f : 0.0f)), OpenMatrix4f::mulAsOriginInverse);
            }
        });
    }

    public void setLinkAnimation(AssetAccessor<? extends DynamicAnimation> fromAnimation, Pose pose1, boolean sameLayer, float timeModifier, LivingEntityPatch<?> entitypatch, LinkAnimation dest) {
        float extTime = Math.max(this.transitionTime + timeModifier, 0.0f);
        if (entitypatch instanceof PlayerPatch) {
            PlayerPatch playerpatch = (PlayerPatch)entitypatch;
            AttackAnimation.Phase phase = this.getPhaseByTime(playerpatch.getAnimator().getPlayerFor(this.getAccessor()).getElapsedTime());
            extTime *= this.getTotalTime() * playerpatch.getAttackSpeed(phase.getHand());
        }
        extTime = Math.max(extTime - this.transitionTime, 0.0f);
        super.setLinkAnimation(fromAnimation, pose1, sameLayer, extTime, entitypatch, dest);
    }

    protected Vec3 getCoordVector(LivingEntityPatch<?> entitypatch, AssetAccessor<? extends DynamicAnimation> dynamicAnimation) {
        Vec3 vec3 = super.getCoordVector(entitypatch, dynamicAnimation);
        if (entitypatch.shouldBlockMoving() && this.getProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE).orElse(true)) {
            vec3.scale(0.0);
        }
        return vec3;
    }

    protected void hurtCollidingEntities(LivingEntityPatch<?> entitypatch, float prevElapsedTime, float elapsedTime, EntityState prevState, EntityState state, AttackAnimation.Phase phase) {
        LivingEntity entity = (LivingEntity)entitypatch.getOriginal();
        // Bound transforms are evaluated from the animator pose in EF 20.
        float prevPoseTime = prevState.attacking() ? prevElapsedTime : phase.preDelay;
        float poseTime = state.attacking() ? elapsedTime : phase.contact;
        List<Entity> list = this.getPhaseByTime(elapsedTime).getCollidingEntities(entitypatch, (AttackAnimation)this, prevPoseTime, poseTime, this.getPlaySpeed(entitypatch, this));
        if (list.size() > 0) {
            HitEntityList hitEntities = new HitEntityList(entitypatch, list, phase.getProperty(AnimationProperty.AttackPhaseProperty.HIT_PRIORITY).orElse(HitEntityList.Priority.DISTANCE));
            int maxStrikes = this.getMaxStrikes(entitypatch, phase);
            while (entitypatch.getCurrentlyActuallyHitEntities().size() < maxStrikes && hitEntities.next()) {
                Entity hitten = hitEntities.getEntity();
                LivingEntity trueEntity = this.getTrueEntity(hitten);
                if (trueEntity == null || !trueEntity.isAlive() || entitypatch.getCurrentlyAttackTriedEntities().contains(trueEntity) || LegacyAttackSupport.isTeammate(entitypatch, hitten) || !(hitten instanceof LivingEntity) && !(hitten instanceof PartEntity) || !entity.hasLineOfSight(hitten)) continue;
                HurtableEntityPatch hitHurtableEntityPatch = (HurtableEntityPatch)EpicFightCapabilities.getEntityPatch((Entity)hitten, HurtableEntityPatch.class);
                LegacyDamageSource source = this.getEpicFightDamageSource(entitypatch, hitten, phase);
                float anti_stunlock = 1.0f;
                if (hitHurtableEntityPatch != null) {
                    if (phase.getProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE).isPresent()) {
                        if (phase.getProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE).get() == StunType.NONE) {
                            if (trueEntity instanceof Player) {
                                source.setStunType(StunType.LONG);
                                source.setImpact(source.getImpact() * 5.0f);
                            } else {
                                source.setStunType(StunType.NONE);
                            }
                        } else if (phase.getProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE).get() == StunType.HOLD && ((LivingEntity)hitHurtableEntityPatch.getOriginal()).hasEffect((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get())) {
                            source.setStunType(StunType.NONE);
                        } else if (phase.getProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE).get() == StunType.FALL && ((LivingEntity)hitHurtableEntityPatch.getOriginal()).hasEffect((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get())) {
                            source.setStunType(StunType.NONE);
                        } else {
                            source = this.getEpicFightDamageSource(entitypatch, hitten, phase);
                        }
                    } else {
                        source = this.getEpicFightDamageSource(entitypatch, hitten, phase);
                    }
                    String replaceTag = "anti_stunlock:" + anti_stunlock + ":" + hitten.tickCount + ":" + this.getAccessor().id() + "-" + phase.contact;
                    if (hitHurtableEntityPatch.isStunned()) {
                        for (String tag : hitten.getTags()) {
                            if (!tag.contains("anti_stunlock:")) continue;
                            anti_stunlock = this.applyAntiStunLock(hitten, anti_stunlock, source, phase, tag, replaceTag);
                            break;
                        }
                    } else {
                        boolean firstAttack = true;
                        for (String tag : hitten.getTags()) {
                            if (!tag.contains("anti_stunlock:")) continue;
                            if ((float)hitten.tickCount - Float.valueOf(tag.split(":")[2]).floatValue() > 20.0f) {
                                anti_stunlock = 1.0f;
                                break;
                            }
                            anti_stunlock = this.applyAntiStunLock(hitten, anti_stunlock, source, phase, tag, replaceTag);
                            firstAttack = false;
                            break;
                        }
                        if (firstAttack) {
                            int i = 0;
                            while (i < hitten.getTags().size()) {
                                if (((String)hitten.getTags().toArray()[i]).contains("anti_stunlock:")) {
                                    hitten.getTags().remove(hitten.getTags().toArray()[i]);
                                    continue;
                                }
                                ++i;
                            }
                            hitten.addTag(replaceTag);
                        }
                    }
                    float f = hitten instanceof Player ? 0.3f : 0.2f;
                    if (anti_stunlock < f) {
                        for (String tag : hitten.getTags()) {
                            if (!tag.contains("anti_stunlock:")) continue;
                            hitten.removeTag(tag);
                            break;
                        }
                        source.setStunType(StunType.KNOCKDOWN);
                    }
                    source.setImpact(source.getImpact() * anti_stunlock);
                }
                int prevInvulTime = hitten.invulnerableTime;
                hitten.invulnerableTime = 0;
                AttackResult attackResult = entitypatch.attack(source, hitten, phase.hand);
                hitten.invulnerableTime = prevInvulTime;
                if (attackResult.resultType.dealtDamage()) {
                    if (entitypatch instanceof ServerPlayerPatch) {
                        ServerPlayerPatch playerpatch = (ServerPlayerPatch)entitypatch;
                        playerpatch.getEventListener().triggerEvents(LegacyPostDamageEvent.TYPE, new LegacyPostDamageEvent(playerpatch, trueEntity, source, attackResult.damage));
                    }
                    if (source.getStunType() == StunType.KNOCKDOWN) {
                        ((LivingEntity)hitHurtableEntityPatch.getOriginal()).addEffect(new MobEffectInstance((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get(), 60, 0, true, false, false));
                    }
                    hitten.level().playSound(null, hitten.getX(), hitten.getY(), hitten.getZ(), this.getHitSound(entitypatch, phase), hitten.getSoundSource(), 1.0f, 1.0f);
                    this.spawnHitParticle((ServerLevel)hitten.level(), entitypatch, hitten, phase);
                    if (hitHurtableEntityPatch != null && phase.getProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE).isPresent()) {
                        if (phase.getProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE).get() == StunType.NONE && !(trueEntity instanceof Player)) {
                            float stunTime = (float)((double)(source.getImpact() / anti_stunlock * 0.2f) * (1.0 - trueEntity.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE)));
                            if (((LivingEntity)hitHurtableEntityPatch.getOriginal()).isAlive()) {
                                hitHurtableEntityPatch.applyStun(anti_stunlock > 0.3f ? StunType.LONG : StunType.KNOCKDOWN, stunTime);
                                float power = source.getImpact() / anti_stunlock * 0.25f;
                                double d1 = entity.getX() - hitten.getX();
                                double d0 = entity.getZ() - hitten.getZ();
                                while (d1 * d1 + d0 * d0 < 1.0E-4) {
                                    d1 = (Math.random() - Math.random()) * 0.01;
                                    d0 = (Math.random() - Math.random()) * 0.01;
                                }
                                if (!(trueEntity instanceof Player)) {
                                    power = (float)((double)power * (1.0 - trueEntity.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE)));
                                }
                                if ((double)power > 0.0) {
                                    hitten.hasImpulse = true;
                                    Vec3 vec3 = hitten.getDeltaMovement();
                                    Vec3 vec31 = new Vec3(d1, 0.0, d0).normalize().scale((double)power);
                                    hitten.setDeltaMovement(vec3.x / 2.0 - vec31.x, hitten.onGround() ? Math.min(0.4, vec3.y / 2.0) : vec3.y, vec3.z / 2.0 - vec31.z);
                                }
                            }
                        }
                        if (phase.getProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE).get() == StunType.FALL) {
                            float stunTime = (float)((double)(source.getImpact() / anti_stunlock * 0.5f) * (1.0 - trueEntity.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE)));
                            if (((LivingEntity)hitHurtableEntityPatch.getOriginal()).isAlive()) {
                                hitHurtableEntityPatch.applyStun(anti_stunlock > 0.3f ? StunType.SHORT : StunType.KNOCKDOWN, stunTime);
                                double power = source.getImpact() / anti_stunlock * 0.25f;
                                double d1 = entity.getX() - hitten.getX();
                                double d2 = entity.getY() - 8.0 - hitten.getY();
                                double d0 = entity.getZ() - hitten.getZ();
                                while (d1 * d1 + d0 * d0 < 1.0E-4) {
                                    d1 = (Math.random() - Math.random()) * 0.01;
                                    d0 = (Math.random() - Math.random()) * 0.01;
                                }
                                if (!(trueEntity instanceof Player)) {
                                    power *= 1.0 - trueEntity.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE);
                                }
                                if (power > 0.0) {
                                    hitten.hasImpulse = true;
                                    Vec3 vec3 = entity.getDeltaMovement();
                                    Vec3 vec31 = new Vec3(d1, d2, d0).normalize().scale(power);
                                    hitten.setDeltaMovement(vec3.x / 2.0 - vec31.x, vec3.y / 2.0 - vec31.y, vec3.z / 2.0 - vec31.z);
                                }
                                if (trueEntity instanceof Player) {
                                    trueEntity.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 5, (int)(power * 4.0 * 5.0), true, false, false));
                                }
                            }
                        }
                    }
                }
                entitypatch.getCurrentlyAttackTriedEntities().add(trueEntity);
                if (!attackResult.resultType.shouldCount()) continue;
                entitypatch.getCurrentlyActuallyHitEntities().add(trueEntity);
            }
        }
    }

    public void tick(LivingEntityPatch<?> entitypatch) {
        super.tick(entitypatch);
        if (!entitypatch.isLogicalClient()) {
            AnimationPlayer player = entitypatch.getAnimator().getPlayerFor(this.getAccessor());
            float elapsedTime = player.getElapsedTime();
            float prevElapsedTime = player.getPrevElapsedTime();
            EntityState state = this.getState(entitypatch, elapsedTime);
            EntityState prevState = this.getState(entitypatch, prevElapsedTime);
            AttackAnimation.Phase phase = this.getPhaseByTime(elapsedTime);
            if (state.getLevel() == 1 && !state.turningLocked() && entitypatch instanceof MobPatch) {
                ((Mob)entitypatch.getOriginal()).getNavigation().stop();
                ((LivingEntity)entitypatch.getOriginal()).attackAnim = 2.0f;
                LivingEntity target = entitypatch.getTarget();
                if (target != null) {
                    entitypatch.rotateTo((Entity)target, entitypatch.getYRotLimit(), false);
                }
            }
            if ((prevState.attacking() || state.attacking() || prevState.getLevel() < 2 && state.getLevel() > 2) && (!prevState.attacking() || phase != this.getPhaseByTime(prevElapsedTime) && (state.attacking() || prevState.getLevel() < 2 && state.getLevel() > 2))) {
                Level worldIn = entitypatch.getOriginal().level();
                // Bound transforms are evaluated from the animator pose in EF 20.
                float prevPoseTime = prevElapsedTime;
                float poseTime = elapsedTime;
                List<Entity> list = this.getPhaseByTime(elapsedTime).getCollidingEntities(entitypatch, (AttackAnimation)this, prevPoseTime, poseTime, this.getPlaySpeed(entitypatch, this));
                ArrayList<Entity> list2 = new ArrayList<>(list);
                for (Entity entity : list) {
                    if (entity instanceof Projectile) {
                        list2.remove(entity);
                        continue;
                    }
                    if (entity instanceof LivingEntity) continue;
                    list2.remove(entity);
                }
                if (list2.size() == 0) {
                    Joint joint = phase.colliders[0].getFirst();
                    Collider collider = phase.colliders[0].getSecond();
                    if (joint != Armatures.BIPED.get().head && joint != Armatures.BIPED.get().rootJoint && collider != LegacyColliders.ENDER_LASER && collider != LegacyColliders.ENDER_PISTOLERO && collider != LegacyColliders.ENDER_DASH && collider != LegacyColliders.ENDER_BULLET_WIDE) {
                        OpenMatrix4f transformMatrix = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(0.0f), joint);
                        transformMatrix.translate(new Vec3f(0.0f, -0.6f, -0.3f));
                        OpenMatrix4f.mul((OpenMatrix4f)new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yRotO + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f)), (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
                        Vec3 direction = ((LivingEntity)entitypatch.getOriginal()).getViewVector(1.0f);
                        LegacyEnderBullet projectile = new LegacyEnderBullet((EntityType<? extends LegacyEnderBullet>)((EntityType)LegacyEntities.LEGACY_ENDERBLAST.get()), worldIn);
                        projectile.setOwner(entitypatch.getOriginal());
                        projectile.setPosRaw((double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).getX(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).getY(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).getZ());
                        projectile.shoot(direction.x, direction.y, direction.z, 4.0f, 0.0f);
                        worldIn.addFreshEntity((Entity)projectile);
                    }
                }
            }
        }
    }

    public Pose getPoseByTime(LivingEntityPatch<?> entitypatch, float time, float partialTicks) {
        Pose pose = super.getPoseByTime(entitypatch, time, partialTicks);
        float pitch = (float)Math.toDegrees(((LivingEntity)entitypatch.getOriginal()).getViewVector((float)1.0f).y);
        JointTransform armR = pose.orElseEmpty("Arm_R");
        armR.frontResult(JointTransform.rotation((Quaternionf)QuaternionUtils.XP.rotationDegrees(-pitch)), OpenMatrix4f::mulAsOriginInverse);
        if (this.getPhaseByTime(partialTicks).colliders[0].getFirst() != Armatures.BIPED.get().armR) {
            JointTransform armL = pose.orElseEmpty("Arm_L");
            armL.frontResult(JointTransform.rotation((Quaternionf)QuaternionUtils.XP.rotationDegrees(-pitch)), OpenMatrix4f::mulAsOriginInverse);
        }
        JointTransform chest = pose.orElseEmpty("Chest");
        chest.frontResult(JointTransform.rotation((Quaternionf)QuaternionUtils.XP.rotationDegrees(pitch > 35.0f ? -pitch + 35.0f : 0.0f)), OpenMatrix4f::mulAsOriginInverse);
        if (entitypatch instanceof PlayerPatch) {
            JointTransform head = pose.orElseEmpty("Head");
            MathUtils.mulQuaternion((Quaternionf)QuaternionUtils.XP.rotationDegrees(-entitypatch.getAttackDirectionPitch()), (Quaternionf)head.rotation(), (Quaternionf)head.rotation());
        }
        return pose;
    }

    public boolean isBasicAttackAnimation() {
        return false;
    }

    public float applyAntiStunLock(Entity hitten, float anti_stunlock, EpicFightDamageSource source, AttackAnimation.Phase phase, String tag, String replaceTag) {
        int i;
        String phaseID;
        boolean isPhaseFromSameAnimnation = false;
        if (hitten.level().getBlockState(BlockPos.containing(new Vec3(hitten.getX(), hitten.getY() - 1.0, hitten.getZ()))).isAir() && source.getStunType() != StunType.FALL) {
            phaseID = String.valueOf(this.getAccessor().id()) + "-" + String.valueOf(phase.contact);
            if (tag.split(":").length > 3) {
                if (String.valueOf(this.getAccessor().id()).equals(tag.split(":")[3].split("-")[0]) && !String.valueOf(phase.contact).equals(tag.split(":")[3].split("-")[1])) {
                    anti_stunlock = Float.valueOf(tag.split(":")[1]).floatValue() * 0.98f;
                    isPhaseFromSameAnimnation = true;
                } else {
                    anti_stunlock = Float.valueOf(tag.split(":")[1]).floatValue() * 0.95f;
                    isPhaseFromSameAnimnation = false;
                }
            }
            for (i = 3; i < tag.split(":").length && i < 5; ++i) {
                if (!tag.split(":")[i].equals(phaseID)) continue;
                anti_stunlock *= 0.6f;
            }
        } else {
            phaseID = String.valueOf(this.getAccessor().id()) + "-" + String.valueOf(phase.contact);
            if (tag.split(":").length > 3) {
                if (String.valueOf(this.getAccessor().id()).equals(tag.split(":")[3].split("-")[0]) && !String.valueOf(phase.contact).equals(tag.split(":")[3].split("-")[1])) {
                    anti_stunlock = Float.valueOf(tag.split(":")[1]).floatValue() * 0.98f;
                    isPhaseFromSameAnimnation = true;
                } else {
                    anti_stunlock = Float.valueOf(tag.split(":")[1]).floatValue() * 0.8f;
                    isPhaseFromSameAnimnation = false;
                }
            }
            for (i = 3; i < tag.split(":").length && i < 7; ++i) {
                if (!tag.split(":")[i].equals(phaseID)) continue;
                anti_stunlock *= 0.6f;
            }
        }
        hitten.removeTag(tag);
        int maxSavedAttack = 5;
        if (isPhaseFromSameAnimnation) {
            replaceTag = "anti_stunlock:" + anti_stunlock + ":" + hitten.tickCount;
            maxSavedAttack = 6;
        } else {
            replaceTag = "anti_stunlock:" + anti_stunlock + ":" + hitten.tickCount + ":" + this.getAccessor().id() + "-" + phase.contact;
            maxSavedAttack = 5;
        }
        for (i = 3; i < tag.split(":").length && i < maxSavedAttack; ++i) {
            replaceTag = ((String)replaceTag).concat(":" + tag.split(":")[i]);
        }
        hitten.addTag((String)replaceTag);
        return anti_stunlock;
    }
}


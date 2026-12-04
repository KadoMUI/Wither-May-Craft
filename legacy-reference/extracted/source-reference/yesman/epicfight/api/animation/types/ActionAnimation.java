/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.MoverType
 *  net.minecraft.world.entity.ai.attributes.Attribute
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.common.ForgeMod
 *  yesman.epicfight.api.animation.AnimationPlayer
 *  yesman.epicfight.api.animation.JointTransform
 *  yesman.epicfight.api.animation.Keyframe
 *  yesman.epicfight.api.animation.Pose
 *  yesman.epicfight.api.animation.TransformSheet
 *  yesman.epicfight.api.animation.property.AnimationProperty
 *  yesman.epicfight.api.animation.property.AnimationProperty$ActionAnimationProperty
 *  yesman.epicfight.api.animation.property.MoveCoordFunctions
 *  yesman.epicfight.api.animation.property.MoveCoordFunctions$MoveCoordGetter
 *  yesman.epicfight.api.animation.property.MoveCoordFunctions$MoveCoordSetter
 *  yesman.epicfight.api.animation.types.DynamicAnimation
 *  yesman.epicfight.api.animation.types.EntityState
 *  yesman.epicfight.api.animation.types.LinkAnimation
 *  yesman.epicfight.api.animation.types.MainFrameAnimation
 *  yesman.epicfight.api.model.Armature
 *  yesman.epicfight.api.utils.TimePairList
 *  yesman.epicfight.api.utils.math.OpenMatrix4f
 *  yesman.epicfight.api.utils.math.Vec3f
 *  yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch
 *  yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch
 */
package yesman.epicfight.api.animation.types;

import java.util.Map;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.ForgeMod;
import yesman.epicfight.api.animation.AnimationPlayer;
import yesman.epicfight.api.animation.JointTransform;
import yesman.epicfight.api.animation.Keyframe;
import yesman.epicfight.api.animation.Pose;
import yesman.epicfight.api.animation.TransformSheet;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.property.MoveCoordFunctions;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.animation.types.EntityState;
import yesman.epicfight.api.animation.types.LinkAnimation;
import yesman.epicfight.api.animation.types.MainFrameAnimation;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.api.utils.TimePairList;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

public class ActionAnimation
extends MainFrameAnimation {
    public ActionAnimation(float convertTime, String path, Armature armature) {
        this(convertTime, Float.MAX_VALUE, path, armature);
    }

    public ActionAnimation(float convertTime, float postDelay, String path, Armature armature) {
        super(convertTime, path, armature);
        this.stateSpectrumBlueprint.clear().newTimePair(0.0f, postDelay).addState(EntityState.MOVEMENT_LOCKED, (Object)true).addState(EntityState.UPDATE_LIVING_MOTION, (Object)false).addState(EntityState.CAN_BASIC_ATTACK, (Object)false).addState(EntityState.CAN_SKILL_EXECUTION, (Object)false).newTimePair(0.01f, postDelay).addState(EntityState.TURNING_LOCKED, (Object)true).newTimePair(0.0f, Float.MAX_VALUE).addState(EntityState.INACTION, (Object)true);
    }

    public <V> ActionAnimation addProperty(AnimationProperty.ActionAnimationProperty<V> propertyType, V value) {
        this.properties.put(propertyType, value);
        return this;
    }

    public void begin(LivingEntityPatch<?> entitypatch) {
        super.begin(entitypatch);
        entitypatch.cancelAnyAction();
        if (entitypatch.shouldMoveOnCurrentSide(this)) {
            if (this.getProperty((AnimationProperty)AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT).orElse(false).booleanValue() && entitypatch.shouldMoveOnCurrentSide(this)) {
                ((LivingEntity)entitypatch.getOriginal()).m_20334_(0.0, ((LivingEntity)entitypatch.getOriginal()).m_20184_().f_82480_, 0.0);
            }
            entitypatch.correctRotation();
            MoveCoordFunctions.MoveCoordSetter moveCoordSetter = this.getProperty((AnimationProperty)AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN).orElse(MoveCoordFunctions.RAW_COORD);
            moveCoordSetter.set((DynamicAnimation)this, entitypatch, entitypatch.getArmature().getActionAnimationCoord());
        }
    }

    public void tick(LivingEntityPatch<?> entitypatch) {
        super.tick(entitypatch);
        this.move(entitypatch, (DynamicAnimation)this);
    }

    public void linkTick(LivingEntityPatch<?> entitypatch, DynamicAnimation linkAnimation) {
        this.move(entitypatch, linkAnimation);
    }

    protected void move(LivingEntityPatch<?> entitypatch, DynamicAnimation animation) {
        if (!this.validateMovement(entitypatch, animation)) {
            return;
        }
        EntityState state = this.getState(entitypatch, entitypatch.getAnimator().getPlayerFor((DynamicAnimation)this).getElapsedTime());
        if (state.inaction()) {
            LivingEntity livingentity = (LivingEntity)entitypatch.getOriginal();
            Vec3 vec3 = this.getCoordVector(entitypatch, animation);
            livingentity.m_6478_(MoverType.SELF, vec3);
        }
    }

    protected boolean validateMovement(LivingEntityPatch<?> entitypatch, DynamicAnimation animation) {
        if (!entitypatch.shouldMoveOnCurrentSide(this)) {
            return false;
        }
        if (animation instanceof LinkAnimation) {
            if (!this.getProperty((AnimationProperty)AnimationProperty.ActionAnimationProperty.MOVE_ON_LINK).orElse(true).booleanValue()) {
                return false;
            }
            return this.shouldMove(0.0f);
        }
        return this.shouldMove(entitypatch.getAnimator().getPlayerFor(animation).getElapsedTime());
    }

    protected boolean shouldMove(float currentTime) {
        if (this.properties.containsKey(AnimationProperty.ActionAnimationProperty.MOVE_TIME)) {
            TimePairList moveTimes = (TimePairList)this.getProperty((AnimationProperty)AnimationProperty.ActionAnimationProperty.MOVE_TIME).get();
            return moveTimes.isTimeInPairs(currentTime);
        }
        return true;
    }

    public void modifyPose(DynamicAnimation animation, Pose pose, LivingEntityPatch<?> entitypatch, float time, float partialTicks) {
        if (this.getProperty((AnimationProperty)AnimationProperty.ActionAnimationProperty.COORD).isEmpty()) {
            JointTransform jt = pose.getOrDefaultTransform("Root");
            Vec3f jointPosition = jt.translation();
            OpenMatrix4f toRootTransformApplied = entitypatch.getArmature().searchJointByName("Root").getLocalTrasnform().removeTranslation();
            OpenMatrix4f toOrigin = OpenMatrix4f.invert((OpenMatrix4f)toRootTransformApplied, null);
            Vec3f worldPosition = OpenMatrix4f.transform3v((OpenMatrix4f)toRootTransformApplied, (Vec3f)jointPosition, null);
            worldPosition.x = 0.0f;
            worldPosition.y = this.getProperty((AnimationProperty)AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL).orElse(false) != false && worldPosition.y > 0.0f ? 0.0f : worldPosition.y;
            worldPosition.z = 0.0f;
            OpenMatrix4f.transform3v((OpenMatrix4f)toOrigin, (Vec3f)worldPosition, (Vec3f)worldPosition);
            jointPosition.x = worldPosition.x;
            jointPosition.y = worldPosition.y;
            jointPosition.z = worldPosition.z;
        }
        super.modifyPose(animation, pose, entitypatch, time, partialTicks);
    }

    public void setLinkAnimation(Pose pose1, float convertTimeModifier, LivingEntityPatch<?> entitypatch, LinkAnimation dest) {
        float totalTime = convertTimeModifier > 0.0f ? convertTimeModifier : 0.0f + this.convertTime;
        float nextStart = 0.0f;
        if (convertTimeModifier < 0.0f) {
            dest.startsAt = nextStart -= convertTimeModifier;
        }
        dest.getTransfroms().clear();
        dest.setTotalTime(totalTime);
        dest.setNextAnimation((DynamicAnimation)this);
        Map data1 = pose1.getJointTransformData();
        Pose pose = this.getPoseByTime(entitypatch, nextStart, 1.0f);
        if (entitypatch.shouldMoveOnCurrentSide(this) && this.getProperty((AnimationProperty)AnimationProperty.ActionAnimationProperty.MOVE_ON_LINK).orElse(true).booleanValue()) {
            JointTransform jt = pose.getOrDefaultTransform("Root");
            if (this.getProperty((AnimationProperty)AnimationProperty.ActionAnimationProperty.COORD).isEmpty()) {
                Vec3f withPosition = entitypatch.getArmature().getActionAnimationCoord().getInterpolatedTranslation(nextStart);
                jt.translation().set(withPosition);
            } else {
                TransformSheet coordTransform = (TransformSheet)this.getProperty((AnimationProperty)AnimationProperty.ActionAnimationProperty.COORD).get();
                Vec3f nextCoord = coordTransform.getKeyframes()[0].transform().translation();
                jt.translation().add(0.0f, 0.0f, nextCoord.z);
            }
        }
        Map data2 = pose.getJointTransformData();
        for (String jointName : data2.keySet()) {
            Keyframe[] keyframes = new Keyframe[]{new Keyframe(0.0f, data1.getOrDefault(jointName, JointTransform.empty())), new Keyframe(totalTime, (JointTransform)data2.get(jointName))};
            TransformSheet sheet = new TransformSheet(keyframes);
            dest.addSheet(jointName, sheet);
        }
    }

    protected Vec3 getCoordVector(LivingEntityPatch<?> entitypatch, DynamicAnimation animation) {
        TransformSheet rootCoord;
        MoveCoordFunctions.MoveCoordSetter moveCoordsetter;
        AnimationPlayer player = entitypatch.getAnimator().getPlayerFor(animation);
        TimePairList coordUpdateTime = this.getProperty((AnimationProperty)AnimationProperty.ActionAnimationProperty.COORD_UPDATE_TIME).orElse(null);
        boolean isCoordUpdateTime = true;
        if (coordUpdateTime != null && !coordUpdateTime.isTimeInPairs(player.getElapsedTime())) {
            isCoordUpdateTime = false;
        }
        MoveCoordFunctions.MoveCoordSetter moveCoordSetter = moveCoordsetter = isCoordUpdateTime ? (MoveCoordFunctions.MoveCoordSetter)this.getProperty((AnimationProperty)AnimationProperty.ActionAnimationProperty.COORD_SET_TICK).orElse(null) : MoveCoordFunctions.RAW_COORD;
        if (moveCoordsetter != null) {
            TransformSheet transformSheet = animation instanceof LinkAnimation ? animation.getCoord() : entitypatch.getArmature().getActionAnimationCoord();
            moveCoordsetter.set(animation, entitypatch, transformSheet);
        }
        if (animation instanceof LinkAnimation) {
            rootCoord = animation.getCoord();
        } else {
            rootCoord = entitypatch.getArmature().getActionAnimationCoord();
            if (rootCoord == null) {
                rootCoord = animation.getCoord();
            }
        }
        boolean hasNoGravity = ((LivingEntity)entitypatch.getOriginal()).m_20068_();
        boolean moveVertical = this.getProperty((AnimationProperty)AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL).orElse(this.getProperty((AnimationProperty)AnimationProperty.ActionAnimationProperty.COORD).isPresent());
        MoveCoordFunctions.MoveCoordGetter moveGetter = isCoordUpdateTime ? this.getProperty((AnimationProperty)AnimationProperty.ActionAnimationProperty.COORD_GET).orElse(MoveCoordFunctions.DIFF_FROM_PREV_COORD) : MoveCoordFunctions.DIFF_FROM_PREV_COORD;
        Vec3f move = moveGetter.get(animation, entitypatch, rootCoord);
        LivingEntity livingentity = (LivingEntity)entitypatch.getOriginal();
        Vec3 motion = livingentity.m_20184_();
        this.getProperty((AnimationProperty)AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME).ifPresentOrElse(noGravityTime -> {
            if (noGravityTime.isTimeInPairs(animation instanceof LinkAnimation ? 0.0f : player.getElapsedTime())) {
                livingentity.m_20334_(motion.f_82479_, 0.0, motion.f_82481_);
            } else {
                move.y = 0.0f;
            }
        }, () -> {
            if (moveVertical && move.y > 0.0f && !hasNoGravity) {
                double gravity = livingentity.m_21051_((Attribute)ForgeMod.ENTITY_GRAVITY.get()).m_22135_();
                livingentity.m_20334_(motion.f_82479_, motion.f_82480_ <= 0.0 ? motion.f_82480_ + gravity : motion.f_82480_, motion.f_82481_);
            }
        });
        return move.toDoubleVector();
    }

    @OnlyIn(value=Dist.CLIENT)
    public boolean shouldPlayerMove(LocalPlayerPatch playerpatch) {
        return playerpatch.isLogicalClient();
    }
}

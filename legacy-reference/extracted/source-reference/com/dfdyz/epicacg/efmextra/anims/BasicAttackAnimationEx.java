/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.InteractionHand
 *  org.jetbrains.annotations.Nullable
 *  yesman.epicfight.api.animation.Joint
 *  yesman.epicfight.api.animation.Pose
 *  yesman.epicfight.api.animation.types.AttackAnimation$Phase
 *  yesman.epicfight.api.animation.types.BasicAttackAnimation
 *  yesman.epicfight.api.animation.types.DynamicAnimation
 *  yesman.epicfight.api.animation.types.EntityState
 *  yesman.epicfight.api.collider.Collider
 *  yesman.epicfight.api.model.Armature
 *  yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch
 */
package com.dfdyz.epicacg.efmextra.anims;

import net.minecraft.world.InteractionHand;
import org.jetbrains.annotations.Nullable;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.animation.Pose;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.animation.types.BasicAttackAnimation;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.animation.types.EntityState;
import yesman.epicfight.api.collider.Collider;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

public class BasicAttackAnimationEx
extends BasicAttackAnimation {
    public BasicAttackAnimationEx(float convertTime, float antic, float contact, float recovery, @Nullable Collider collider, Joint colliderJoint, String path, Armature armature) {
        super(convertTime, antic, contact, recovery, collider, colliderJoint, path, armature);
        this.reBindPhasesStates(false);
    }

    public BasicAttackAnimationEx(float convertTime, float antic, float preDelay, float contact, float recovery, @Nullable Collider collider, Joint colliderJoint, String path, Armature armature) {
        super(convertTime, antic, preDelay, contact, recovery, collider, colliderJoint, path, armature);
        this.reBindPhasesStates(false);
    }

    public BasicAttackAnimationEx(float convertTime, float antic, float contact, float recovery, InteractionHand hand, @Nullable Collider collider, Joint colliderJoint, String path, Armature armature) {
        super(convertTime, antic, contact, recovery, hand, collider, colliderJoint, path, armature);
        this.reBindPhasesStates(false);
    }

    public BasicAttackAnimationEx(float convertTime, String path, Armature armature, AttackAnimation.Phase ... phases) {
        super(convertTime, path, armature, phases);
        this.reBindPhasesStates(false);
    }

    public BasicAttackAnimationEx LockTurning() {
        this.reBindPhasesStates(true);
        return this;
    }

    private void reBindPhasesStates(boolean turningLockedAlways) {
        this.stateSpectrumBlueprint.clear();
        for (int i = 0; i < this.phases.length; ++i) {
            if (this.phases[i].noStateBind) continue;
            this.bindPhaseState(this.phases[i], turningLockedAlways ? true : i != 0);
        }
    }

    protected void bindPhaseState(AttackAnimation.Phase phase, boolean turningLockedAlways) {
        float preDelay = phase.preDelay;
        if (preDelay == 0.0f) {
            preDelay += 0.01f;
        }
        this.stateSpectrumBlueprint.newTimePair(phase.start, preDelay).addState(EntityState.PHASE_LEVEL, (Object)1).newTimePair(phase.start, phase.contact + 0.01f).addState(EntityState.CAN_SKILL_EXECUTION, (Object)false).newTimePair(phase.start, phase.recovery).addState(EntityState.MOVEMENT_LOCKED, (Object)true).addState(EntityState.UPDATE_LIVING_MOTION, (Object)false).addState(EntityState.CAN_BASIC_ATTACK, (Object)false).newTimePair(phase.start, phase.end).addState(EntityState.INACTION, (Object)true).newTimePair(preDelay, phase.contact + 0.01f).addState(EntityState.ATTACKING, (Object)true).addState(EntityState.PHASE_LEVEL, (Object)2).newTimePair(phase.contact + 0.01f, phase.end).addState(EntityState.PHASE_LEVEL, (Object)3);
        if (turningLockedAlways) {
            this.stateSpectrumBlueprint.newTimePair(phase.start, phase.end).addState(EntityState.TURNING_LOCKED, (Object)true);
        } else {
            this.stateSpectrumBlueprint.newTimePair(phase.antic, phase.end).addState(EntityState.TURNING_LOCKED, (Object)true);
        }
    }

    public void modifyPose(DynamicAnimation animation, Pose pose, LivingEntityPatch<?> entitypatch, float time, float partialTicks) {
        super.modifyPose(animation, pose, entitypatch, time, partialTicks);
    }
}


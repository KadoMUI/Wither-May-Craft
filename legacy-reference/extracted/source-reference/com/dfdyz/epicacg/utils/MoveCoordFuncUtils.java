/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.phys.Vec3
 *  yesman.epicfight.api.animation.Keyframe
 *  yesman.epicfight.api.animation.TransformSheet
 *  yesman.epicfight.api.animation.property.AnimationProperty
 *  yesman.epicfight.api.animation.property.AnimationProperty$AttackAnimationProperty
 *  yesman.epicfight.api.animation.property.MoveCoordFunctions$MoveCoordSetter
 *  yesman.epicfight.api.utils.math.Vec3f
 */
package com.dfdyz.epicacg.utils;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import yesman.epicfight.api.animation.Keyframe;
import yesman.epicfight.api.animation.TransformSheet;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.property.MoveCoordFunctions;
import yesman.epicfight.api.utils.math.Vec3f;

public class MoveCoordFuncUtils {
    public static MoveCoordFunctions.MoveCoordSetter TraceLockedTargetEx(float totalDistance) {
        return (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (attackTarget != null && !self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue()) {
                TransformSheet transform = self.getCoord().copyAll();
                Keyframe[] keyframes = transform.getKeyframes();
                int startFrame = 0;
                int endFrame = keyframes.length - 1;
                Vec3f keyLast = keyframes[endFrame].transform().translation();
                Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_20182_();
                Vec3 targetpos = attackTarget.m_20182_();
                Vec3 toTarget = targetpos.m_82546_(pos);
                Vec3 viewVec = ((LivingEntity)entitypatch.getOriginal()).m_20252_(1.0f);
                float horizontalDistance = Math.max((float)toTarget.m_165924_() - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                float scale = Math.min(worldPosition.length() / totalDistance, 2.0f);
                if (scale > 1.0f) {
                    float dot = (float)toTarget.m_82541_().m_82526_(viewVec.m_82541_());
                    scale = Math.max(scale * dot, 1.0f);
                }
                for (int i = startFrame; i <= endFrame; ++i) {
                    Vec3f translation = keyframes[i].transform().translation();
                    if (!(translation.z < 0.0f)) continue;
                    translation.z *= scale;
                }
                transformSheet.readFrom(transform);
            } else {
                transformSheet.readFrom(self.getCoord().copyAll());
            }
        };
    }
}


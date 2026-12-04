package com.voidjam.wmc.port.epicfight;

import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.animation.types.MovementAnimation;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

/** Epic Fight 18.5.26 movement-speed function, adapted to WalkAnimation. */
public final class LegacyMovementAnimation extends MovementAnimation {
    public LegacyMovementAnimation(float transitionTime, boolean repeat,
                                   AnimationAccessor<? extends LegacyMovementAnimation> accessor,
                                   AssetAccessor<? extends Armature> armature) {
        super(transitionTime, repeat, accessor, armature);
    }

    @Override
    public float getPlaySpeed(LivingEntityPatch<?> entitypatch, DynamicAnimation animation) {
        float current = entitypatch.getOriginal().walkAnimation.speed();
        float previous = entitypatch.getOriginal().walkAnimation.speed(0.0F);
        return Math.abs(current - previous) < 0.007F ? current * 1.16F : 1.0F;
    }
}

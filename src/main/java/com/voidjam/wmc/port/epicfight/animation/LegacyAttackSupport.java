package com.voidjam.wmc.port.epicfight.animation;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;
import yesman.epicfight.api.animation.JointTransform;
import yesman.epicfight.api.animation.property.MoveCoordFunctions.MoveCoordGetter;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec4f;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import yesman.epicfight.api.animation.Keyframe;
import yesman.epicfight.api.animation.TransformSheet;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.property.MoveCoordFunctions.MoveCoordSetter;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

/** EF 18.5.26 helpers whose current equivalents changed behavior. */
public final class LegacyAttackSupport {
    private LegacyAttackSupport() {}

    public static boolean isTeammate(LivingEntityPatch<?> patch, Entity target) {
        LivingEntity original = patch.getOriginal();
        if (original.getVehicle() != null && original.getVehicle().equals(target)) return true;
        for (Entity passenger : original.getPassengers()) if (passenger.equals(target)) return true;
        for (Entity passenger : target.getPassengers()) if (passenger.equals(original)) return true;
        return original.isAlliedTo(target) && original.getTeam() != null && !original.getTeam().isAllowFriendlyFire();
    }

    public static final MoveCoordGetter DIFF_FROM_PREV_COORD = (animation, entitypatch, coord, previousElapsedTime, elapsedTime) -> {
        LivingEntity livingentity = (LivingEntity)entitypatch.getOriginal();
        JointTransform jt = coord.getInterpolatedTransform(elapsedTime);
        JointTransform prevJt = coord.getInterpolatedTransform(previousElapsedTime);
        Vec4f currentpos = new Vec4f(jt.translation());
        Vec4f prevpos = new Vec4f(prevJt.translation());
        OpenMatrix4f rotationTransform = entitypatch.getModelMatrix(1.0f).removeTranslation();
        OpenMatrix4f localTransform = entitypatch.getArmature().searchJointByName("Root").getLocalTransform().removeTranslation();
        rotationTransform.mulBack(localTransform);
        currentpos.transform(rotationTransform);
        prevpos.transform(rotationTransform);
        boolean hasNoGravity = ((LivingEntity)entitypatch.getOriginal()).isNoGravity();
        boolean moveVertical = animation.getProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL).orElse(false) != false || animation.getProperty(AnimationProperty.ActionAnimationProperty.COORD).isPresent();
        float dx = prevpos.x - currentpos.x;
        float dy = moveVertical || hasNoGravity ? currentpos.y - prevpos.y : 0.0f;
        float dz = prevpos.z - currentpos.z;
        dx = Math.abs(dx) > 1.0E-4f ? dx : 0.0f;
        dz = Math.abs(dz) > 1.0E-4f ? dz : 0.0f;
        BlockPos blockpos = BlockPos.containing(livingentity.getX(), livingentity.getBoundingBox().minY - 1.0, livingentity.getZ());
        BlockState blockState = livingentity.level().getBlockState(blockpos);
        AttributeInstance movementSpeed = livingentity.getAttribute(Attributes.MOVEMENT_SPEED);
        boolean soulboost = blockState.is(BlockTags.SOUL_SPEED_BLOCKS) && EnchantmentHelper.getEnchantmentLevel(Enchantments.SOUL_SPEED, (LivingEntity)livingentity) > 0;
        float speedFactor = (float)(soulboost ? 1.0 : (double)livingentity.level().getBlockState(blockpos).getBlock().getSpeedFactor());
        float moveMultiplier = (float)(animation.getProperty(AnimationProperty.ActionAnimationProperty.AFFECT_SPEED).orElse(false) != false ? movementSpeed.getValue() / movementSpeed.getBaseValue() : 1.0);
        return new Vec3f(dx * moveMultiplier * speedFactor, dy, dz * moveMultiplier * speedFactor);
    };

    public static final MoveCoordSetter TRACE_LOC_TARGET = (self, entitypatch, transformSheet) -> {
        LivingEntity attackTarget = entitypatch.getTarget();
        if (attackTarget != null && !self.getRealAnimation().get().getProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false)) {
            TransformSheet transform = self.getCoord().copyAll();
            Keyframe[] keyframes = transform.getKeyframes();
            int startFrame = 0;
            int endFrame = keyframes.length - 1;
            Vec3f keyLast = keyframes[endFrame].transform().translation();
            Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).position();
            Vec3 targetpos = attackTarget.position();
            Vec3 toTarget = targetpos.subtract(pos);
            Vec3 viewVec = ((LivingEntity)entitypatch.getOriginal()).getViewVector(1.0f);
            float horizontalDistance = Math.max((float)toTarget.horizontalDistance() - (attackTarget.getBbWidth() + ((LivingEntity)entitypatch.getOriginal()).getBbWidth()) * 0.75f, 0.0f);
            Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
            float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
            if (scale > 1.0f) {
                float dot = (float)toTarget.normalize().dot(viewVec.normalize());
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

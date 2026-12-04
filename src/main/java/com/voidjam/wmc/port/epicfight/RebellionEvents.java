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
public final class RebellionEvents {
    public static Vec3 getfloor(LivingEntityPatch<?> entitypatch, StaticAnimation self, Vec3f WeaponOffset, Joint joint) {
        OpenMatrix4f transformMatrix = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(1.0f), joint);
        transformMatrix.translate(WeaponOffset);
        OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yRotO + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
        OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
        float dpx = transformMatrix.m30 + (float)((LivingEntity)entitypatch.getOriginal()).getX();
        float dpy = transformMatrix.m31 + (float)((LivingEntity)entitypatch.getOriginal()).getY();
        float dpz = transformMatrix.m32 + (float)((LivingEntity)entitypatch.getOriginal()).getZ();
        BlockState block = ((LivingEntity)entitypatch.getOriginal()).level().getBlockState(BlockPos.containing(new Vec3((double)dpx, (double)dpy, (double)dpz)));
        while ((block.getBlock() instanceof BushBlock || block.isAir()) && !block.is(Blocks.VOID_AIR)) {
            block = ((LivingEntity)entitypatch.getOriginal()).level().getBlockState(BlockPos.containing(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
        }
        return new Vec3((double)dpx, (double)dpy, (double)dpz);
    }

        public static final AnimationEvent.E0 FAST_SPINING = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.WHOOSH.get(), SoundSource.MASTER, 0.5f, 1.1f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
        };
        public static final AnimationEvent.E0 RUINE_COMET_AIRBURST = (entitypatch, self, params) -> {
            double z;
            double y;
            double x;
            double phi;
            double theta;
            int i;
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.ENDER_DRAGON_SHOOT, SoundSource.PLAYERS, 0.7f, 0.7f);
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.FIREWORK_ROCKET_BLAST, SoundSource.PLAYERS, 0.7f, 0.7f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(1.0f), Armatures.BIPED.get().rootJoint);
            transformMatrix.translate(new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yRotO + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 20;
            double r = 0.2;
            double t = 0.01;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                x = r * Math.cos(phi) * Math.cos(theta);
                y = r * Math.cos(phi) * Math.sin(theta);
                z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yBodyRotO)), new Vec3f(0.0f, 1.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)ParticleTypes.POOF, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).getX(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).getY(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).getZ(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
            n = 40;
            r = 0.5;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = Math.acos(new Random().nextDouble());
                x = r * Math.sin(phi) * Math.cos(theta);
                y = r * Math.sin(phi) * Math.sin(theta);
                z = r * Math.cos(phi);
                float randomVelocity = new Random().nextFloat();
                Vec3f direction = new Vec3f((float)x * randomVelocity, (float)y * randomVelocity, (float)z * randomVelocity * 1.5f);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yBodyRotO + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.translate(new Vec3f(0.0f, 0.0f, 0.2f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)ParticleTypes.POOF, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).getX(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).getY() - (double)0.8f, (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).getZ(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        };
}

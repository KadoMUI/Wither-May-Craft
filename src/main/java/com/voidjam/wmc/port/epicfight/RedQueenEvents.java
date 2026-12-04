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
import net.minecraft.world.level.Level;
import yesman.epicfight.api.utils.LevelUtil;
public final class RedQueenEvents {
        public static final AnimationEvent.E0 SOLAR_GROUNDSLAM_SMALL = (entitypatch, self, params) -> {
            Vec3 position = ((LivingEntity)entitypatch.getOriginal()).position();
            OpenMatrix4f modelTransform = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(1.0f), Armatures.BIPED.get().toolR).mulFront(OpenMatrix4f.createTranslation((float)((float)position.x), (float)((float)position.y), (float)((float)position.z)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(entitypatch.getModelMatrix(1.0f))));
            Vec3 weaponEdge = OpenMatrix4f.transform((OpenMatrix4f)modelTransform, (Vec3)new Vec3f(0.0f, 0.0f, -2.4f).toDoubleVector());
            Level level = ((LivingEntity)entitypatch.getOriginal()).level();
            Vec3 floorPos = RebellionEvents.getfloor(entitypatch, self.get(), new Vec3f(0.0f, 0.0f, -1.4f), Armatures.BIPED.get().toolR);
            BlockState blockState = ((LivingEntity)entitypatch.getOriginal()).level().getBlockState(BlockPos.containing(floorPos));
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), blockState.is(Blocks.WATER) ? SoundEvents.GENERIC_SPLASH : LegacySwordSounds.GROUND_SLAM.get(), SoundSource.PLAYERS, 1.5f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            weaponEdge = new Vec3(weaponEdge.x, floorPos.y, weaponEdge.z);
            ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)ParticleTypes.END_ROD, weaponEdge.x, (double)((int)weaponEdge.y), weaponEdge.z, 0.0, 0.0, 0.0);
            ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)LegacyParticles.WOM_GROUND_SLAM.get(), floorPos.x, (double)((int)floorPos.y + 1), floorPos.z, 0.7, 35.0, 0.7);
            LevelUtil.circleSlamFracture((LivingEntity)((LivingEntity)entitypatch.getOriginal()), (Level)level, (Vec3)weaponEdge, (double)2.0, (boolean)true, (boolean)false);
        };
        public static final AnimationEvent.E0 SOLAR_CHISPEAR = (entitypatch, self, params) -> {
            OpenMatrix4f rotation;
            Vec3f direction;
            double z;
            double y;
            double x;
            double phi;
            double theta;
            int i;
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.ENDER_DRAGON_SHOOT, SoundSource.PLAYERS, 0.5f, 0.7f);
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.FIRE_EXTINGUISH, SoundSource.PLAYERS, 0.5f, 0.7f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(1.0f), Armatures.BIPED.get().rootJoint);
            transformMatrix.translate(new Vec3f(-0.8f, 0.5f, -1.8f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yRotO - 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 40;
            double r = 0.3;
            double t = 0.01;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                x = r * Math.cos(phi) * Math.cos(theta);
                y = r * Math.cos(phi) * Math.sin(theta);
                z = r * Math.sin(phi);
                Vec3f direction2 = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation2 = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yBodyRotO)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation2 = new OpenMatrix4f().rotate(-((float)Math.toRadians(90.0)), new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation2, (Vec3f)direction2, (Vec3f)direction2);
                ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)ParticleTypes.FLAME, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).getX(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).getY(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).getZ(), (double)direction2.x, (double)direction2.y, (double)direction2.z);
            }
            n = 80;
            r = 0.2;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = Math.acos(new Random().nextDouble());
                x = r * Math.sin(phi) * Math.cos(theta);
                y = r * Math.sin(phi) * Math.sin(theta);
                z = r * Math.cos(phi);
                float randomVelocity = new Random().nextFloat();
                direction = new Vec3f((float)x * randomVelocity * 0.8f, (float)y * randomVelocity * 0.8f, (float)z * randomVelocity * 3.5f);
                rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yBodyRotO)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(90.0)), new Vec3f(1.0f, 0.0f, 0.0f));
                rotation.translate(new Vec3f(0.0f, 0.0f, 0.05f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)ParticleTypes.FLAME, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).getX(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).getY(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).getZ(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
            n = 40;
            r = 0.2;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = Math.acos(new Random().nextDouble());
                x = r * Math.sin(phi) * Math.cos(theta);
                y = r * Math.sin(phi) * Math.sin(theta);
                z = r * Math.cos(phi);
                float randomVelocity = new Random().nextFloat();
                direction = new Vec3f((float)x * randomVelocity * 0.8f, (float)y * randomVelocity * 0.8f, (float)z * randomVelocity * 3.5f);
                rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yBodyRotO)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(90.0)), new Vec3f(1.0f, 0.0f, 0.0f));
                rotation.translate(new Vec3f(0.0f, 0.0f, 0.05f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)ParticleTypes.LAVA, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).getX(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).getY(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).getZ(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
            Vec3 position = ((LivingEntity)entitypatch.getOriginal()).position();
            OpenMatrix4f modelTransform = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(0.0f), Armatures.BIPED.get().rootJoint).mulFront(OpenMatrix4f.createTranslation((float)((float)position.x), (float)((float)position.y), (float)((float)position.z)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(entitypatch.getModelMatrix(1.0f))));
            Vec3 weaponEdge = OpenMatrix4f.transform((OpenMatrix4f)modelTransform, (Vec3)new Vec3f(0.8f, 0.0f, -2.4f).toDoubleVector());
            Level level = ((LivingEntity)entitypatch.getOriginal()).level();
            Vec3 floorPos = RebellionEvents.getfloor(entitypatch, self.get(), new Vec3f(0.8f, 0.0f, -2.4f), Armatures.BIPED.get().rootJoint);
            BlockState blockState = ((LivingEntity)entitypatch.getOriginal()).level().getBlockState(BlockPos.containing(floorPos));
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), blockState.is(Blocks.WATER) ? SoundEvents.GENERIC_SPLASH : LegacySwordSounds.GROUND_SLAM.get(), SoundSource.PLAYERS, 1.5f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            weaponEdge = new Vec3(weaponEdge.x, floorPos.y, weaponEdge.z);
            ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)ParticleTypes.END_ROD, weaponEdge.x, (double)((int)weaponEdge.y), weaponEdge.z, 0.0, 0.0, 0.0);
            ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)LegacyParticles.WOM_GROUND_SLAM.get(), weaponEdge.x, (double)((int)floorPos.y + 1), weaponEdge.z, 0.7, 35.0, 0.7);
            LevelUtil.circleSlamFracture((LivingEntity)((LivingEntity)entitypatch.getOriginal()), (Level)level, (Vec3)weaponEdge, (double)1.2f, (boolean)true, (boolean)false);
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
        public static final AnimationEvent.E0 RUINE_COMET_GROUNDTHRUST = (entitypatch, self, params) -> {
            Vec3 floorPos = RebellionEvents.getfloor(entitypatch, self.get(), new Vec3f(0.0f, 0.0f, -1.4f), Armatures.BIPED.get().toolR);
            BlockState blockState = ((LivingEntity)entitypatch.getOriginal()).level().getBlockState(BlockPos.containing(floorPos));
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), blockState.is(Blocks.WATER) ? SoundEvents.GENERIC_SPLASH : LegacySwordSounds.GROUND_SLAM.get(), SoundSource.PLAYERS, 1.5f, 1.8f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)LegacyParticles.WOM_GROUND_SLAM.get(), floorPos.x, (double)((int)floorPos.y + 1), floorPos.z, 0.4, 25.0, 0.4);
        };
}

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
public final class SwordEvents {
        public static final AnimationEvent.E0 TORMENT_GROUNDSLAM = (entitypatch, self, params) -> {
            Vec3 position = ((LivingEntity)entitypatch.getOriginal()).position();
            OpenMatrix4f modelTransform = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(1.0f), Armatures.BIPED.get().toolR).mulFront(OpenMatrix4f.createTranslation((float)((float)position.x), (float)((float)position.y), (float)((float)position.z)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(entitypatch.getModelMatrix(1.0f))));
            Vec3 weaponEdge = OpenMatrix4f.transform((OpenMatrix4f)modelTransform, (Vec3)new Vec3f(0.0f, -0.0f, -1.4f).toDoubleVector());
            Level level = ((LivingEntity)entitypatch.getOriginal() ).level();
            Vec3 floorPos = RebellionEvents.getfloor(entitypatch, self.get(), new Vec3f(0.0f, 0.0f, -1.4f), Armatures.BIPED.get().toolR);
            BlockState blockState = ((LivingEntity)entitypatch.getOriginal()).level().getBlockState(BlockPos.containing(floorPos));
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), blockState.is(Blocks.WATER) ? SoundEvents.GENERIC_SPLASH : LegacySwordSounds.GROUND_SLAM.get(), SoundSource.PLAYERS, 1.5f, 1.1f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            weaponEdge = new Vec3(weaponEdge.x, floorPos.y, weaponEdge.z);
            ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)LegacyParticles.WOM_GROUND_SLAM.get(), floorPos.x, (double)((int)floorPos.y + 1), floorPos.z, 1.0, 50.0, 1.0);
            LevelUtil.circleSlamFracture((LivingEntity)((LivingEntity)entitypatch.getOriginal()), (Level)level, (Vec3)weaponEdge, (double)3.5, (boolean)true, (boolean)false);
        };
        public static final AnimationEvent.E0 TORMENT_GROUNDSLAM_SMALL = (entitypatch, self, params) -> {
            Vec3 position = ((LivingEntity)entitypatch.getOriginal()).position();
            OpenMatrix4f modelTransform = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(1.0f), Armatures.BIPED.get().toolR).mulFront(OpenMatrix4f.createTranslation((float)((float)position.x), (float)((float)position.y), (float)((float)position.z)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(entitypatch.getModelMatrix(1.0f))));
            Vec3 weaponEdge = OpenMatrix4f.transform((OpenMatrix4f)modelTransform, (Vec3)new Vec3f(0.0f, 0.0f, -1.4f).toDoubleVector());
            Level level = ((LivingEntity)entitypatch.getOriginal() ).level();
            Vec3 floorPos = RebellionEvents.getfloor(entitypatch, self.get(), new Vec3f(0.0f, 0.0f, -1.4f), Armatures.BIPED.get().toolR);
            BlockState blockState = ((LivingEntity)entitypatch.getOriginal()).level().getBlockState(BlockPos.containing(floorPos));
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), blockState.is(Blocks.WATER) ? SoundEvents.GENERIC_SPLASH : LegacySwordSounds.GROUND_SLAM.get(), SoundSource.PLAYERS, 1.5f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            weaponEdge = new Vec3(weaponEdge.x, floorPos.y, weaponEdge.z);
            ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)LegacyParticles.WOM_GROUND_SLAM.get(), floorPos.x, (double)((int)floorPos.y + 1), floorPos.z, 0.7, 35.0, 0.7);
            LevelUtil.circleSlamFracture((LivingEntity)((LivingEntity)entitypatch.getOriginal()), (Level)level, (Vec3)weaponEdge, (double)2.0, (boolean)true, (boolean)false);
        };
        public static final AnimationEvent.E0 AGONY_AIRBURST_JUMP = (entitypatch, self, params) -> {
            int i;
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.ENDER_DRAGON_SHOOT, SoundSource.PLAYERS, 0.7f, 0.7f);
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.FIREWORK_ROCKET_BLAST, SoundSource.PLAYERS, 0.7f, 0.7f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(1.0f), Armatures.BIPED.get().rootJoint);
            transformMatrix.translate(new Vec3f(0.0f, 0.0f, 0.0f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yRotO + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 80;
            double r = 0.8;
            double t = 0.01;
            for (i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yBodyRotO)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((float)Math.toRadians(90.0), new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)ParticleTypes.POOF, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).getX(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).getY(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).getZ(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
            for (i = 0; i < 24; ++i) {
                ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)ParticleTypes.CLOUD, ((LivingEntity)entitypatch.getOriginal()).getX() + (double)(new Random().nextFloat() - 0.5f), ((LivingEntity)entitypatch.getOriginal()).getY() + (double)0.2f, ((LivingEntity)entitypatch.getOriginal()).getZ() + (double)(new Random().nextFloat() - 0.5f), (double)((new Random().nextFloat() - 0.5f) * 0.05f), (double)(new Random().nextFloat() * 0.5f + 0.05f), (double)((new Random().nextFloat() - 0.5f) * 0.05f));
            }
        };
}

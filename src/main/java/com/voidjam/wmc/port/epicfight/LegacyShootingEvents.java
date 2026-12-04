package com.voidjam.wmc.port.epicfight;
import java.util.Random;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.sounds.SoundSource;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.ParticleOptions;
import yesman.epicfight.api.animation.property.AnimationEvent;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.gameasset.EpicFightSounds;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
public final class LegacyShootingEvents {
 private LegacyShootingEvents() {}
        public static final AnimationEvent.E0 SHOOT_RIGHT = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.LASER_BLAST.get(), SoundSource.PLAYERS, 0.6f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(1.0f), Armatures.BIPED.get().toolR);
            transformMatrix.translate(new Vec3f(0.0f, -0.8f, -0.3f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yRotO + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 20;
            double r = 0.1;
            double t = 0.01;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yBodyRotO)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((transformMatrix.m11 + 0.07f) * 1.5f, new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)ParticleTypes.DRAGON_BREATH, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).getX(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).getY(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).getZ(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        };
        public static final AnimationEvent.E0 SHOTGUN_SHOOT_RIGHT = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.LASER_BLAST.get(), SoundSource.PLAYERS, 0.6f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(1.0f), Armatures.BIPED.get().toolR);
            transformMatrix.translate(new Vec3f(0.0f, -0.8f, -0.3f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yRotO + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 30;
            double r = 0.15;
            double t = 0.01;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yBodyRotO)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((transformMatrix.m11 + 0.07f) * 1.5f, new Vec3f(1.0f, 0.0f, 0.0f));
                rotation.translate(new Vec3f(0.0f, 0.0f, -0.1f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)ParticleTypes.DRAGON_BREATH, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).getX(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).getY(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).getZ(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        };
        public static final AnimationEvent.E0 SHOOT_LEFT = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.LASER_BLAST.get(), SoundSource.PLAYERS, 0.6f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(1.0f), Armatures.BIPED.get().toolL);
            transformMatrix.translate(new Vec3f(0.0f, -0.8f, -0.3f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yRotO + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 20;
            double r = 0.1;
            double t = 0.01;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yBodyRotO)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((transformMatrix.m11 + 0.07f) * 1.5f, new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)ParticleTypes.DRAGON_BREATH, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).getX(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).getY(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).getZ(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        };
        public static final AnimationEvent.E0 SHOTGUN_SHOOT_LEFT = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.LASER_BLAST.get(), SoundSource.PLAYERS, 0.6f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(1.0f), Armatures.BIPED.get().toolL);
            transformMatrix.translate(new Vec3f(0.0f, -0.8f, -0.3f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yRotO + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 30;
            double r = 0.15;
            double t = 0.01;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yBodyRotO)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((transformMatrix.m11 + 0.07f) * 1.5f, new Vec3f(1.0f, 0.0f, 0.0f));
                rotation.translate(new Vec3f(0.0f, 0.0f, -0.1f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)ParticleTypes.DRAGON_BREATH, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).getX(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).getY(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).getZ(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        };
        public static final AnimationEvent.E0 SHOTGUN_SHOOT_BOTH = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.LASER_BLAST.get(), SoundSource.PLAYERS, 0.6f, 0.7f - (new Random().nextFloat() - 0.5f) * 0.2f);
                ((LivingEntity)entitypatch.getOriginal()).level().playSound((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.LASER_BLAST.get(), SoundSource.PLAYERS, 0.6f, 0.7f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            OpenMatrix4f transformMatrixl = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(1.0f), Armatures.BIPED.get().toolL);
            transformMatrixl.translate(new Vec3f(0.0f, -0.8f, -0.3f));
            OpenMatrix4f.mul((OpenMatrix4f)new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yRotO + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f)), (OpenMatrix4f)transformMatrixl, (OpenMatrix4f)transformMatrixl);
            int n = 20;
            double r = 0.1;
            double t = 0.01;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yBodyRotO)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((transformMatrixl.m11 + 0.07f) * 1.5f, new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)ParticleTypes.DRAGON_BREATH, (double)transformMatrixl.m30 + ((LivingEntity)entitypatch.getOriginal()).getX(), (double)transformMatrixl.m31 + ((LivingEntity)entitypatch.getOriginal()).getY(), (double)transformMatrixl.m32 + ((LivingEntity)entitypatch.getOriginal()).getZ(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
            OpenMatrix4f transformMatrixr = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(1.0f), Armatures.BIPED.get().toolR);
            transformMatrixr.translate(new Vec3f(0.0f, -0.8f, -0.3f));
            OpenMatrix4f.mul((OpenMatrix4f)new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yRotO + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f)), (OpenMatrix4f)transformMatrixr, (OpenMatrix4f)transformMatrixr);
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).yBodyRotO)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((transformMatrixr.m11 + 0.07f) * 1.5f, new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)ParticleTypes.DRAGON_BREATH, (double)transformMatrixr.m30 + ((LivingEntity)entitypatch.getOriginal()).getX(), (double)transformMatrixr.m31 + ((LivingEntity)entitypatch.getOriginal()).getY(), (double)transformMatrixr.m32 + ((LivingEntity)entitypatch.getOriginal()).getZ(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        };
}

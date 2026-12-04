/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.mojang.math.Matrix4f
 *  net.minecraft.client.Camera
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.particle.ParticleProvider
 *  net.minecraft.client.particle.ParticleRenderType
 *  net.minecraft.client.particle.SpriteSet
 *  net.minecraft.client.renderer.texture.OverlayTexture
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  yesman.epicfight.api.animation.Pose
 *  yesman.epicfight.api.animation.types.StaticAnimation
 *  yesman.epicfight.api.client.model.AnimatedMesh
 *  yesman.epicfight.api.client.model.Mesh
 *  yesman.epicfight.api.model.Armature
 *  yesman.epicfight.api.utils.math.OpenMatrix4f
 *  yesman.epicfight.client.ClientEngine
 *  yesman.epicfight.client.particle.CustomModelParticle
 *  yesman.epicfight.client.renderer.patched.entity.PatchedEntityRenderer
 *  yesman.epicfight.main.EpicFightMod
 *  yesman.epicfight.world.capabilities.EpicFightCapabilities
 *  yesman.epicfight.world.capabilities.entitypatch.EntityPatch
 *  yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch
 */
package com.dfdyz.epicacg.client.particle;

import com.dfdyz.epicacg.client.render.EpicACGRenderType;
import com.dfdyz.epicacg.client.render.IPatchedAnimatedMesh;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Matrix4f;
import java.awt.Color;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import yesman.epicfight.api.animation.Pose;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.client.model.AnimatedMesh;
import yesman.epicfight.api.client.model.Mesh;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.client.ClientEngine;
import yesman.epicfight.client.particle.CustomModelParticle;
import yesman.epicfight.client.renderer.patched.entity.PatchedEntityRenderer;
import yesman.epicfight.main.EpicFightMod;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.EntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

public class EntityAfterImgParticleEx
extends CustomModelParticle<AnimatedMesh> {
    private OpenMatrix4f[] poseMatrices;
    private Matrix4f modelMatrix;

    public EntityAfterImgParticleEx(ClientLevel level, double x, double y, double z, double xd, double yd, double zd, int lft, AnimatedMesh particleMesh, OpenMatrix4f[] matrices, Matrix4f modelMatrix) {
        super(level, x, y, z, xd, yd, zd, (Mesh)particleMesh);
        this.poseMatrices = matrices;
        this.modelMatrix = modelMatrix;
        this.f_107225_ = lft;
        this.f_107227_ = 1.0f;
        this.f_107228_ = 1.0f;
        this.f_107229_ = 1.0f;
        this.f_107230_ = 0.3f;
    }

    public ParticleRenderType m_7556_() {
        return EpicACGRenderType.TRANSLUCENT;
    }

    public boolean shouldCull() {
        return false;
    }

    public void m_5989_() {
        if (this.f_107224_++ >= this.f_107225_) {
            this.m_107274_();
        } else {
            this.pitchO = this.pitch;
            this.yawO = this.yaw;
            this.f_107204_ = this.f_107231_;
            this.scaleO = this.scale;
        }
    }

    public void m_5744_(VertexConsumer vertexConsumer, Camera camera, float partialTicks) {
        PoseStack poseStack = new PoseStack();
        this.setupPoseStack(poseStack, camera, partialTicks);
        poseStack.m_166854_(this.modelMatrix);
        ((IPatchedAnimatedMesh)this.particleMesh).drawWithPoseNoTexture2(poseStack, vertexConsumer, 0xF000F0, this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_, OverlayTexture.f_118083_, this.poseMatrices);
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class Provider
    implements ParticleProvider<SimpleParticleType> {
        public Provider(SpriteSet spriteSet) {
        }

        public Particle createParticle(SimpleParticleType typeIn, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            Entity entity = level.m_6815_((int)Double.doubleToLongBits(x));
            LivingEntityPatch entitypatch = (LivingEntityPatch)EpicFightCapabilities.getEntityPatch((Entity)entity, LivingEntityPatch.class);
            int modid = (int)Double.doubleToRawLongBits(y);
            int animid = (int)Double.doubleToRawLongBits(z);
            StaticAnimation animation = EpicFightMod.getInstance().animationManager.findAnimationById(modid, animid);
            Color color = new Color((int)Double.doubleToRawLongBits(ySpeed), true);
            int lt = (int)Double.doubleToRawLongBits(zSpeed);
            if (entitypatch != null && ClientEngine.getInstance().renderEngine.hasRendererFor(entitypatch.getOriginal())) {
                PatchedEntityRenderer renderer = ClientEngine.getInstance().renderEngine.getEntityRenderer(entitypatch.getOriginal());
                Armature armature = entitypatch.getArmature();
                Pose modelPose = animation.getPoseByTime(entitypatch, (float)xSpeed, 0.0f);
                PoseStack poseStack = new PoseStack();
                OpenMatrix4f[] matrices = armature.getPoseAsTransformMatrix(modelPose);
                renderer.mulPoseStack(poseStack, armature, entitypatch.getOriginal(), (EntityPatch)entitypatch, 1.0f);
                for (int i = 0; i < matrices.length; ++i) {
                    matrices[i] = OpenMatrix4f.mul((OpenMatrix4f)matrices[i], (OpenMatrix4f)armature.searchJointById(i).getToOrigin(), null);
                }
                AnimatedMesh mesh = renderer.getMesh((EntityPatch)entitypatch);
                Vec3 pos = entity.m_20318_(0.5f);
                EntityAfterImgParticleEx particle = new EntityAfterImgParticleEx(level, pos.m_7096_(), pos.m_7098_(), pos.m_7094_(), 0.0, 0.0, 0.0, lt, mesh, matrices, poseStack.m_85850_().m_85861_());
                particle.m_107253_((float)color.getRed() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getBlue() / 255.0f);
                particle.m_107271_((float)color.getAlpha() / 255.0f);
                return particle;
            }
            return null;
        }
    }
}


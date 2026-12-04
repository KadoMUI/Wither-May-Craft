/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.mojang.math.Vector3f
 *  net.minecraft.client.Camera
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.particle.ParticleProvider
 *  net.minecraft.client.particle.ParticleRenderType
 *  net.minecraft.client.particle.SpriteSet
 *  net.minecraft.client.particle.TextureSheetParticle
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.dfdyz.epicacg.client.particle.GenshinImpact;

import com.dfdyz.epicacg.client.render.EpicACGRenderType;
import com.dfdyz.epicacg.client.render.pipeline.PostEffectPipelines;
import com.dfdyz.epicacg.registry.Particles;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Vector3f;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class GenShinBowLandingParticle
extends TextureSheetParticle {
    private Vector3f[] avector3f = new Vector3f[]{new Vector3f(-3.0f, -3.0f, 0.0f), new Vector3f(-3.0f, 3.0f, 0.0f), new Vector3f(3.0f, 3.0f, 0.0f), new Vector3f(3.0f, -3.0f, 0.0f)};

    protected GenShinBowLandingParticle(ClientLevel level, double x, double y, double z, double xd, double yd, double zd, int lifeTick) {
        super(level, x, y, z, xd, yd, zd);
        this.f_107212_ = x;
        this.f_107213_ = y + (double)0.05f;
        this.f_107214_ = z;
        this.f_107227_ = (float)xd;
        this.f_107228_ = (float)yd;
        this.f_107229_ = (float)zd;
        this.f_107225_ = lifeTick;
        level.m_7106_((ParticleOptions)Particles.GENSHIN_BOW_LANDING2.get(), this.f_107212_, this.f_107213_, this.f_107214_ + 0.3, 30.0, 0.0, 0.0);
        level.m_7106_((ParticleOptions)Particles.GENSHIN_BOW_LANDING2.get(), this.f_107212_ + 0.5, this.f_107213_, this.f_107214_, 20.0, 90.0, 0.0);
        level.m_7106_((ParticleOptions)Particles.GENSHIN_BOW_LANDING2.get(), this.f_107212_ - 0.35, this.f_107213_, this.f_107214_ - 0.35, 25.0, -135.0, 0.0);
        for (int i = 0; i < 9; ++i) {
            double offd = this.f_107223_.nextDouble(0.0, 2.5);
            double offr = this.f_107223_.nextDouble(0.0, 360.0);
            int offt = this.f_107223_.nextInt(2, 8);
            level.m_7106_((ParticleOptions)Particles.GENSHIN_BOW_LANDING3.get(), this.f_107212_ + Math.cos(offr) * offd, this.f_107213_, this.f_107214_ - Math.sin(offr) * offd, (double)offt, 0.0, 0.0);
        }
    }

    public ParticleRenderType m_7556_() {
        return EpicACGRenderType.getBloomRenderTypeByTexture(EpicACGRenderType.GS_BOW_LANDONG_PARTICLE_TEX);
    }

    public void m_5989_() {
        if (this.f_107224_++ >= this.f_107225_) {
            this.m_107274_();
        }
    }

    public void m_5744_(VertexConsumer vertexConsumer, Camera camera, float tick) {
        if (!PostEffectPipelines.isActive()) {
            return;
        }
        EpicACGRenderType.getBloomRenderTypeByTexture(EpicACGRenderType.GS_BOW_LANDONG_PARTICLE_TEX).callPipeline();
        Vec3 vec3 = camera.m_90583_();
        float f = (float)(this.f_107212_ - vec3.m_7096_());
        float f1 = (float)(this.f_107213_ - vec3.m_7098_());
        float f2 = (float)(this.f_107214_ - vec3.m_7094_());
        Vector3f[] avector3f = new Vector3f[]{new Vector3f(-1.0f, 0.0f, -1.0f), new Vector3f(-1.0f, 0.0f, 1.0f), new Vector3f(1.0f, 0.0f, 1.0f), new Vector3f(1.0f, 0.0f, -1.0f)};
        for (int i = 0; i < 4; ++i) {
            Vector3f vector3f = avector3f[i];
            vector3f.m_122261_(1.5f);
            vector3f.m_122272_(f, f1, f2);
        }
        int t = Math.min(9, (int)Math.floor(((float)this.f_107224_ + tick) / (float)this.f_107225_ * 10.0f));
        float u0 = (float)(t % 4) * 0.25f;
        float u1 = (float)(t % 4 + 1) * 0.25f;
        float v0 = (float)(t / 4) * 0.25f;
        float v1 = (float)(t / 4 + 1) * 0.25f;
        int light = this.m_6355_(tick);
        vertexConsumer.m_5483_((double)avector3f[0].m_122239_(), (double)avector3f[0].m_122260_(), (double)avector3f[0].m_122269_()).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_).m_7421_(u1, v1).m_85969_(light).m_5752_();
        vertexConsumer.m_5483_((double)avector3f[1].m_122239_(), (double)avector3f[1].m_122260_(), (double)avector3f[1].m_122269_()).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_).m_7421_(u1, v0).m_85969_(light).m_5752_();
        vertexConsumer.m_5483_((double)avector3f[2].m_122239_(), (double)avector3f[2].m_122260_(), (double)avector3f[2].m_122269_()).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_).m_7421_(u0, v0).m_85969_(light).m_5752_();
        vertexConsumer.m_5483_((double)avector3f[3].m_122239_(), (double)avector3f[3].m_122260_(), (double)avector3f[3].m_122269_()).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_).m_7421_(u0, v1).m_85969_(light).m_5752_();
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class Provider
    implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public Provider(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new GenShinBowLandingParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed, 3);
        }
    }
}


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
 *  net.minecraft.client.particle.SingleQuadParticle
 *  net.minecraft.client.particle.SpriteSet
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.dfdyz.epicacg.client.particle.DMC;

import com.dfdyz.epicacg.client.render.EpicACGRenderType;
import com.dfdyz.epicacg.client.render.custom.BloomParticleRenderType;
import com.dfdyz.epicacg.client.render.pipeline.PostEffectPipelines;
import com.dfdyz.epicacg.utils.RenderUtils;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Vector3f;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class JCBladeTrail
extends SingleQuadParticle {
    protected float timeOffset = 0.0f;
    protected final double X;
    protected final double Y;
    protected final double Z;
    static ResourceLocation texture = RenderUtils.GetTexture("particle/sparks");
    static BloomParticleRenderType renderType = EpicACGRenderType.getBloomRenderTypeByTexture(texture);

    public JCBladeTrail(ClientLevel level, double x, double y, double z, double rx, double ry, double rz) {
        super(level, x, y, z, rx, ry, rz);
        this.f_107225_ = 9;
        this.timeOffset = this.f_107223_.nextFloat(0.0f, 1.0f);
        this.X = x;
        this.Y = y;
        this.Z = z;
        this.f_107215_ = rx;
        this.f_107216_ = ry;
        this.f_107217_ = rz;
        this.f_107227_ = 0.55f;
        this.f_107228_ = 0.6902f;
        this.f_107229_ = 1.0f;
        this.f_107230_ = 0.8f;
    }

    public boolean shouldCull() {
        return false;
    }

    protected float m_5970_() {
        return 0.0f;
    }

    protected float m_5952_() {
        return 0.0f;
    }

    protected float m_5951_() {
        return 0.0f;
    }

    protected float m_5950_() {
        return 0.0f;
    }

    public void m_5989_() {
        if (this.f_107224_++ > this.f_107225_) {
            this.m_107274_();
        }
    }

    public void m_5744_(VertexConsumer buffer, Camera camera, float pt) {
        if (!PostEffectPipelines.isActive()) {
            return;
        }
        renderType.callPipeline();
        float at = (float)this.f_107224_ + pt;
        if (at < this.timeOffset || at > (float)this.f_107225_ + this.timeOffset) {
            return;
        }
        float t = Math.min(1.0f, at / (float)this.f_107225_ * 2.5f);
        Vec3 vec3 = camera.m_90583_();
        float f = (float)(this.X - vec3.m_7096_());
        float f1 = (float)(this.Y - vec3.m_7098_());
        float f2 = (float)(this.Z - vec3.m_7094_());
        Vector3f right = new Vector3f(f, f1, f2);
        Vector3f dir = new Vector3f((float)this.f_107215_, (float)this.f_107216_, (float)this.f_107217_);
        dir.m_122261_(t);
        right.m_122279_(dir);
        right.m_122278_();
        float _t = (float)Math.sqrt(Math.min(1.0f, ((float)this.f_107225_ - at) / (float)this.f_107225_ * 2.5f));
        right.m_122261_(0.015f * _t);
        Vector3f left = right.m_122281_();
        left.m_122261_(-1.0f);
        Vector3f[] points = new Vector3f[]{right.m_122281_(), left.m_122281_(), left.m_122281_(), right.m_122281_()};
        points[2].m_122253_(dir);
        points[3].m_122253_(dir);
        for (int i = 0; i < 4; ++i) {
            Vector3f vector3f = points[i];
            vector3f.m_122272_(f, f1, f2);
        }
        float u0 = 0.0f;
        float u1 = 1.0f;
        float v0 = 0.0f;
        float v1 = 1.0f;
        int light = 0xF000F0;
        buffer.m_5483_((double)points[0].m_122239_(), (double)points[0].m_122260_(), (double)points[0].m_122269_()).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_).m_7421_(u1, v1).m_85969_(light).m_5752_();
        buffer.m_5483_((double)points[1].m_122239_(), (double)points[1].m_122260_(), (double)points[1].m_122269_()).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_).m_7421_(u1, v0).m_85969_(light).m_5752_();
        buffer.m_5483_((double)points[2].m_122239_(), (double)points[2].m_122260_(), (double)points[2].m_122269_()).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_).m_7421_(u0, v0).m_85969_(light).m_5752_();
        buffer.m_5483_((double)points[3].m_122239_(), (double)points[3].m_122260_(), (double)points[3].m_122269_()).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_).m_7421_(u0, v1).m_85969_(light).m_5752_();
    }

    public ParticleRenderType m_7556_() {
        return renderType;
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class Provider
    implements ParticleProvider<SimpleParticleType> {
        public Provider(SpriteSet spriteSet) {
        }

        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new JCBladeTrail(worldIn, x, y, z, xSpeed, ySpeed, zSpeed);
        }
    }
}


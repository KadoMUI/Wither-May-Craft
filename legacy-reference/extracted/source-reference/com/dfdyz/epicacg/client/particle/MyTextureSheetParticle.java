/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.mojang.math.Quaternion
 *  com.mojang.math.Vector3f
 *  net.minecraft.client.Camera
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.particle.ParticleProvider
 *  net.minecraft.client.particle.ParticleRenderType
 *  net.minecraft.client.particle.SingleQuadParticle
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.dfdyz.epicacg.client.particle;

import com.dfdyz.epicacg.client.render.EpicACGRenderType;
import com.dfdyz.epicacg.utils.RenderUtils;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Quaternion;
import com.mojang.math.Vector3f;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class MyTextureSheetParticle
extends SingleQuadParticle {
    protected final int maxframe;
    protected final ResourceLocation texture;

    protected MyTextureSheetParticle(ClientLevel level, double x, double y, double z, double xd, double yd, double zd, ResourceLocation texture) {
        super(level, x, y, z, xd, yd, zd);
        this.maxframe = (int)yd;
        this.texture = texture;
        this.m_107257_((int)zd);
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

    public ParticleRenderType m_7556_() {
        return EpicACGRenderType.getRenderTypeByTexture(this.texture);
    }

    public void m_5744_(VertexConsumer buffer, Camera camera, float pt) {
        RenderUtils.GLSetTexture(this.texture);
        Vec3 vec3 = camera.m_90583_();
        float rt = ((float)this.f_107224_ + pt) / (float)this.f_107225_;
        float f = (float)(Mth.m_14139_((double)pt, (double)this.f_107209_, (double)this.f_107212_) - vec3.m_7096_());
        float f1 = (float)(Mth.m_14139_((double)pt, (double)this.f_107210_, (double)this.f_107213_) - vec3.m_7098_());
        float f2 = (float)(Mth.m_14139_((double)pt, (double)this.f_107211_, (double)this.f_107214_) - vec3.m_7094_());
        Quaternion quaternion = camera.m_90591_();
        Vector3f[] vertexes = new Vector3f[]{new Vector3f(-1.0f, -1.0f, 0.0f), new Vector3f(-1.0f, 1.0f, 0.0f), new Vector3f(1.0f, 1.0f, 0.0f), new Vector3f(1.0f, -1.0f, 0.0f)};
        float f4 = 0.8f;
        for (int i = 0; i < 4; ++i) {
            Vector3f vector3f = vertexes[i];
            vector3f.m_122251_(quaternion);
            vector3f.m_122261_(f4);
            vector3f.m_122272_(f, f1, f2);
        }
        int t = Math.min(this.maxframe - 1, (int)Math.floor(rt * (float)this.maxframe));
        float per = 1.0f / (float)this.maxframe;
        float u0 = (float)t * per;
        float u1 = (float)(t + 1) * per;
        float v0 = 0.0f;
        float v1 = 1.0f;
        int light = this.m_6355_(pt);
        buffer.m_5483_((double)vertexes[0].m_122239_(), (double)vertexes[0].m_122260_(), (double)vertexes[0].m_122269_()).m_7421_(u1, v1).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_).m_85969_(light).m_5752_();
        buffer.m_5483_((double)vertexes[1].m_122239_(), (double)vertexes[1].m_122260_(), (double)vertexes[1].m_122269_()).m_7421_(u1, v0).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_).m_85969_(light).m_5752_();
        buffer.m_5483_((double)vertexes[2].m_122239_(), (double)vertexes[2].m_122260_(), (double)vertexes[2].m_122269_()).m_7421_(u0, v0).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_).m_85969_(light).m_5752_();
        buffer.m_5483_((double)vertexes[3].m_122239_(), (double)vertexes[3].m_122260_(), (double)vertexes[3].m_122269_()).m_7421_(u0, v1).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_).m_85969_(light).m_5752_();
    }

    public boolean shouldCull() {
        return false;
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class BlackKnightProvider
    implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new MyTextureSheetParticle(worldIn, x, y + 0.5, z, 0.0, 7.0, 10.0, EpicACGRenderType.BLACK_KNIGHT_PARTICLE_TEX);
        }
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class BloodThirstyProvider
    implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new MyTextureSheetParticle(worldIn, x, y + 0.5, z, 1.0, 6.0, 10.0, EpicACGRenderType.BLOOD_THIRSTY_PARTICLE_TEX);
        }
    }
}


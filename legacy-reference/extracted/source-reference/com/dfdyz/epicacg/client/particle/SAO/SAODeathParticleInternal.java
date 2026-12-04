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
 *  net.minecraft.client.particle.SpriteSet
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.dfdyz.epicacg.client.particle.SAO;

import com.dfdyz.epicacg.client.render.EpicACGRenderType;
import com.dfdyz.epicacg.client.render.pipeline.PostEffectPipelines;
import com.dfdyz.epicacg.utils.GlobalVal;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Quaternion;
import com.mojang.math.Vector3f;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class SAODeathParticleInternal
extends Particle {
    private float rotation;
    private Vector3f vector;
    private float rotSpeed;
    private int style;

    protected SAODeathParticleInternal(ClientLevel p_107670_, double x, double y, double z, double speedx, double speedy, double speedz, int lifetime) {
        super(p_107670_, x, y, z, speedx, speedy, speedz);
        this.vector = new Vector3f(this.f_107223_.nextFloat(2.0f) - 1.0f, this.f_107223_.nextFloat(2.0f) - 1.0f, this.f_107223_.nextFloat(2.0f) - 1.0f);
        this.vector.m_122278_();
        this.rotation = this.f_107223_.nextFloat(360.0f);
        this.rotSpeed = this.f_107223_.nextFloat(30.0f) + 10.0f;
        this.f_107225_ = lifetime;
        this.style = this.f_107223_.nextInt(8);
        this.f_107226_ = 0.0f;
    }

    public ParticleRenderType m_7556_() {
        return EpicACGRenderType.SAO_DEATH_PARTICLE;
    }

    public void m_5989_() {
        super.m_5989_();
        this.f_107215_ += (double)(0.01f * GlobalVal.WX);
        this.f_107217_ += (double)(0.01f * GlobalVal.WZ);
    }

    public void m_5744_(VertexConsumer vertexBuffer, Camera camera, float pt) {
        if (!PostEffectPipelines.isActive()) {
            return;
        }
        EpicACGRenderType.SAO_DEATH_PARTICLE.callPipeline();
        float agef = (float)this.f_107224_ + pt;
        float s = (float)Math.sqrt(1.0f - Math.min(1.0f, Math.max(0.0f, agef - 1.0f) / (float)this.f_107225_));
        Vec3 camPos = camera.m_90583_();
        float f = (float)(Mth.m_14139_((double)pt, (double)this.f_107209_, (double)this.f_107212_) - camPos.m_7096_());
        float f1 = (float)(Mth.m_14139_((double)pt, (double)this.f_107210_, (double)this.f_107213_) - camPos.m_7098_());
        float f2 = (float)(Mth.m_14139_((double)pt, (double)this.f_107211_, (double)this.f_107214_) - camPos.m_7094_());
        Vector3f[] avector3f = new Vector3f[]{new Vector3f(-1.0f, -1.0f, 0.0f), new Vector3f(-1.0f, 1.0f, 0.0f), new Vector3f(1.0f, 1.0f, 0.0f), new Vector3f(1.0f, -1.0f, 0.0f)};
        float f4 = 0.15f * s;
        Quaternion quaternion = new Quaternion(this.vector, this.rotation + this.rotSpeed * agef, true);
        for (int i = 0; i < 4; ++i) {
            Vector3f vector3f = avector3f[i];
            vector3f.m_122251_(quaternion);
            vector3f.m_122261_(f4);
            vector3f.m_122272_(f, f1, f2);
        }
        int c = this.style % 4;
        int r = this.style / 4;
        float f7 = (float)c * 0.25f;
        float f8 = (float)(c + 1) * 0.25f;
        float f5 = (float)r * 0.25f;
        float f6 = (float)(r + 1) * 0.25f;
        int lightColor = 0xF000F0;
        vertexBuffer.m_5483_((double)avector3f[0].m_122239_(), (double)avector3f[0].m_122260_(), (double)avector3f[0].m_122269_()).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_ * s).m_7421_(f8, f6).m_85969_(lightColor).m_5752_();
        vertexBuffer.m_5483_((double)avector3f[1].m_122239_(), (double)avector3f[1].m_122260_(), (double)avector3f[1].m_122269_()).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_ * s).m_7421_(f8, f5).m_85969_(lightColor).m_5752_();
        vertexBuffer.m_5483_((double)avector3f[2].m_122239_(), (double)avector3f[2].m_122260_(), (double)avector3f[2].m_122269_()).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_ * s).m_7421_(f7, f5).m_85969_(lightColor).m_5752_();
        vertexBuffer.m_5483_((double)avector3f[3].m_122239_(), (double)avector3f[3].m_122260_(), (double)avector3f[3].m_122269_()).m_85950_(this.f_107227_, this.f_107228_, this.f_107229_, this.f_107230_ * s).m_7421_(f7, f6).m_85969_(lightColor).m_5752_();
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class Provider
    implements ParticleProvider<SimpleParticleType> {
        public Provider(SpriteSet spriteSet) {
        }

        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            SAODeathParticleInternal particle = new SAODeathParticleInternal(worldIn, x, y, z, xSpeed, ySpeed, zSpeed, 30);
            return particle;
        }
    }
}


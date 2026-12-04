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
 *  net.minecraft.client.particle.ParticleRenderType
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.Vec3
 */
package com.dfdyz.epicacg.client.particle.DMC;

import com.dfdyz.epicacg.client.render.EpicACGRenderType;
import com.dfdyz.epicacg.client.render.pipeline.PostEffectPipelines;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Quaternion;
import com.mojang.math.Vector3f;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public class SpaceBrokenEndParticle
extends Particle {
    private float rotation;
    private Vector3f vector;
    private float rotSpeed;
    private int style;

    public SpaceBrokenEndParticle(ClientLevel level, double x, double y, double z, int lifetime) {
        super(level, x, y, z);
        this.vector = new Vector3f(this.f_107223_.nextFloat(2.0f) - 1.0f, this.f_107223_.nextFloat(2.0f) - 1.0f, this.f_107223_.nextFloat(2.0f) - 1.0f);
        this.vector.m_122278_();
        this.rotation = this.f_107223_.nextFloat(360.0f);
        this.rotSpeed = this.f_107223_.nextFloat(5.0f) + 5.0f;
        this.f_107225_ = lifetime;
        this.style = this.f_107223_.nextInt(4);
        this.f_107226_ = this.f_107223_.nextFloat(1.0f, 2.0f);
        this.f_107216_ = -0.1f;
    }

    public void m_5989_() {
        super.m_5989_();
        if (this.f_107224_ > 1 && this.f_107213_ - this.f_107210_ > (double)-0.1f) {
            this.m_107274_();
        }
    }

    public void m_5744_(VertexConsumer buffer, Camera camera, float pt) {
        if (!PostEffectPipelines.isActive()) {
            return;
        }
        EpicACGRenderType.SpaceBrokenEnd.callPipeline();
        float agef = (float)this.f_107224_ + pt;
        Vec3 camPos = camera.m_90583_();
        float f = (float)(Mth.m_14139_((double)pt, (double)this.f_107209_, (double)this.f_107212_) - camPos.m_7096_());
        float f1 = (float)(Mth.m_14139_((double)pt, (double)this.f_107210_, (double)this.f_107213_) - camPos.m_7098_());
        float f2 = (float)(Mth.m_14139_((double)pt, (double)this.f_107211_, (double)this.f_107214_) - camPos.m_7094_());
        Vector3f[] avector3f = new Vector3f[]{new Vector3f(-1.0f, -1.0f, 0.0f), new Vector3f(-1.0f, 1.0f, 0.0f), new Vector3f(1.0f, 1.0f, 0.0f), new Vector3f(1.0f, -1.0f, 0.0f)};
        Vector3f normal = new Vector3f(0.0f, 0.0f, 1.0f);
        float f4 = 1.2f;
        Quaternion quaternion = new Quaternion(this.vector, this.rotation + this.rotSpeed * agef, true);
        for (int i = 0; i < 4; ++i) {
            Vector3f vector3f = avector3f[i];
            vector3f.m_122251_(quaternion);
            vector3f.m_122261_(f4);
            vector3f.m_122272_(f, f1, f2);
        }
        normal.m_122251_(quaternion);
        int c = this.style % 2;
        int r = this.style / 2;
        float f7 = (float)c * 0.5f;
        float f8 = (float)(c + 1) * 0.5f;
        float f5 = (float)r * 0.5f;
        float f6 = (float)(r + 1) * 0.5f;
        int lightColor = 0xF000F0;
        Vector3f camNormal = camera.m_90596_().m_122281_();
        camNormal.m_122278_();
        normal.m_122278_();
        float offset = Math.abs(camNormal.m_122276_(normal));
        float camYaw = camera.m_90590_();
        camYaw = (camYaw % 360.0f + 360.0f + 180.0f * offset) % 360.0f / 360.0f;
        camYaw = (double)camYaw < 0.5 ? camYaw * 2.0f : -camYaw * 2.0f + 2.0f;
        float camPitch = camera.m_90589_();
        camPitch = camPitch > 0.0f ? camPitch : -(camPitch /= 90.0f);
        buffer.m_5483_((double)avector3f[0].m_122239_(), (double)avector3f[0].m_122260_(), (double)avector3f[0].m_122269_()).m_85950_(offset, camYaw, camPitch, 1.0f).m_7421_(f8, f6).m_85969_(lightColor).m_5752_();
        buffer.m_5483_((double)avector3f[1].m_122239_(), (double)avector3f[1].m_122260_(), (double)avector3f[1].m_122269_()).m_85950_(offset, camYaw, camPitch, 1.0f).m_7421_(f8, f5).m_85969_(lightColor).m_5752_();
        buffer.m_5483_((double)avector3f[2].m_122239_(), (double)avector3f[2].m_122260_(), (double)avector3f[2].m_122269_()).m_85950_(offset, camYaw, camPitch, 1.0f).m_7421_(f7, f5).m_85969_(lightColor).m_5752_();
        buffer.m_5483_((double)avector3f[3].m_122239_(), (double)avector3f[3].m_122260_(), (double)avector3f[3].m_122269_()).m_85950_(offset, camYaw, camPitch, 1.0f).m_7421_(f7, f6).m_85969_(lightColor).m_5752_();
    }

    public boolean shouldCull() {
        return false;
    }

    public ParticleRenderType m_7556_() {
        return EpicACGRenderType.SpaceBrokenEnd;
    }
}


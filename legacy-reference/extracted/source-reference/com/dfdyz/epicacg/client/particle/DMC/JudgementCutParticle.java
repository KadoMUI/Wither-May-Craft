/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.particle.NoRenderParticle
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.particle.ParticleProvider
 *  net.minecraft.client.particle.ParticleRenderType
 *  net.minecraft.client.particle.SpriteSet
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.dfdyz.epicacg.client.particle.DMC;

import com.dfdyz.epicacg.client.particle.DMC.JCBladeTrail;
import com.dfdyz.epicacg.utils.RenderUtils;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class JudgementCutParticle
extends NoRenderParticle {
    public JudgementCutParticle(ClientLevel level, double x, double y, double z, double rx, double ry, double rz) {
        super(level, x, y, z, rx, ry, rz);
        this.f_107225_ = 25;
    }

    public boolean shouldCull() {
        return false;
    }

    public void m_5989_() {
        if (this.f_107224_++ >= this.f_107225_) {
            this.m_107274_();
        }
        for (int i = 0; i < 2; ++i) {
            float r = this.f_107223_.nextFloat(5.0f, 8.0f);
            float theta = this.f_107223_.nextFloat(0.0f, 360.0f);
            float beta = this.f_107223_.nextFloat(45.0f, 80.0f);
            float r2 = 8.0f;
            float theta2 = this.f_107223_.nextFloat(180.0f + theta - 45.0f, 180.0f + theta + 45.0f);
            float beta2 = this.f_107223_.nextFloat(180.0f + beta - 20.0f, 180.0f + beta + 20.0f);
            theta = (float)((double)(theta / 180.0f) * Math.PI);
            beta = (float)((double)(beta / 180.0f) * Math.PI);
            theta2 = (float)((double)(theta2 / 180.0f) * Math.PI);
            beta2 = (float)((double)(beta2 / 180.0f) * Math.PI);
            float scale = 1.35f;
            double sr = (double)r * Math.sin(beta);
            double sx = sr * Math.sin(theta) * (double)scale;
            double sy = (double)r * Math.cos(beta) * (double)scale;
            double sz = sr * Math.cos(theta) * (double)scale;
            double er = (double)r2 * Math.sin(beta2);
            double ex = er * Math.sin(theta2) * (double)scale;
            double ey = (double)r2 * Math.cos(beta2) * (double)scale;
            double ez = er * Math.cos(theta2) * (double)scale;
            RenderUtils.AddParticle(this.f_107208_, (Particle)new JCBladeTrail(this.f_107208_, sx + this.f_107212_, sy + this.f_107213_ + 1.2, sz + this.f_107214_, -ex - sx, ey - sy, -ez - sz));
        }
    }

    public ParticleRenderType m_7556_() {
        return ParticleRenderType.f_107430_;
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class Provider
    implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public Provider(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new JudgementCutParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed);
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.particle.ParticleProvider
 *  net.minecraft.client.particle.ParticleRenderType
 *  net.minecraft.client.particle.SpriteSet
 *  net.minecraft.client.particle.TextureSheetParticle
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.dfdyz.epicacg.client.particle.SAO;

import java.util.Random;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class SparksSplashParticle
extends TextureSheetParticle {
    private int lt = 0;

    protected SparksSplashParticle(ClientLevel level, double x, double y, double z, double xd, double yd, double zd) {
        super(level, x, y, z, xd, yd, zd);
        this.f_107212_ = x;
        this.f_107213_ = y + 0.5;
        this.f_107214_ = z;
        this.f_107215_ = xd;
        this.f_107216_ = yd;
        this.f_107217_ = zd;
    }

    protected int m_6355_(float p_107249_) {
        int i = super.m_6355_(p_107249_);
        int k = i >> 16 & 0xFF;
        return 0xF0 | k << 16;
    }

    public void m_5989_() {
        super.m_5989_();
        float a = Math.max(1.0f * (float)this.f_107225_ / (float)(this.lt - 1), 1.0f);
        this.m_107253_(1.0f, a * 0.5f, a * 0.5f);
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
            SparksSplashParticle particle = new SparksSplashParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed);
            particle.m_6257_(0.0, 0.5, 0.0);
            Random random = new Random();
            float mass = random.nextFloat() + 0.2f;
            particle.f_107225_ = 21 + random.nextInt() % 10;
            particle.lt = particle.f_107225_;
            particle.f_107226_ = mass * 1.5f;
            particle.m_108335_(this.spriteSet);
            particle.m_6569_(0.4f);
            particle.m_107253_(1.0f, 0.5f, 0.5f);
            return particle;
        }
    }
}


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
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.dfdyz.epicacg.client.particle.SAO;

import com.dfdyz.epicacg.registry.Particles;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class SparksSplashHitParticle
extends NoRenderParticle {
    protected SparksSplashHitParticle(ClientLevel level, double x, double y, double z, double xd, double yd, double zd) {
        super(level, x, y, z, xd, yd, zd);
        int cnt = this.f_107223_.nextInt() % 5 + 15;
        for (int i = 0; i < cnt; ++i) {
            double ox = this.f_107223_.nextDouble() * 2.0;
            double oy = this.f_107223_.nextDouble() * 2.0;
            double oz = this.f_107223_.nextDouble() * 2.0;
            level.m_7106_((ParticleOptions)Particles.SPARKS_SPLASH.get(), this.f_107212_, this.f_107213_, this.f_107214_, xd + ox, yd + oy, zd + oz);
        }
    }

    public ParticleRenderType m_7556_() {
        return ParticleRenderType.f_107430_;
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class Provider
    implements ParticleProvider<SimpleParticleType> {
        public Provider(SpriteSet spriteSet) {
        }

        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new SparksSplashHitParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed);
        }
    }
}


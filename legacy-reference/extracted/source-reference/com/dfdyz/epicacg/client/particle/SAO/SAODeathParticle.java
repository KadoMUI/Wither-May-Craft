/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.particle.NoRenderParticle
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.particle.ParticleProvider
 *  net.minecraft.client.particle.SpriteSet
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.dfdyz.epicacg.client.particle.SAO;

import com.dfdyz.epicacg.registry.Particles;
import com.dfdyz.epicacg.utils.DeathParticleHandler;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class SAODeathParticle
extends NoRenderParticle {
    protected SAODeathParticle(ClientLevel level, double x, double y, double z, double _0, double _1, double _2) {
        super(level, x, y, z, 0.0, 0.0, 0.0);
        this.f_107225_ = 3;
        int eid = (int)Double.doubleToLongBits(_0);
        DeathParticleHandler.ParticleTransformed transform = DeathParticleHandler.TransformPool.get(eid);
        DeathParticleHandler.TransformPool.remove(eid);
        float per = 1.0f / transform.density;
        Vec3 rect3d = transform.maxV.m_82546_(transform.minV);
        int cx = (int)(rect3d.f_82479_ / (double)per);
        int cy = (int)(rect3d.f_82480_ / (double)per);
        int cz = (int)(rect3d.f_82481_ / (double)per);
        Vec3 center = transform.minV.m_82549_(rect3d.m_82490_(0.5));
        for (int i = 0; i <= cx; ++i) {
            for (int j = 0; j <= cy; ++j) {
                for (int k = 0; k <= cz; ++k) {
                    Vec3 vec3 = new Vec3(transform.minV.f_82479_ + rect3d.f_82479_ / (double)cx * (double)i, transform.minV.f_82480_ + rect3d.f_82480_ / (double)cy * (double)j, transform.minV.f_82481_ + rect3d.f_82481_ / (double)cz * (double)k);
                    Vec3 spd = vec3.m_82546_(center);
                    double l = spd.m_82553_();
                    spd = spd.m_82541_();
                    vec3 = vec3.m_82546_(spd.m_82490_((double)0.4f)).m_82524_((float)(transform.rot.f_82481_ / 180.0 * Math.PI)).m_82496_((float)(transform.rot.f_82479_ / 180.0 * Math.PI)).m_82524_((float)(transform.rot.f_82480_ / 180.0 * Math.PI)).m_82549_(transform.offset).m_82520_(x, y, z);
                    double spdr = this.f_107223_.nextDouble(0.8f, 1.2f) / Math.exp(l * 0.5);
                    spd = spd.m_82490_(spdr).m_82524_((float)(transform.rot.f_82481_ / 180.0 * Math.PI)).m_82496_((float)(transform.rot.f_82479_ / 180.0 * Math.PI)).m_82524_((float)(transform.rot.f_82480_ / 180.0 * Math.PI));
                    level.m_7106_((ParticleOptions)Particles.SAO_DEATH_I.get(), vec3.f_82479_, vec3.f_82480_, vec3.f_82481_, spd.f_82479_, spd.f_82480_ * 0.5, spd.f_82481_);
                }
            }
        }
    }

    public void m_5989_() {
        if (this.f_107224_++ >= this.f_107225_) {
            this.m_107274_();
        }
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class Provider
    implements ParticleProvider<SimpleParticleType> {
        public Provider(SpriteSet spriteSet) {
        }

        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double _0, double _1, double _2, double _3, double _4, double _5) {
            SAODeathParticle particle = new SAODeathParticle(worldIn, _0, _1, _2, _3, 0.0, 0.0);
            return particle;
        }
    }
}


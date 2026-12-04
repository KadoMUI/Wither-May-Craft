/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.particle.NoRenderParticle
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.particle.ParticleProvider
 *  net.minecraft.client.particle.SpriteSet
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.dfdyz.epicacg.client.particle.GenshinImpact.YoimiyaSA;

import com.dfdyz.epicacg.utils.FireworkUtils;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class GsYoimiyaFirework
extends NoRenderParticle {
    private int fType = 0;

    public GsYoimiyaFirework(ClientLevel level, double x, double y, double z) {
        super(level, x, y, z);
        this.f_107226_ = 0.0f;
        this.m_172260_(0.0, 2.5, 0.0);
    }

    public GsYoimiyaFirework(ClientLevel level, double x, double y, double z, double dx, double dy, double dz) {
        super(level, x, y, z, dx, dy, dz);
        this.m_172260_(0.0, 2.5, 0.0);
        this.fType = (int)dy;
        this.f_107225_ = (int)dx;
    }

    public void m_5989_() {
        super.m_5989_();
    }

    public void m_107274_() {
        super.m_107274_();
        this.f_107208_.m_7228_(this.f_107212_, this.f_107213_, this.f_107214_, 5.0, 5.0, 5.0, FireworkUtils.GS_Yoimiya_SA[this.fType]);
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class Provider
    implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public Provider(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            GsYoimiyaFirework fw = new GsYoimiyaFirework(worldIn, x, y, z, xSpeed, ySpeed, zSpeed);
            return fw;
        }
    }
}


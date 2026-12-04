/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.particle.NoRenderParticle
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.particle.ParticleProvider
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.SimpleParticleType
 *  yesman.epicfight.particle.EpicFightParticles
 */
package reascer.wom.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import reascer.wom.particle.WOMParticles;
import yesman.epicfight.particle.EpicFightParticles;

public class SolarObscuridadPolvoraHitParticle
extends NoRenderParticle {
    public SolarObscuridadPolvoraHitParticle(ClientLevel world, double x, double y, double z, double width, double height, double _null) {
        super(world, x, y, z);
        this.f_107212_ = x + (this.f_107223_.m_188500_() - 0.5) * width;
        this.f_107213_ = y + (this.f_107223_.m_188500_() + height) * 0.5;
        this.f_107214_ = z + (this.f_107223_.m_188500_() - 0.5) * width;
        this.f_107208_.m_7106_((ParticleOptions)WOMParticles.SOLAR_OBSCURIDAD_POLVORA.get(), this.f_107212_, this.f_107213_, this.f_107214_, 0.0, 0.0, 0.0);
        double d = 0.2f;
        for (int i = 0; i < 6; ++i) {
            double particleMotionX = this.f_107223_.m_188500_() * d;
            double particleMotionZ = this.f_107223_.m_188500_() * (d *= this.f_107223_.m_188499_() ? 1.0 : -1.0);
            d *= this.f_107223_.m_188499_() ? 1.0 : -1.0;
            this.f_107208_.m_7106_((ParticleOptions)EpicFightParticles.BLOOD.get(), this.f_107212_, this.f_107213_, this.f_107214_, particleMotionX, 0.0, particleMotionZ);
        }
    }

    public static class Provider
    implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            SolarObscuridadPolvoraHitParticle particle = new SolarObscuridadPolvoraHitParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed);
            return particle;
        }
    }
}

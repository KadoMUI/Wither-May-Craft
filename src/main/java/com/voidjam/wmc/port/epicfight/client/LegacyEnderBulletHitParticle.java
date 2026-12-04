package com.voidjam.wmc.port.epicfight.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import com.voidjam.wmc.port.epicfight.LegacyParticles;

@OnlyIn(value=Dist.CLIENT)
public class LegacyEnderBulletHitParticle
extends NoRenderParticle {
    public LegacyEnderBulletHitParticle(ClientLevel world, double x, double y, double z, double width, double height, double _null) {
        super(world, x, y, z);
        this.x = x + (this.random.nextDouble() - 0.5) * width;
        this.y = y + (this.random.nextDouble() + height) * 0.5;
        this.z = z + (this.random.nextDouble() - 0.5) * width;
        this.level.addParticle((ParticleOptions)LegacyParticles.ENDERBLASTER_BULLET.get(), this.x, this.y, this.z, 0.0, 0.0, 0.0);
        double d = 0.2f;
        for (int i = 0; i < 20; ++i) {
            double particleMotionX = this.random.nextDouble() * d;
            double particleMotionY = this.random.nextDouble() * (d *= this.random.nextBoolean() ? 1.0 : -1.0);
            double particleMotionZ = this.random.nextDouble() * (d *= this.random.nextBoolean() ? 1.0 : -1.0);
            d *= this.random.nextBoolean() ? 1.0 : -1.0;
        }
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class Provider
    implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            LegacyEnderBulletHitParticle particle = new LegacyEnderBulletHitParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed);
            return particle;
        }
    }
}


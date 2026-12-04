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
import yesman.epicfight.particle.EpicFightParticles;

@OnlyIn(value=Dist.CLIENT)
public class OverbloodHitParticle
extends NoRenderParticle {
    public OverbloodHitParticle(ClientLevel world, double x, double y, double z, double width, double height, double _null) {
        super(world, x, y, z);
        this.x = x + (this.random.nextDouble() - 0.5) * width;
        this.y = y + (this.random.nextDouble() + height) * 0.5;
        this.z = z + (this.random.nextDouble() - 0.5) * width;
        this.level.addParticle((ParticleOptions)LegacyParticles.OVERBLOOD_CUT.get(), this.x, this.y, this.z, 0.0, 0.0, 0.0);
        double d = 0.2f;
        for (int i = 0; i < 6; ++i) {
            double particleMotionX = this.random.nextDouble() * d;
            double particleMotionZ = this.random.nextDouble() * (d *= this.random.nextBoolean() ? 1.0 : -1.0);
            d *= this.random.nextBoolean() ? 1.0 : -1.0;
            this.level.addParticle((ParticleOptions)EpicFightParticles.BLOOD.get(), this.x, this.y, this.z, particleMotionX, 0.0, particleMotionZ);
        }
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class Provider
    implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            OverbloodHitParticle particle = new OverbloodHitParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed);
            return particle;
        }
    }
}


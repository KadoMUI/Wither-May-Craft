package com.voidjam.wmc.port.epicfight.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import yesman.epicfight.client.particle.HitParticle;

public class SolarCutParticle
extends HitParticle {
    public SolarCutParticle(ClientLevel world, double x, double y, double z, SpriteSet animatedSprite) {
        super(world, x, y, z, animatedSprite);
        float angle;
        this.rCol = 1.0f;
        this.gCol = 1.0f;
        this.bCol = 1.0f;
        this.quadSize = 1.5f;
        this.lifetime = 8;
        this.setSpriteFromAge(animatedSprite);
        this.oRoll = angle = 0.0f;
        this.roll = angle;
    }

    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.age++ >= this.lifetime) {
            this.remove();
        } else {
            this.setSpriteFromAge(this.animatedSprite);
        }
    }

    public static class Provider
    implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public Provider(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            SolarCutParticle particle = new SolarCutParticle(worldIn, x, y, z, this.spriteSet);
            float rand = new java.util.Random().nextFloat();
            particle.roll = particle.oRoll = (float)Math.toRadians(-45.0f + (rand - 0.5f) * 45.0f + (xSpeed == 0.0 ? 0.0f : 180.0f));
            if (xSpeed == -90.0) particle.oRoll = particle.roll = (float)Math.toRadians(-135.0);
            if (xSpeed == 90.0) particle.oRoll = particle.roll = (float)Math.toRadians(45.0);
            return particle;
        }
    }
}

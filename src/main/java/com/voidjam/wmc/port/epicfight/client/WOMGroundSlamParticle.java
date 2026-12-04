package com.voidjam.wmc.port.epicfight.client;

import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.TerrainParticle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.world.level.block.FractureBlockState;

@OnlyIn(value=Dist.CLIENT)
public class WOMGroundSlamParticle
extends NoRenderParticle {
    protected WOMGroundSlamParticle(ClientLevel level, double x, double y, double z, double dx, double dy, double dz) {
        super(level, x, y, z, dx, dy, dz);
        BlockPos blockpos = BlockPos.containing(x, y, z);
        if (y < 0.0) {
            blockpos = BlockPos.containing(x, y -= 1.0, z);
        }
        BlockState blockstate = level.getBlockState(blockpos.below());
        Minecraft mc = Minecraft.getInstance();
        float floorY = (float)y;
        while (blockstate instanceof FractureBlockState) {
            float f = floorY;
            floorY = f - 1.0f;
            blockpos = BlockPos.containing(x, (double)f, z);
            blockstate = level.getBlockState(blockpos.below());
        }
        int i = 0;
        while ((double)i < dy) {
            OpenMatrix4f mat = OpenMatrix4f.createRotatorDeg((float)((float)Math.random() * 360.0f), (Vec3f)Vec3f.Y_AXIS);
            Vec3f positionVec = OpenMatrix4f.transform3v((OpenMatrix4f)mat, (Vec3f)Vec3f.Z_AXIS, null).scale((float)dx);
            Vec3f moveVec = OpenMatrix4f.transform3v((OpenMatrix4f)mat, (Vec3f)Vec3f.Z_AXIS, null).scale((float)dz);
            TerrainParticle blockParticle = new TerrainParticle(level, x + (double)positionVec.x, y, z + (double)positionVec.z, 0.0, 0.0, 0.0, blockstate, blockpos);
            blockParticle.setParticleSpeed(((double)moveVec.x + (Math.random() - 0.5)) * 0.3, Math.random() * 0.5, ((double)moveVec.z + (Math.random() - 0.5)) * 0.3);
            blockParticle.setLifetime(60 + new Random().nextInt(20));
            TerrainParticle blockParticle2 = new TerrainParticle(level, x + (double)positionVec.x, y, z + (double)positionVec.z, 0.0, 0.0, 0.0, blockstate, blockpos);
            blockParticle2.setParticleSpeed(((double)moveVec.x + (Math.random() - 0.5)) * 0.1, Math.random() * dz * 1.5, ((double)moveVec.z + (Math.random() - 0.5)) * 0.1);
            blockParticle2.setLifetime(60 + new Random().nextInt(20));
            Particle smokeParticle = mc.particleEngine.createParticle((ParticleOptions)ParticleTypes.CAMPFIRE_COSY_SMOKE, x + (double)positionVec.x * 0.5, y + dz * 1.5, z + (double)positionVec.z * 0.5, 0.0, 0.0, 0.0);
            smokeParticle.setParticleSpeed((double)moveVec.x * 0.08, (double)moveVec.y * Math.random() * 0.08, (double)moveVec.z * 0.08);
            smokeParticle.scale((float)(dz * 2.0));
            if (!blockstate.is(Blocks.WATER)) {
                mc.particleEngine.add((Particle)blockParticle);
                mc.particleEngine.add((Particle)blockParticle2);
                mc.particleEngine.add(smokeParticle);
            }
            ++i;
        }
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class Provider
    implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(SimpleParticleType typeIn, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new WOMGroundSlamParticle(level, x, y, z, xSpeed, ySpeed, zSpeed);
        }
    }
}


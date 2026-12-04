/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.particle.NoRenderParticle
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.particle.ParticleProvider
 *  net.minecraft.client.particle.TerrainParticle
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  yesman.epicfight.api.utils.math.OpenMatrix4f
 *  yesman.epicfight.api.utils.math.Vec3f
 *  yesman.epicfight.world.level.block.FractureBlockState
 */
package reascer.wom.client.particle;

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
        BlockPos blockpos = new BlockPos(x, y, z);
        if (y < 0.0) {
            blockpos = new BlockPos(x, y -= 1.0, z);
        }
        BlockState blockstate = level.m_8055_(blockpos.m_7495_());
        Minecraft mc = Minecraft.m_91087_();
        float floorY = (float)y;
        while (blockstate instanceof FractureBlockState) {
            float f = floorY;
            floorY = f - 1.0f;
            blockpos = new BlockPos(x, (double)f, z);
            blockstate = level.m_8055_(blockpos.m_7495_());
        }
        int i = 0;
        while ((double)i < dy) {
            OpenMatrix4f mat = OpenMatrix4f.createRotatorDeg((float)((float)Math.random() * 360.0f), (Vec3f)Vec3f.Y_AXIS);
            Vec3f positionVec = OpenMatrix4f.transform3v((OpenMatrix4f)mat, (Vec3f)Vec3f.Z_AXIS, null).scale((float)dx);
            Vec3f moveVec = OpenMatrix4f.transform3v((OpenMatrix4f)mat, (Vec3f)Vec3f.Z_AXIS, null).scale((float)dz);
            TerrainParticle blockParticle = new TerrainParticle(level, x + (double)positionVec.x, y, z + (double)positionVec.z, 0.0, 0.0, 0.0, blockstate, blockpos);
            blockParticle.m_172260_(((double)moveVec.x + (Math.random() - 0.5)) * 0.3, Math.random() * 0.5, ((double)moveVec.z + (Math.random() - 0.5)) * 0.3);
            blockParticle.m_107257_(60 + new Random().nextInt(20));
            TerrainParticle blockParticle2 = new TerrainParticle(level, x + (double)positionVec.x, y, z + (double)positionVec.z, 0.0, 0.0, 0.0, blockstate, blockpos);
            blockParticle2.m_172260_(((double)moveVec.x + (Math.random() - 0.5)) * 0.1, Math.random() * dz * 1.5, ((double)moveVec.z + (Math.random() - 0.5)) * 0.1);
            blockParticle2.m_107257_(60 + new Random().nextInt(20));
            Particle smokeParticle = mc.f_91061_.m_107370_((ParticleOptions)ParticleTypes.f_123777_, x + (double)positionVec.x * 0.5, y + dz * 1.5, z + (double)positionVec.z * 0.5, 0.0, 0.0, 0.0);
            smokeParticle.m_172260_((double)moveVec.x * 0.08, (double)moveVec.y * Math.random() * 0.08, (double)moveVec.z * 0.08);
            smokeParticle.m_6569_((float)(dz * 2.0));
            if (!blockstate.m_60713_(Blocks.f_49990_)) {
                mc.f_91061_.m_107344_((Particle)blockParticle);
                mc.f_91061_.m_107344_((Particle)blockParticle2);
                mc.f_91061_.m_107344_(smokeParticle);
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


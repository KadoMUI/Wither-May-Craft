package com.voidjam.occ.port.epicfight.client;

import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class LegacyACGBlackKnightParticle
extends SingleQuadParticle {
    protected final int maxframe;
    protected final ResourceLocation texture;

    protected LegacyACGBlackKnightParticle(ClientLevel level, double x, double y, double z, double xd, double yd, double zd, ResourceLocation texture) {
        super(level, x, y, z, xd, yd, zd);
        this.maxframe = (int)yd;
        this.texture = texture;
        this.setLifetime((int)zd);
    }

    protected float getU0() {
        return 0.0f;
    }

    protected float getU1() {
        return 0.0f;
    }

    protected float getV0() {
        return 0.0f;
    }

    protected float getV1() {
        return 0.0f;
    }

    public void tick() {
        if (this.age++ > this.lifetime) {
            this.remove();
        }
    }

    public ParticleRenderType getRenderType() {
        return LegacyACGRenderTypes.BLACK_KNIGHT;
    }

    public void render(VertexConsumer buffer, Camera camera, float pt) {
        LegacyACGRenderTypes.bindTexture(this.texture);
        Vec3 vec3 = camera.getPosition();
        float rt = ((float)this.age + pt) / (float)this.lifetime;
        float f = (float)(Mth.lerp((double)pt, (double)this.xo, (double)this.x) - vec3.x());
        float f1 = (float)(Mth.lerp((double)pt, (double)this.yo, (double)this.y) - vec3.y());
        float f2 = (float)(Mth.lerp((double)pt, (double)this.zo, (double)this.z) - vec3.z());
        Quaternionf quaternion = camera.rotation();
        Vector3f[] vertexes = new Vector3f[]{new Vector3f(-1.0f, -1.0f, 0.0f), new Vector3f(-1.0f, 1.0f, 0.0f), new Vector3f(1.0f, 1.0f, 0.0f), new Vector3f(1.0f, -1.0f, 0.0f)};
        float f4 = 0.8f;
        for (int i = 0; i < 4; ++i) {
            Vector3f vector3f = vertexes[i];
            vector3f.rotate(quaternion);
            vector3f.mul(f4);
            vector3f.add(f, f1, f2);
        }
        int t = Math.min(this.maxframe - 1, (int)Math.floor(rt * (float)this.maxframe));
        float per = 1.0f / (float)this.maxframe;
        float u0 = (float)t * per;
        float u1 = (float)(t + 1) * per;
        float v0 = 0.0f;
        float v1 = 1.0f;
        int light = this.getLightColor(pt);
        buffer.vertex((double)vertexes[0].x(), (double)vertexes[0].y(), (double)vertexes[0].z()).uv(u1, v1).color(this.rCol, this.gCol, this.bCol, this.alpha).uv2(light).endVertex();
        buffer.vertex((double)vertexes[1].x(), (double)vertexes[1].y(), (double)vertexes[1].z()).uv(u1, v0).color(this.rCol, this.gCol, this.bCol, this.alpha).uv2(light).endVertex();
        buffer.vertex((double)vertexes[2].x(), (double)vertexes[2].y(), (double)vertexes[2].z()).uv(u0, v0).color(this.rCol, this.gCol, this.bCol, this.alpha).uv2(light).endVertex();
        buffer.vertex((double)vertexes[3].x(), (double)vertexes[3].y(), (double)vertexes[3].z()).uv(u0, v1).color(this.rCol, this.gCol, this.bCol, this.alpha).uv2(light).endVertex();
    }

    public boolean shouldCull() {
        return false;
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class BlackKnightProvider
    implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new LegacyACGBlackKnightParticle(worldIn, x, y + 0.5, z, 0.0, 7.0, 10.0, LegacyACGRenderTypes.BLACK_KNIGHT_TEXTURE);
        }
    }

}

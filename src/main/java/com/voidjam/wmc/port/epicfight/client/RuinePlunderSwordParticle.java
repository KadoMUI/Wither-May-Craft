package com.voidjam.wmc.port.epicfight.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import yesman.epicfight.api.client.model.Meshes.MeshAccessor;
import yesman.epicfight.api.client.model.ClassicMesh;
import yesman.epicfight.api.asset.AssetAccessor;

import yesman.epicfight.client.particle.EpicFightParticleRenderTypes;
import yesman.epicfight.client.particle.TexturedCustomModelParticle;

@OnlyIn(value=Dist.CLIENT)
public class RuinePlunderSwordParticle
extends TexturedCustomModelParticle {
    public static final MeshAccessor<ClassicMesh> MESH = MeshAccessor.create("wmc", "particle/ruine_plunder_sword", loader -> loader.loadClassicMesh(ClassicMesh::new));
    private float yO;
    private float yB;

    public RuinePlunderSwordParticle(ClientLevel level, double x, double y, double z, double xd, double yd, double zd, AssetAccessor<ClassicMesh> particleMesh, ResourceLocation texture) {
        super(level, x, y - 5.0, z, xd, yd, zd, particleMesh, texture);
        this.lifetime = 50;
        this.hasPhysics = false;
        this.roll = (float)xd;
        this.pitch = (float)zd;
        this.yawO = this.yaw = this.random.nextFloat() * 90.0f;
        this.scale = 1.0f;
        this.yO = (float)y - 1.5f;
        this.yB = (float)y - 7.0f;
    }

    public ParticleRenderType getRenderType() {
        RenderSystem.enableDepthTest();
        return EpicFightParticleRenderTypes.PARTICLE_MODEL_NO_NORMAL;
    }

    public void tick() {
        super.tick();
        this.alpha = (float)(this.lifetime - this.age) / (float)this.lifetime;
        if (this.age < 10) {
            if ((float)this.y < this.yO) {
                this.yo = this.y;
                this.y += 2.0;
            } else {
                this.yo = this.y = (double)this.yO;
            }
        } else if ((float)this.y > this.yB) {
            this.yo = this.y;
            this.y -= 2.0;
        } else {
            this.yo = this.y = (double)this.yB;
        }
    }

    protected void setupPoseStack(PoseStack poseStack, Camera camera, float partialTicks) {
        poseStack.pushPose();
        float yaw = Mth.lerp((float)partialTicks, (float)this.yawO, (float)this.yaw);
        Vec3 vec3 = camera.getPosition();
        float x = (float)(Mth.lerp((double)partialTicks, (double)this.xo, (double)this.x) - vec3.x());
        float y = (float)(Mth.lerp((double)partialTicks, (double)this.yo, (double)this.y) - vec3.y());
        float z = (float)(Mth.lerp((double)partialTicks, (double)this.zo, (double)this.z) - vec3.z());
        float scale = (float)Mth.lerp((double)partialTicks, (double)this.scaleO, (double)this.scale);
        poseStack.translate((double)x, (double)y, (double)z);
        poseStack.mulPose(Axis.XP.rotationDegrees(this.pitch));
        poseStack.mulPose(Axis.YP.rotationDegrees(yaw));
        poseStack.mulPose(Axis.ZP.rotationDegrees(this.roll));
        poseStack.scale(scale, scale, scale);
    }

    public int getLightColor(float p_107086_) {
        int i = super.getLightColor(p_107086_);
        int k = i >> 16 & 0xFF;
        return 0xF0 | k << 16;
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class Provider
    implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(SimpleParticleType typeIn, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new RuinePlunderSwordParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, MESH, new ResourceLocation("wmc", "textures/particle/ruine_texture.png"));
        }
    }
}

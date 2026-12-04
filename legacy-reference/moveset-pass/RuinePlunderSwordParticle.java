/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.math.Vector3f
 *  net.minecraft.client.Camera
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.particle.ParticleProvider
 *  net.minecraft.client.particle.ParticleRenderType
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  reascer.wom.client.model.EFClientModels
 *  yesman.epicfight.api.client.model.Mesh$RawMesh
 *  yesman.epicfight.client.particle.EpicFightParticleRenderTypes
 *  yesman.epicfight.client.particle.TexturedCustomModelParticle
 */
package reascer.wom.client.particle;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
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
import reascer.wom.client.model.EFClientModels;
import yesman.epicfight.api.client.model.Mesh;
import yesman.epicfight.client.particle.EpicFightParticleRenderTypes;
import yesman.epicfight.client.particle.TexturedCustomModelParticle;

@OnlyIn(value=Dist.CLIENT)
public class RuinePlunderSwordParticle
extends TexturedCustomModelParticle {
    private float yO;
    private float yB;

    public RuinePlunderSwordParticle(ClientLevel level, double x, double y, double z, double xd, double yd, double zd, Mesh.RawMesh particleMesh, ResourceLocation texture) {
        super(level, x, y - 5.0, z, xd, yd, zd, particleMesh, texture);
        this.f_107225_ = 50;
        this.f_107219_ = false;
        this.f_107231_ = (float)xd;
        this.pitch = (float)zd;
        this.yawO = this.yaw = this.f_107223_.nextFloat() * 90.0f;
        this.scale = 1.0f;
        this.yO = (float)y - 1.5f;
        this.yB = (float)y - 7.0f;
    }

    public ParticleRenderType m_7556_() {
        RenderSystem.m_69482_();
        return EpicFightParticleRenderTypes.PARTICLE_MODEL_NO_NORMAL;
    }

    public void m_5989_() {
        super.m_5989_();
        this.f_107230_ = (float)(this.f_107225_ - this.f_107224_) / (float)this.f_107225_;
        if (this.f_107224_ < 10) {
            if ((float)this.f_107213_ < this.yO) {
                this.f_107210_ = this.f_107213_;
                this.f_107213_ += 2.0;
            } else {
                this.f_107210_ = this.f_107213_ = (double)this.yO;
            }
        } else if ((float)this.f_107213_ > this.yB) {
            this.f_107210_ = this.f_107213_;
            this.f_107213_ -= 2.0;
        } else {
            this.f_107210_ = this.f_107213_ = (double)this.yB;
        }
    }

    protected void setupPoseStack(PoseStack poseStack, Camera camera, float partialTicks) {
        float yaw = Mth.m_14179_((float)partialTicks, (float)this.yawO, (float)this.yaw);
        Vec3 vec3 = camera.m_90583_();
        float x = (float)(Mth.m_14139_((double)partialTicks, (double)this.f_107209_, (double)this.f_107212_) - vec3.m_7096_());
        float y = (float)(Mth.m_14139_((double)partialTicks, (double)this.f_107210_, (double)this.f_107213_) - vec3.m_7098_());
        float z = (float)(Mth.m_14139_((double)partialTicks, (double)this.f_107211_, (double)this.f_107214_) - vec3.m_7094_());
        float scale = (float)Mth.m_14139_((double)partialTicks, (double)this.scaleO, (double)this.scale);
        poseStack.m_85837_((double)x, (double)y, (double)z);
        poseStack.m_85845_(Vector3f.f_122223_.m_122240_(this.pitch));
        poseStack.m_85845_(Vector3f.f_122225_.m_122240_(yaw));
        poseStack.m_85845_(Vector3f.f_122227_.m_122240_(this.f_107231_));
        poseStack.m_85841_(scale, scale, scale);
    }

    public int m_6355_(float p_107086_) {
        int i = super.m_6355_(p_107086_);
        int k = i >> 16 & 0xFF;
        return 0xF0 | k << 16;
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class Provider
    implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(SimpleParticleType typeIn, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new RuinePlunderSwordParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, EFClientModels.RUINE_PLUNDER_SWORD, new ResourceLocation("wom", "textures/item/ruine_texture.png"));
        }
    }
}

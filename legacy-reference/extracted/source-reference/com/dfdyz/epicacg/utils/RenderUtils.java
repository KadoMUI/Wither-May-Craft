/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.mojang.math.Quaternion
 *  com.mojang.math.Vector3f
 *  net.minecraft.client.Camera
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.renderer.texture.AbstractTexture
 *  net.minecraft.client.renderer.texture.TextureManager
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  yesman.epicfight.api.utils.math.OpenMatrix4f
 *  yesman.epicfight.api.utils.math.Vec2f
 *  yesman.epicfight.api.utils.math.Vec3f
 */
package com.dfdyz.epicacg.utils;

import com.dfdyz.epicacg.EpicACG;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Quaternion;
import com.mojang.math.Vector3f;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec2f;
import yesman.epicfight.api.utils.math.Vec3f;

public class RenderUtils {
    public static final int DefaultLightColor = 0xF000F0;

    public static void GLSetTexture(ResourceLocation texture) {
        TextureManager texturemanager = Minecraft.m_91087_().m_91097_();
        AbstractTexture abstracttexture = texturemanager.m_118506_(texture);
        RenderSystem.m_69396_((int)abstracttexture.m_117963_());
        RenderSystem.m_69937_((int)3553, (int)10242, (int)33071);
        RenderSystem.m_69937_((int)3553, (int)10243, (int)33071);
        RenderSystem.m_157453_((int)0, (int)abstracttexture.m_117963_());
    }

    public static ResourceLocation GetTexture(String path) {
        return new ResourceLocation("epicacg", "textures/" + path + ".png");
    }

    @OnlyIn(value=Dist.CLIENT)
    public static void AddParticle(ClientLevel level, Particle particle) {
        try {
            Minecraft mc = Minecraft.m_91087_();
            Camera camera = mc.f_91063_.m_109153_();
            if (mc.f_91073_ != level) {
                EpicACG.LOGGER.info("[ParticleEngine]Different Level!");
            }
            if (camera.m_90593_() && mc.f_91061_ != null && camera.m_90583_().m_82531_(particle.f_107212_, particle.f_107213_, particle.f_107214_) < 1024.0) {
                mc.f_91061_.m_107344_(particle);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static void RenderQuadFaceOnCamera(VertexConsumer vertexConsumer, Camera camera, float posX, float posY, float posZ, float r, float g, float b, float a, float scale, float pt) {
        Vector3f[] avector3f = new Vector3f[]{new Vector3f(-1.0f, -1.0f, 0.0f), new Vector3f(-1.0f, 1.0f, 0.0f), new Vector3f(1.0f, 1.0f, 0.0f), new Vector3f(1.0f, -1.0f, 0.0f)};
        Vec3 camPos = camera.m_90583_();
        float x = (float)((double)posX - camPos.m_7096_());
        float y = (float)((double)posY - camPos.m_7098_());
        float z = (float)((double)posZ - camPos.m_7094_());
        Quaternion camRot = camera.m_90591_();
        for (int i = 0; i < 4; ++i) {
            Vector3f vector3f = avector3f[i];
            vector3f.m_122261_(scale);
            vector3f.m_122272_(0.0f, 0.0f, -0.2f);
            vector3f.m_122251_(camRot);
            vector3f.m_122272_(x, y, z);
        }
        int j = 0xF000F0;
        vertexConsumer.m_5483_((double)avector3f[0].m_122239_(), (double)avector3f[0].m_122260_(), (double)avector3f[0].m_122269_()).m_85950_(r, g, b, a).m_7421_(0.0f, 0.0f).m_85969_(j).m_5752_();
        vertexConsumer.m_5483_((double)avector3f[1].m_122239_(), (double)avector3f[1].m_122260_(), (double)avector3f[1].m_122269_()).m_85950_(r, g, b, a).m_7421_(0.0f, 1.0f).m_85969_(j).m_5752_();
        vertexConsumer.m_5483_((double)avector3f[2].m_122239_(), (double)avector3f[2].m_122260_(), (double)avector3f[2].m_122269_()).m_85950_(r, g, b, a).m_7421_(1.0f, 1.0f).m_85969_(j).m_5752_();
        vertexConsumer.m_5483_((double)avector3f[3].m_122239_(), (double)avector3f[3].m_122260_(), (double)avector3f[3].m_122269_()).m_85950_(r, g, b, a).m_7421_(1.0f, 0.0f).m_85969_(j).m_5752_();
    }

    public static void RenderQuadFaceOnCamera2(VertexConsumer vertexConsumer, Camera camera, float posX, float posY, float posZ, float r, float g, float b, float a, float scale) {
        Vector3f[] avector3f = new Vector3f[]{new Vector3f(-1.0f, -1.0f, 0.0f), new Vector3f(-1.0f, 1.0f, 0.0f), new Vector3f(1.0f, 1.0f, 0.0f), new Vector3f(1.0f, -1.0f, 0.0f)};
        Vec3 camPos = camera.m_90583_();
        float x = (float)((double)posX - camPos.m_7096_());
        float y = (float)((double)posY - camPos.m_7098_());
        float z = (float)((double)posZ - camPos.m_7094_());
        Quaternion camRot = camera.m_90591_();
        for (int i = 0; i < 4; ++i) {
            Vector3f vector3f = avector3f[i];
            vector3f.m_122261_(scale);
            vector3f.m_122272_(0.0f, 0.0f, -0.2f);
            vector3f.m_122251_(camRot);
            vector3f.m_122272_(x, y, z);
        }
        int j = 0xF000F0;
        vertexConsumer.m_5483_((double)avector3f[0].m_122239_(), (double)avector3f[0].m_122260_(), (double)avector3f[0].m_122269_()).m_7421_(0.0f, 0.0f).m_85950_(r, g, b, a).m_85969_(j).m_5752_();
        vertexConsumer.m_5483_((double)avector3f[1].m_122239_(), (double)avector3f[1].m_122260_(), (double)avector3f[1].m_122269_()).m_7421_(0.0f, 1.0f).m_85950_(r, g, b, a).m_85969_(j).m_5752_();
        vertexConsumer.m_5483_((double)avector3f[2].m_122239_(), (double)avector3f[2].m_122260_(), (double)avector3f[2].m_122269_()).m_7421_(1.0f, 1.0f).m_85950_(r, g, b, a).m_85969_(j).m_5752_();
        vertexConsumer.m_5483_((double)avector3f[3].m_122239_(), (double)avector3f[3].m_122260_(), (double)avector3f[3].m_122269_()).m_7421_(1.0f, 0.0f).m_85950_(r, g, b, a).m_85969_(j).m_5752_();
    }

    public static class Quad {
        private final Vec3f[] vertexs = new Vec3f[4];
        public final Vec2f[] uvs = new Vec2f[4];

        public Quad(float sizeX, float sizeY) {
            float x = sizeX / 2.0f;
            float z = -sizeY / 2.0f;
            this.vertexs[0] = new Vec3f(x, 0.0f, z);
            this.vertexs[1] = new Vec3f(-x, 0.0f, z);
            this.vertexs[2] = new Vec3f(-x, 0.0f, -z);
            this.vertexs[3] = new Vec3f(x, 0.0f, -z);
            this.uvs[0] = new Vec2f(1.0f, 1.0f);
            this.uvs[1] = new Vec2f(0.0f, 1.0f);
            this.uvs[2] = new Vec2f(0.0f, 0.0f);
            this.uvs[3] = new Vec2f(1.0f, 0.0f);
        }

        public Quad rotate(Vec3f rotAxis, float angle) {
            for (int i = 0; i < this.vertexs.length; ++i) {
                this.vertexs[i].rotate(angle, rotAxis);
            }
            return this;
        }

        public Quad move(float x, float y, float z) {
            for (int i = 0; i < this.vertexs.length; ++i) {
                this.vertexs[i] = this.vertexs[i].add(x, y, z);
            }
            return this;
        }

        public Vec3f GetVertex(int idx, OpenMatrix4f matrix4f) {
            return OpenMatrix4f.transform3v((OpenMatrix4f)matrix4f, (Vec3f)this.vertexs[idx], (Vec3f)new Vec3f());
        }

        public void PushVertex(VertexConsumer buffer, Vec3f camPos, OpenMatrix4f tf, float rCol, float gCol, float bCol, float alpha, int lightCol) {
            for (int i = 0; i < this.vertexs.length; ++i) {
                Vec3f pos = this.GetVertex(i, tf).sub(camPos);
                buffer.m_5483_((double)pos.x, (double)pos.y, (double)pos.z).m_85950_(rCol, gCol, bCol, alpha).m_7421_(this.uvs[i].x, this.uvs[i].y).m_85969_(lightCol).m_5752_();
            }
        }
    }
}


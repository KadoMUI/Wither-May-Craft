/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.reflect.TypeToken
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.mojang.math.Quaternion
 *  com.mojang.math.Vector3f
 *  net.minecraft.client.Camera
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.particle.ParticleRenderType
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.packs.resources.Resource
 *  net.minecraft.world.phys.Vec3
 */
package com.dfdyz.epicacg.client.particle.DMC;

import com.dfdyz.epicacg.client.particle.DMC.SpaceBrokenEndParticle;
import com.dfdyz.epicacg.client.render.EpicACGRenderType;
import com.dfdyz.epicacg.client.render.pipeline.PostEffectPipelines;
import com.dfdyz.epicacg.registry.MyModels;
import com.dfdyz.epicacg.utils.RenderUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Quaternion;
import com.mojang.math.Vector3f;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.world.phys.Vec3;

public class SpaceBrokenParticle
extends Particle {
    final int layer;
    float yaw;

    public SpaceBrokenParticle(ClientLevel level, double x, double y, double z, float yaw, int lifetime, int layer) {
        super(level, x, y, z);
        this.f_107219_ = false;
        this.f_107225_ = lifetime;
        this.layer = layer;
        this.yaw = yaw;
    }

    public void m_5989_() {
        if (this.f_107224_++ >= this.f_107225_) {
            this.m_107274_();
        }
    }

    public void m_5744_(VertexConsumer buffer, Camera camera, float pt) {
        if (!PostEffectPipelines.isActive()) {
            return;
        }
        if (this.layer == 0) {
            EpicACGRenderType.SpaceBroken1.callPipeline();
        } else {
            EpicACGRenderType.SpaceBroken2.callPipeline();
        }
        Vec3 vec3 = camera.m_90583_();
        float f = (float)(this.f_107212_ - vec3.m_7096_());
        float f1 = (float)(this.f_107213_ - vec3.m_7098_() + (double)(this.layer == 0 ? 0.2f : 0.4f));
        float f2 = (float)(this.f_107214_ - vec3.m_7094_());
        float u0 = 0.0f;
        float u1 = 1.0f;
        float v0 = 0.0f;
        float v1 = 1.0f;
        int light = 0xF000F0;
        float sss = this.layer == 0 ? 1.2f : 1.3f;
        Vector3f camNormal = camera.m_90596_().m_122281_();
        camNormal.m_122278_();
        float camYaw = camera.m_90590_() + (float)(this.layer == 0 ? 0 : 45);
        float camPitch = camera.m_90589_();
        camPitch = camPitch > 0.0f ? camPitch : -(camPitch /= 90.0f);
        Quaternion rot = Quaternion.m_175228_((float)(this.layer == 0 ? 0 : 120), (float)((float)((double)((this.yaw + 30.0f) / 180.0f) * Math.PI) + (float)(this.layer == 0 ? 0 : 75)), (float)0.0f);
        rot.m_80148_(this.layer == 0 ? Quaternion.f_80118_ : Quaternion.m_175225_((Vector3f)new Vector3f(45.0f, 90.0f, 45.0f)));
        for (int index = 0; index < MyModels.SpaceBrokenModel.Face.size(); ++index) {
            OBJ_JSON.Triangle triangle = MyModels.SpaceBrokenModel.Face.get(index);
            Vector3f vertex1 = MyModels.SpaceBrokenModel.Positions.get(triangle.x - 1).toBugJumpFormat();
            Vector3f vertex2 = MyModels.SpaceBrokenModel.Positions.get(triangle.y - 1).toBugJumpFormat();
            Vector3f vertex3 = MyModels.SpaceBrokenModel.Positions.get(triangle.z - 1).toBugJumpFormat();
            vertex1.m_122251_(rot);
            vertex1.m_122261_(sss);
            vertex2.m_122261_(sss);
            vertex3.m_122261_(sss);
            vertex1.m_122272_(f, f1, f2);
            vertex2.m_122272_(f, f1, f2);
            vertex3.m_122272_(f, f1, f2);
            Vector3f col_normal = triangle.Normal.toBugJumpFormat();
            col_normal.m_122251_(rot);
            col_normal.m_122278_();
            float offset = Math.abs(camNormal.m_122276_(col_normal));
            float ya = (camYaw % 360.0f + 360.0f + 180.0f * offset) % 360.0f / 360.0f;
            ya = (double)ya < 0.5 ? ya * 2.0f : -ya * 2.0f + 2.0f;
            buffer.m_5483_((double)vertex1.m_122239_(), (double)vertex1.m_122260_(), (double)vertex1.m_122269_()).m_85950_(offset, ya, camPitch, 1.0f).m_7421_(u1, v0).m_85969_(light).m_5752_();
            buffer.m_5483_((double)vertex2.m_122239_(), (double)vertex2.m_122260_(), (double)vertex2.m_122269_()).m_85950_(offset, ya, camPitch, 1.0f).m_7421_(u0, v0).m_85969_(light).m_5752_();
            buffer.m_5483_((double)vertex3.m_122239_(), (double)vertex3.m_122260_(), (double)vertex3.m_122269_()).m_85950_(offset, ya, camPitch, 1.0f).m_7421_(u0, v1).m_85969_(light).m_5752_();
        }
    }

    public boolean shouldCull() {
        return false;
    }

    public ParticleRenderType m_7556_() {
        return this.layer == 0 ? EpicACGRenderType.SpaceBroken1 : EpicACGRenderType.SpaceBroken2;
    }

    public void m_107274_() {
        super.m_107274_();
        float lastAng = this.f_107223_.nextFloat(360.0f);
        for (int i = 0; i < 12; ++i) {
            lastAng = this.f_107223_.nextFloat(120.0f + lastAng - 45.0f, 120.0f + lastAng + 45.0f);
            float r = this.f_107223_.nextFloat(5.0f);
            double sx = Math.sin((double)(lastAng / 180.0f) * Math.PI) * (double)r;
            double sy = this.f_107223_.nextFloat(1.0f, 6.0f);
            double sz = Math.cos((double)(lastAng / 180.0f) * Math.PI) * (double)r;
            SpaceBrokenEndParticle spaceBrokenEndParticle = new SpaceBrokenEndParticle(Minecraft.m_91087_().f_91073_, sx + this.f_107212_, sy + this.f_107213_ + 1.0, sz + this.f_107214_, 30);
            RenderUtils.AddParticle(Minecraft.m_91087_().f_91073_, spaceBrokenEndParticle);
        }
    }

    public static class OBJ_JSON {
        public List<vec3f> Positions = new ArrayList<vec3f>();
        public List<Triangle> Face = new ArrayList<Triangle>();

        public static OBJ_JSON loadFromJson(ResourceLocation location) {
            OBJ_JSON obj;
            try {
                int c;
                Object str = "";
                Resource resource = Minecraft.m_91087_().m_91098_().m_142591_(location);
                InputStreamReader isr = new InputStreamReader(resource.m_6679_(), StandardCharsets.UTF_8);
                while ((c = isr.read()) != -1) {
                    str = (String)str + (char)c;
                }
                Gson gson = new Gson();
                obj = (OBJ_JSON)gson.fromJson((String)str, new TypeToken<OBJ_JSON>(){}.getType());
                for (int i = 0; i < obj.Face.size(); ++i) {
                    obj.Face.get(i).UpdateNormal(obj.Positions);
                }
            }
            catch (IOException e) {
                throw new RuntimeException(e);
            }
            return obj;
        }

        public static class Triangle {
            public int x;
            public int y;
            public int z;
            public vec3f Normal;

            public void UpdateNormal(List<vec3f> pos) {
                Vector3f p1 = pos.get(this.x - 1).toBugJumpFormat();
                Vector3f p2 = pos.get(this.y - 1).toBugJumpFormat();
                Vector3f p3 = pos.get(this.z - 1).toBugJumpFormat();
                p1.m_122267_(p2);
                p1.m_122278_();
                p2.m_122267_(p3);
                p2.m_122278_();
                p1.m_122279_(p2);
                p1.m_122278_();
                this.Normal = new vec3f(p1.m_122239_(), p2.m_122260_(), p3.m_122269_());
            }
        }

        public static class vec3f {
            public float x;
            public float y;
            public float z;

            public vec3f(float x, float y, float z) {
                this.x = x;
                this.y = y;
                this.z = z;
            }

            public Vector3f toBugJumpFormat() {
                return new Vector3f(this.x, this.y, this.z);
            }
        }
    }
}


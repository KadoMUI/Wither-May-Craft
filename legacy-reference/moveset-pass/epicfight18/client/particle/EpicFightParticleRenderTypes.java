/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.GlStateManager$DestFactor
 *  com.mojang.blaze3d.platform.GlStateManager$SourceFactor
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  com.mojang.blaze3d.vertex.Tesselator
 *  com.mojang.blaze3d.vertex.VertexFormat$Mode
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.ParticleRenderType
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.client.renderer.texture.TextureAtlas
 *  net.minecraft.client.renderer.texture.TextureManager
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package yesman.epicfight.client.particle;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class EpicFightParticleRenderTypes {
    public static final ParticleRenderType BLEND_LIGHTMAP_PARTICLE = new ParticleRenderType(){

        public void m_6505_(BufferBuilder bufferBuilder, TextureManager textureManager) {
            RenderSystem.m_69478_();
            RenderSystem.m_69405_((int)770, (int)771);
            RenderSystem.m_69458_((boolean)false);
            RenderSystem.m_157427_(GameRenderer::m_172829_);
            RenderSystem.m_157456_((int)0, (ResourceLocation)TextureAtlas.f_118260_);
            bufferBuilder.m_166779_(VertexFormat.Mode.QUADS, DefaultVertexFormat.f_85813_);
        }

        public void m_6294_(Tesselator tesselator) {
            tesselator.m_85914_();
        }

        public String toString() {
            return "BLEND_LIGHTMAP_PARTICLE";
        }
    };
    public static final ParticleRenderType PARTICLE_MODEL_NO_NORMAL = new ParticleRenderType(){

        public void m_6505_(BufferBuilder bufferBuilder, TextureManager textureManager) {
            RenderSystem.m_69464_();
            RenderSystem.m_69408_((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            RenderSystem.m_69478_();
            RenderSystem.m_69458_((boolean)true);
            RenderSystem.m_157427_(GameRenderer::m_172835_);
            Minecraft mc = Minecraft.m_91087_();
            mc.f_91063_.m_109155_().m_118087_();
            bufferBuilder.m_166779_(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.f_85820_);
        }

        public void m_6294_(Tesselator tesselator) {
            tesselator.m_85915_().m_166771_(0.0f, 0.0f, 0.0f);
            tesselator.m_85914_();
            Minecraft mc = Minecraft.m_91087_();
            mc.f_91063_.m_109155_().m_118098_();
        }

        public String toString() {
            return "PARTICLE_MODEL_NO_NORMAL";
        }
    };
    public static final ParticleRenderType LIGHTNING = new ParticleRenderType(){

        public void m_6505_(BufferBuilder bufferBuilder, TextureManager textureManager) {
            RenderSystem.m_69478_();
            RenderSystem.m_69464_();
            RenderSystem.m_69408_((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE);
            RenderSystem.m_69444_((boolean)true, (boolean)true, (boolean)true, (boolean)true);
            RenderSystem.m_69458_((boolean)false);
            RenderSystem.m_157427_(GameRenderer::m_172753_);
            bufferBuilder.m_166779_(VertexFormat.Mode.QUADS, DefaultVertexFormat.f_85815_);
        }

        public void m_6294_(Tesselator tesselator) {
            tesselator.m_85914_();
            RenderSystem.m_69458_((boolean)true);
            RenderSystem.m_69461_();
            RenderSystem.m_69453_();
            RenderSystem.m_69481_();
        }

        public String toString() {
            return "LIGHTING";
        }
    };
    public static final ParticleRenderType TRAIL = new ParticleRenderType(){

        public void m_6505_(BufferBuilder bufferBuilder, TextureManager textureManager) {
            RenderSystem.m_69478_();
            RenderSystem.m_69464_();
            Minecraft.m_91087_().f_91063_.m_109154_().m_109896_();
            RenderSystem.m_69408_((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            RenderSystem.m_69482_();
            RenderSystem.m_69458_((boolean)true);
            RenderSystem.m_157427_(GameRenderer::m_172829_);
            bufferBuilder.m_166779_(VertexFormat.Mode.QUADS, DefaultVertexFormat.f_85813_);
        }

        public void m_6294_(Tesselator tesselator) {
            tesselator.m_85915_().m_166771_(0.0f, 0.0f, 0.0f);
            tesselator.m_85914_();
            RenderSystem.m_69461_();
            RenderSystem.m_69453_();
            RenderSystem.m_69481_();
        }

        public String toString() {
            return "EPICFIGHT:TRAIL";
        }
    };
    public static final ParticleRenderType TRANSLUCENT_GLOWING = new ParticleRenderType(){

        public void m_6505_(BufferBuilder bufferBuilder, TextureManager textureManager) {
            RenderSystem.m_69478_();
            RenderSystem.m_69464_();
            RenderSystem.m_69408_((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            RenderSystem.m_69482_();
            RenderSystem.m_69458_((boolean)true);
            RenderSystem.m_157427_(GameRenderer::m_172811_);
            RenderSystem.m_69472_();
            bufferBuilder.m_166779_(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.f_85815_);
        }

        public void m_6294_(Tesselator tesselator) {
            tesselator.m_85915_().m_166771_(0.0f, 0.0f, 0.0f);
            tesselator.m_85914_();
            RenderSystem.m_69493_();
            RenderSystem.m_69461_();
            RenderSystem.m_69453_();
            RenderSystem.m_69481_();
        }

        public String toString() {
            return "EPICFIGHT:TRANSLUCENT_GLOWING";
        }
    };
    public static final ParticleRenderType TRANSLUCENT = new ParticleRenderType(){

        public void m_6505_(BufferBuilder bufferBuilder, TextureManager textureManager) {
            RenderSystem.m_69478_();
            RenderSystem.m_69464_();
            RenderSystem.m_69408_((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            RenderSystem.m_69482_();
            RenderSystem.m_157427_(GameRenderer::m_172832_);
            RenderSystem.m_69472_();
            bufferBuilder.m_166779_(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.f_85816_);
        }

        public void m_6294_(Tesselator tesselator) {
            tesselator.m_85915_().m_166771_(0.0f, 0.0f, 0.0f);
            tesselator.m_85914_();
            RenderSystem.m_69493_();
            RenderSystem.m_69461_();
            RenderSystem.m_69453_();
            RenderSystem.m_69481_();
        }

        public String toString() {
            return "EPICFIGHT:TRANSLUCENT";
        }
    };
}

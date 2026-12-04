/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  com.mojang.blaze3d.vertex.BufferUploader
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  com.mojang.blaze3d.vertex.Tesselator
 *  com.mojang.blaze3d.vertex.VertexFormat$Mode
 *  com.mojang.math.Matrix4f
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.EffectInstance
 *  net.minecraft.server.packs.resources.ResourceManager
 */
package com.dfdyz.epicacg.client.shaderpasses;

import com.dfdyz.epicacg.client.shaderpasses.PostPassBase;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Matrix4f;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.EffectInstance;
import net.minecraft.server.packs.resources.ResourceManager;

public class Blur
extends PostPassBase {
    public Blur(ResourceManager rsmgr) throws IOException {
        super(new EffectInstance(rsmgr, "epicacg:blur"));
    }

    public void process(RenderTarget inTarget, RenderTarget outTarget, float blurDirX, float blurDirY, int radius) {
        inTarget.m_83970_();
        RenderSystem.m_69949_((int)0, (int)0, (int)outTarget.f_83915_, (int)outTarget.f_83916_);
        this.effect.m_108954_("DiffuseSampler", () -> ((RenderTarget)inTarget).m_83975_());
        Matrix4f shaderOrthoMatrix = Matrix4f.m_162203_((float)0.0f, (float)outTarget.f_83915_, (float)outTarget.f_83916_, (float)0.0f, (float)0.1f, (float)1000.0f);
        this.effect.m_108960_("ProjMat").m_5679_(shaderOrthoMatrix);
        this.effect.m_108960_("OutSize").m_7971_((float)outTarget.f_83915_, (float)outTarget.f_83916_);
        this.effect.m_108960_("BlurDir").m_7971_(blurDirX, blurDirY);
        this.effect.m_108960_("Radius").m_142617_(radius);
        this.effect.m_108966_();
        outTarget.m_83954_(Minecraft.f_91002_);
        outTarget.m_83947_(false);
        RenderSystem.m_69456_((int)519);
        BufferBuilder bufferbuilder = Tesselator.m_85913_().m_85915_();
        bufferbuilder.m_166779_(VertexFormat.Mode.QUADS, DefaultVertexFormat.f_85814_);
        bufferbuilder.m_5483_(0.0, 0.0, 700.0).m_5752_();
        bufferbuilder.m_5483_((double)inTarget.f_83915_, 0.0, 700.0).m_5752_();
        bufferbuilder.m_5483_((double)inTarget.f_83915_, (double)inTarget.f_83916_, 700.0).m_5752_();
        bufferbuilder.m_5483_(0.0, (double)inTarget.f_83916_, 700.0).m_5752_();
        bufferbuilder.m_85721_();
        BufferUploader.m_166847_((BufferBuilder)bufferbuilder);
        RenderSystem.m_69456_((int)515);
        this.effect.m_108965_();
        outTarget.m_83970_();
        inTarget.m_83963_();
    }
}


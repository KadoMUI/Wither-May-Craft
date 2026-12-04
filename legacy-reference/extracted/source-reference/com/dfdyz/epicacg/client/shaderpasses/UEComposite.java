/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.math.Matrix4f
 *  net.minecraft.server.packs.resources.ResourceManager
 */
package com.dfdyz.epicacg.client.shaderpasses;

import com.dfdyz.epicacg.client.shaderpasses.PostPassBase;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.math.Matrix4f;
import java.io.IOException;
import net.minecraft.server.packs.resources.ResourceManager;

public class UEComposite
extends PostPassBase {
    public UEComposite(String resourceLocation, ResourceManager resmgr) throws IOException {
        super(resourceLocation, resmgr);
    }

    public void process(RenderTarget inTarget, RenderTarget outTarget, RenderTarget blur1, RenderTarget blur2, RenderTarget blur3, RenderTarget blur4) {
        this.prevProcess(inTarget, outTarget);
        inTarget.m_83970_();
        RenderSystem.m_69949_((int)0, (int)0, (int)outTarget.f_83915_, (int)outTarget.f_83916_);
        this.effect.m_108954_("DiffuseSampler", () -> ((RenderTarget)inTarget).m_83975_());
        Matrix4f shaderOrthoMatrix = Matrix4f.m_162203_((float)0.0f, (float)outTarget.f_83915_, (float)outTarget.f_83916_, (float)0.0f, (float)0.1f, (float)1000.0f);
        this.effect.m_108960_("ProjMat").m_5679_(shaderOrthoMatrix);
        this.effect.m_108960_("OutSize").m_7971_((float)outTarget.f_83915_, (float)outTarget.f_83916_);
        this.effect.m_108954_("BlurTexture1", () -> ((RenderTarget)blur1).m_83975_());
        this.effect.m_108954_("BlurTexture2", () -> ((RenderTarget)blur2).m_83975_());
        this.effect.m_108954_("BlurTexture3", () -> ((RenderTarget)blur3).m_83975_());
        this.effect.m_108954_("BlurTexture4", () -> ((RenderTarget)blur4).m_83975_());
        this.effect.m_108966_();
        this.pushVertex(inTarget, outTarget);
        this.effect.m_108965_();
        outTarget.m_83970_();
        inTarget.m_83963_();
    }
}


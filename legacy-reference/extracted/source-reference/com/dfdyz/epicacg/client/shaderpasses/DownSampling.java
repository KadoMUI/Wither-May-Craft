/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.math.Matrix4f
 *  net.minecraft.client.renderer.EffectInstance
 *  net.minecraft.server.packs.resources.ResourceManager
 */
package com.dfdyz.epicacg.client.shaderpasses;

import com.dfdyz.epicacg.client.shaderpasses.PostPassBase;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.math.Matrix4f;
import java.io.IOException;
import java.util.function.Consumer;
import net.minecraft.client.renderer.EffectInstance;
import net.minecraft.server.packs.resources.ResourceManager;

public class DownSampling
extends PostPassBase {
    public DownSampling(EffectInstance effect) {
        super(effect);
    }

    public DownSampling(String resourceLocation, ResourceManager resmgr) throws IOException {
        super(resourceLocation, resmgr);
    }

    @Override
    public void process(RenderTarget inTarget, RenderTarget outTarget, Consumer<EffectInstance> uniformConsumer) {
        this.prevProcess(inTarget, outTarget);
        inTarget.m_83970_();
        RenderSystem.m_69949_((int)0, (int)0, (int)outTarget.f_83915_, (int)outTarget.f_83916_);
        this.effect.m_108954_("DiffuseSampler", () -> ((RenderTarget)inTarget).m_83975_());
        Matrix4f shaderOrthoMatrix = Matrix4f.m_162203_((float)0.0f, (float)outTarget.f_83915_, (float)outTarget.f_83916_, (float)0.0f, (float)0.1f, (float)1000.0f);
        this.effect.m_108960_("ProjMat").m_5679_(shaderOrthoMatrix);
        this.effect.m_108960_("OutSize").m_7971_((float)outTarget.f_83915_, (float)outTarget.f_83916_);
        this.effect.m_108960_("InSize").m_7971_((float)inTarget.f_83915_, (float)inTarget.f_83916_);
        if (uniformConsumer != null) {
            uniformConsumer.accept(this.effect);
        }
        this.effect.m_108966_();
        this.pushVertex(inTarget, outTarget);
        this.effect.m_108965_();
        outTarget.m_83970_();
        inTarget.m_83963_();
    }
}


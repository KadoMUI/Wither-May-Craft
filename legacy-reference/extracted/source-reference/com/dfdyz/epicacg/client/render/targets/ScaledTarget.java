/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.systems.RenderSystem
 */
package com.dfdyz.epicacg.client.render.targets;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;

public class ScaledTarget
extends RenderTarget {
    float scaleW;
    float scaleH;

    public ScaledTarget(float scaleW, float scaleH, int W, int H, boolean useDepth, boolean pClearError) {
        super(useDepth);
        this.scaleW = scaleW;
        this.scaleH = scaleH;
        RenderSystem.m_187555_();
        this.m_83941_(W, H, pClearError);
    }

    public void m_83941_(int pWidth, int pHeight, boolean pClearError) {
        super.m_83941_((int)((float)pWidth * this.scaleW), (int)((float)pHeight * this.scaleH), pClearError);
    }
}


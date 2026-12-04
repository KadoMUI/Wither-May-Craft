/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  net.minecraft.client.Minecraft
 *  net.minecraft.resources.ResourceLocation
 */
package com.dfdyz.epicacg.client.render.targets;

import com.dfdyz.epicacg.client.render.pipeline.PostParticleRenderType;
import com.dfdyz.epicacg.utils.Function.ScreenResizeEventHandler;
import com.google.common.collect.Maps;
import com.mojang.blaze3d.pipeline.RenderTarget;
import java.util.HashMap;
import java.util.Stack;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;

public class TargetManager {
    private static final Stack<RenderTarget> freeTargets = new Stack();
    private static final HashMap<ResourceLocation, RenderTarget> busyTarget = Maps.newHashMap();
    public static ScreenResizeEventHandler OnResize = (w, h) -> {};
    private static int lastW;
    private static int lastH;

    public static RenderTarget getTarget(ResourceLocation handle) {
        if (busyTarget.containsKey(handle)) {
            return busyTarget.get(handle);
        }
        RenderTarget rt = TargetManager.getTargetRaw();
        busyTarget.put(handle, rt);
        return rt;
    }

    public static void ReleaseAll() {
        RenderTarget main = Minecraft.m_91087_().m_91385_();
        boolean shouldResize = lastW != main.f_83915_ || lastH != main.f_83916_;
        busyTarget.forEach((k, v) -> freeTargets.push((RenderTarget)v));
        if (shouldResize) {
            freeTargets.forEach(v -> v.m_83941_(main.f_83915_, main.f_83916_, Minecraft.f_91002_));
        }
        lastW = main.f_83915_;
        lastH = main.f_83916_;
        OnResize.consume(main.f_83915_, main.f_83916_);
        busyTarget.clear();
    }

    public static void ReleaseTarget(ResourceLocation handle) {
        if (busyTarget.containsKey(handle)) {
            freeTargets.add(busyTarget.remove(handle));
        }
    }

    private static RenderTarget getTargetRaw() {
        RenderTarget rt = freeTargets.isEmpty() ? PostParticleRenderType.createTempTarget(Minecraft.m_91087_().m_91385_()) : freeTargets.pop();
        return rt;
    }
}


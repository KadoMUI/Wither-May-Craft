/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.server.packs.resources.ResourceManager
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.client.event.RegisterShadersEvent
 */
package com.dfdyz.epicacg.registry;

import com.dfdyz.epicacg.client.shaderpasses.Blur;
import com.dfdyz.epicacg.client.shaderpasses.ColorDispersion;
import com.dfdyz.epicacg.client.shaderpasses.DepthCull;
import com.dfdyz.epicacg.client.shaderpasses.DownSampling;
import com.dfdyz.epicacg.client.shaderpasses.PostPassBase;
import com.dfdyz.epicacg.client.shaderpasses.SpaceBroken;
import com.dfdyz.epicacg.client.shaderpasses.UEComposite;
import com.dfdyz.epicacg.client.shaderpasses.UnityComposite;
import com.dfdyz.epicacg.client.shaderpasses.UpSampling;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RegisterShadersEvent;

@OnlyIn(value=Dist.CLIENT)
public class PostEffects {
    public static PostPassBase blit;
    public static Blur blur;
    public static PostPassBase composite;
    public static SpaceBroken space_broken;
    public static DepthCull depth_cull;
    public static DownSampling downSampler;
    public static UpSampling upSampler;
    public static UnityComposite unity_composite;
    public static UEComposite ue_composite;
    public static ColorDispersion color_dispersion;

    public static void register(RegisterShadersEvent event) {
        try {
            System.out.println("Load Shader");
            ResourceManager rm = Minecraft.m_91087_().m_91098_();
            composite = new PostPassBase("epicacg:composite", rm);
            blit = new PostPassBase("epicacg:blit", rm);
            downSampler = new DownSampling("epicacg:down_sampling", rm);
            upSampler = new UpSampling("epicacg:up_sampling", rm);
            unity_composite = new UnityComposite("epicacg:unity_composite", rm);
            ue_composite = new UEComposite("epicacg:ue_composite", rm);
            space_broken = new SpaceBroken("epicacg:space_broken", rm);
            depth_cull = new DepthCull("epicacg:depth_cull", rm);
            color_dispersion = new ColorDispersion("epicacg:color_dispersion", rm);
            blur = new Blur(rm);
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}


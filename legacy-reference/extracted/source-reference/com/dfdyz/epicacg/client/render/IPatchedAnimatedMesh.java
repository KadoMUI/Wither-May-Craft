/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  yesman.epicfight.api.utils.math.OpenMatrix4f
 */
package com.dfdyz.epicacg.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import yesman.epicfight.api.utils.math.OpenMatrix4f;

public interface IPatchedAnimatedMesh {
    public void drawWithPoseNoTexture2(PoseStack var1, VertexConsumer var2, int var3, float var4, float var5, float var6, float var7, int var8, OpenMatrix4f[] var9);
}


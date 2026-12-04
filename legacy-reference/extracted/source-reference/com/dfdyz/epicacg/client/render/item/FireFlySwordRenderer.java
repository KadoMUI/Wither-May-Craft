/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.ItemBlockRenderTypes
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.block.model.ItemTransforms$TransformType
 *  net.minecraft.client.renderer.entity.ItemRenderer
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.server.packs.resources.ResourceManager
 *  net.minecraft.world.item.ItemStack
 *  org.jetbrains.annotations.NotNull
 */
package com.dfdyz.epicacg.client.render.item;

import com.dfdyz.epicacg.client.render.item.MyISTER;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class FireFlySwordRenderer
extends MyISTER {
    public static final FireFlySwordRenderer INSTANCE = new FireFlySwordRenderer();
    public static BakedModel layer0;
    public static BakedModel layer1;

    @Override
    public void m_6213_(@NotNull ResourceManager resourceManager) {
    }

    @Override
    public void m_108829_(@NotNull ItemStack stack, @NotNull ItemTransforms.TransformType transformType, @NotNull PoseStack matrix, @NotNull MultiBufferSource buffer, int light, int overlayLight) {
        ItemRenderer itemRenderer = Minecraft.m_91087_().m_91291_();
        boolean cull = true;
        RenderType rendertype = ItemBlockRenderTypes.m_109279_((ItemStack)stack, (boolean)cull);
        VertexConsumer vertexconsumer = cull ? ItemRenderer.m_115222_((MultiBufferSource)buffer, (RenderType)rendertype, (boolean)true, (boolean)stack.m_41790_()) : ItemRenderer.m_115211_((MultiBufferSource)buffer, (RenderType)rendertype, (boolean)true, (boolean)stack.m_41790_());
        matrix.m_85836_();
        if (layer0 != null && layer1 != null) {
            itemRenderer.m_115189_(layer0, stack, light, overlayLight, matrix, vertexconsumer);
            if (transformType.m_111841_()) {
                itemRenderer.m_115189_(layer1, stack, 0xF000F0, 0xF000F0, matrix, vertexconsumer);
            } else {
                itemRenderer.m_115189_(layer1, stack, 0xF000F0, overlayLight, matrix, vertexconsumer);
            }
        }
        matrix.m_85849_();
    }
}


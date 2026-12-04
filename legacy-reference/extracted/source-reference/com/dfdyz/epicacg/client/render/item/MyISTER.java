/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  javax.annotation.Nonnull
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.geom.EntityModelSet
 *  net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.block.model.ItemTransforms$TransformType
 *  net.minecraft.server.packs.resources.ResourceManager
 *  net.minecraft.world.item.ItemStack
 */
package com.dfdyz.epicacg.client.render.item;

import com.mojang.blaze3d.vertex.PoseStack;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.ItemStack;

public abstract class MyISTER
extends BlockEntityWithoutLevelRenderer {
    public MyISTER() {
        super(Minecraft.m_91087_().m_167982_(), Minecraft.m_91087_().m_167973_());
    }

    protected EntityModelSet getEntityModels() {
        return Minecraft.m_91087_().m_167973_();
    }

    public abstract void m_6213_(@Nonnull ResourceManager var1);

    public abstract void m_108829_(@Nonnull ItemStack var1, @Nonnull ItemTransforms.TransformType var2, @Nonnull PoseStack var3, @Nonnull MultiBufferSource var4, int var5, int var6);

    protected final void renderByItemDefault(@Nonnull ItemStack stack, @Nonnull ItemTransforms.TransformType transformType, @Nonnull PoseStack matrix, @Nonnull MultiBufferSource renderer, int light, int overlayLight) {
        super.m_108829_(stack, transformType, matrix, renderer, light, overlayLight);
    }
}


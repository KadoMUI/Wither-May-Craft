/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.renderer.block.model.ItemOverrides
 *  net.minecraft.client.renderer.block.model.ItemTransforms$TransformType
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraftforge.client.model.data.IModelData
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.dfdyz.epicacg.client.model.item;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Random;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.data.IModelData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BakedModelWithISTER
implements BakedModel {
    private final BakedModel parent;

    public BakedModelWithISTER(BakedModel parent) {
        this.parent = parent;
    }

    public List<BakedQuad> m_6840_(@Nullable BlockState state, @Nullable Direction direction, Random random) {
        return this.parent.m_6840_(state, direction, random);
    }

    @NotNull
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @NotNull Random rand, @NotNull IModelData extraData) {
        return this.parent.getQuads(state, side, rand, extraData);
    }

    public boolean m_7541_() {
        return this.parent.m_7541_();
    }

    public boolean m_7539_() {
        return this.parent.m_7539_();
    }

    public boolean m_7547_() {
        return this.parent.m_7547_();
    }

    public boolean m_7521_() {
        return true;
    }

    public TextureAtlasSprite m_6160_() {
        return this.parent.m_6160_();
    }

    public TextureAtlasSprite getParticleIcon(@NotNull IModelData data) {
        return this.parent.getParticleIcon(data);
    }

    public ItemOverrides m_7343_() {
        return this.parent.m_7343_();
    }

    public BakedModel handlePerspective(ItemTransforms.TransformType cameraTransformType, PoseStack poseStack) {
        this.parent.handlePerspective(cameraTransformType, poseStack);
        return this;
    }

    public boolean doesHandlePerspectives() {
        return false;
    }
}


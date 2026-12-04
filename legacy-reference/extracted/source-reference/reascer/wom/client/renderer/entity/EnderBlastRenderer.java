/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.mojang.math.Vector3f
 *  net.minecraft.client.model.Model
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.entity.EntityRenderer
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.client.renderer.texture.OverlayTexture
 *  net.minecraft.core.BlockPos
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package reascer.wom.client.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Vector3f;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import reascer.wom.client.model.EnderBlastModel;
import reascer.wom.world.entity.projectile.EnderBullet;

@OnlyIn(value=Dist.CLIENT)
public class EnderBlastRenderer
extends EntityRenderer<EnderBullet> {
    private final ResourceLocation TEXTURE_LOCATION = new ResourceLocation("wom", "textures/item/ruine_texture.png");
    private final Model model = new EnderBlastModel(RenderType::m_110473_);

    public EnderBlastRenderer(EntityRendererProvider.Context p_174449_) {
        super(p_174449_);
    }

    protected int getBlockLightLevel(EnderBullet p_116491_, BlockPos p_116492_) {
        return 15;
    }

    public void render(EnderBullet enderBullet, float p_116485_, float p_116486_, PoseStack poseStack, MultiBufferSource p_116488_, int p_116489_) {
        poseStack.m_85836_();
        poseStack.m_85841_(-1.0f, -1.0f, 1.0f);
        float f = Mth.m_14179_((float)1.0f, (float)enderBullet.f_19859_, (float)enderBullet.m_146908_());
        float f1 = Mth.m_14179_((float)1.0f, (float)enderBullet.f_19860_, (float)enderBullet.m_146909_());
        VertexConsumer vertexconsumer = p_116488_.m_6299_(this.model.m_103119_(this.getTextureLocation(enderBullet)));
        poseStack.m_85845_(Vector3f.f_122225_.m_122240_(f));
        poseStack.m_85845_(Vector3f.f_122223_.m_122240_(f1));
        this.model.m_7695_(poseStack, vertexconsumer, p_116489_, OverlayTexture.f_118083_, 1.0f, 1.0f, 1.0f, 1.0f);
        poseStack.m_85849_();
        super.m_7392_((Entity)enderBullet, p_116485_, p_116486_, poseStack, p_116488_, p_116489_);
    }

    public ResourceLocation getTextureLocation(EnderBullet p_116482_) {
        return this.TEXTURE_LOCATION;
    }
}


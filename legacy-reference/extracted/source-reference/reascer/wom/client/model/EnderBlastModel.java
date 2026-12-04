/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.client.model.Model
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  yesman.epicfight.api.client.model.Mesh$RawMesh
 */
package reascer.wom.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.function.Function;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import reascer.wom.client.model.EFClientModels;
import yesman.epicfight.api.client.model.Mesh;

@OnlyIn(value=Dist.CLIENT)
public class EnderBlastModel
extends Model {
    private final Mesh.RawMesh Enderbullet = EFClientModels.ENDER_BULLET;

    public EnderBlastModel(Function<ResourceLocation, RenderType> p_103110_) {
        super(p_103110_);
    }

    public void m_7695_(PoseStack p_103111_, VertexConsumer p_103112_, int p_103113_, int p_103114_, float p_103115_, float p_103116_, float p_103117_, float p_103118_) {
        this.Enderbullet.drawRawModel(p_103111_, p_103112_, p_103113_, p_103115_, p_103116_, p_103117_, p_103118_, p_103114_);
    }
}


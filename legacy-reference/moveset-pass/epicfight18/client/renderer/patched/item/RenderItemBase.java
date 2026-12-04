/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.block.model.ItemTransforms$TransformType
 *  net.minecraft.client.renderer.texture.OverlayTexture
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  yesman.epicfight.api.animation.Joint
 *  yesman.epicfight.api.utils.math.MathUtils
 *  yesman.epicfight.api.utils.math.OpenMatrix4f
 *  yesman.epicfight.api.utils.math.Vec3f
 *  yesman.epicfight.client.events.engine.RenderEngine
 *  yesman.epicfight.model.armature.HumanoidArmature
 *  yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch
 */
package yesman.epicfight.client.renderer.patched.item;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.utils.math.MathUtils;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.client.events.engine.RenderEngine;
import yesman.epicfight.model.armature.HumanoidArmature;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

@OnlyIn(value=Dist.CLIENT)
public class RenderItemBase {
    protected final OpenMatrix4f mainhandcorrectionMatrix;
    protected final OpenMatrix4f offhandCorrectionMatrix;
    protected static final OpenMatrix4f BACK_COORECTION = new OpenMatrix4f().translate(0.5f, 0.85f, 0.15f).rotateDeg(125.0f, Vec3f.Z_AXIS).rotateDeg(100.0f, Vec3f.Y_AXIS);
    public static RenderEngine renderEngine;

    public RenderItemBase() {
        this(new OpenMatrix4f().translate(0.0f, 0.0f, -0.13f).rotateDeg(-90.0f, Vec3f.X_AXIS), new OpenMatrix4f().translate(0.0f, 0.0f, -0.13f).rotateDeg(-90.0f, Vec3f.X_AXIS));
    }

    public RenderItemBase(OpenMatrix4f mainhandcorrectionMatrix, OpenMatrix4f offhandCorrectionMatrix) {
        this.mainhandcorrectionMatrix = mainhandcorrectionMatrix;
        this.offhandCorrectionMatrix = offhandCorrectionMatrix;
    }

    public void renderItemInHand(ItemStack stack, LivingEntityPatch<?> entitypatch, InteractionHand hand, HumanoidArmature armature, OpenMatrix4f[] poses, MultiBufferSource buffer, PoseStack poseStack, int packedLight) {
        OpenMatrix4f modelMatrix = this.getCorrectionMatrix(stack, entitypatch, hand);
        boolean isInMainhand = hand == InteractionHand.MAIN_HAND;
        Joint holdingHand = isInMainhand ? armature.toolR : armature.toolL;
        OpenMatrix4f jointTransform = poses[holdingHand.getId()];
        modelMatrix.mulFront(jointTransform);
        poseStack.m_85836_();
        this.mulPoseStack(poseStack, modelMatrix);
        ItemTransforms.TransformType transformType = isInMainhand ? ItemTransforms.TransformType.THIRD_PERSON_RIGHT_HAND : ItemTransforms.TransformType.THIRD_PERSON_LEFT_HAND;
        Minecraft.m_91087_().m_91292_().m_109322_((LivingEntity)entitypatch.getOriginal(), stack, transformType, !isInMainhand, poseStack, buffer, packedLight);
        poseStack.m_85849_();
    }

    public void renderUnusableItemMount(ItemStack stack, LivingEntityPatch<?> entitypatch, OpenMatrix4f[] poses, MultiBufferSource buffer, PoseStack poseStack, int packedLight) {
        OpenMatrix4f modelMatrix = new OpenMatrix4f(BACK_COORECTION);
        modelMatrix.mulFront(poses[0]);
        poseStack.m_85836_();
        this.mulPoseStack(poseStack, modelMatrix);
        Minecraft.m_91087_().m_91291_().m_174269_(stack, ItemTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, packedLight, OverlayTexture.f_118083_, poseStack, buffer, 0);
        poseStack.m_85849_();
    }

    protected void mulPoseStack(PoseStack poseStack, OpenMatrix4f pose) {
        OpenMatrix4f transposed = pose.transpose(null);
        MathUtils.translateStack((PoseStack)poseStack, (OpenMatrix4f)pose);
        MathUtils.rotateStack((PoseStack)poseStack, (OpenMatrix4f)transposed);
        MathUtils.scaleStack((PoseStack)poseStack, (OpenMatrix4f)transposed);
    }

    public OpenMatrix4f getCorrectionMatrix(ItemStack stack, LivingEntityPatch<?> itemHolder, InteractionHand hand) {
        return new OpenMatrix4f(hand == InteractionHand.MAIN_HAND ? this.mainhandcorrectionMatrix : this.offhandCorrectionMatrix);
    }
}

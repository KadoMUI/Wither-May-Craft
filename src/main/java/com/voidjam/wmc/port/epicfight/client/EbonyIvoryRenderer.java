package com.voidjam.wmc.port.epicfight.client;
import com.google.gson.JsonElement;
import com.mojang.blaze3d.vertex.PoseStack;
import com.voidjam.wmc.port.WMCContentPort;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import yesman.epicfight.api.utils.math.MathUtils;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.client.renderer.patched.item.RenderItemBase;
import yesman.epicfight.model.armature.HumanoidArmature;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
/** Original Ivory renderer: Ivory at toolR and cosmetic Ebony at toolL, both right-hand transforms. */
public final class EbonyIvoryRenderer extends RenderItemBase {
 public EbonyIvoryRenderer(JsonElement json) { super(json); }
 @Override public void renderItemInHand(ItemStack stack, LivingEntityPatch<?> patch, InteractionHand hand, OpenMatrix4f[] poses, MultiBufferSource buffer, PoseStack pose, int light, float partialTick) {
  if (!(patch.getArmature() instanceof HumanoidArmature armature)) { super.renderItemInHand(stack,patch,hand,poses,buffer,pose,light,partialTick); return; }
  draw(stack,poses[armature.toolR.getId()],buffer,pose,light);
  draw((stack.getItem()==WMCContentPort.EBONY.get()?WMCContentPort.IVORY.get():WMCContentPort.EBONY.get()).getDefaultInstance(),poses[armature.toolL.getId()],buffer,pose,light);
 }
 private void draw(ItemStack stack, OpenMatrix4f joint, MultiBufferSource buffer, PoseStack pose, int light) {
  // Original EF 18 RenderItemBase's mainhand correction, kept for both pistols.
  OpenMatrix4f model=new OpenMatrix4f().translate(0,0,-0.13f).rotateDeg(-90,Vec3f.X_AXIS);
  model.mulFront(joint);pose.pushPose();MathUtils.mulStack(pose,model);
  Minecraft.getInstance().getItemRenderer().renderStatic(stack,ItemDisplayContext.THIRD_PERSON_RIGHT_HAND,light,OverlayTexture.NO_OVERLAY,pose,buffer,Minecraft.getInstance().level,0);
  pose.popPose();
 }
}

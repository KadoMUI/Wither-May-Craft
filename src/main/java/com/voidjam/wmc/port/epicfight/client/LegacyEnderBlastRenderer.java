package com.voidjam.wmc.port.epicfight.client;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.voidjam.wmc.port.epicfight.projectile.LegacyEnderBullet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import yesman.epicfight.api.client.model.ClassicMesh;
import yesman.epicfight.api.client.model.Mesh;
import yesman.epicfight.api.client.model.Meshes;
/** Original WoM projectile mesh, texture and renderer transforms. */
public final class LegacyEnderBlastRenderer extends EntityRenderer<LegacyEnderBullet> {
 private static final ResourceLocation TEXTURE = new ResourceLocation("wmc", "textures/legacy/ruine_texture.png");
 private static final Meshes.MeshAccessor<ClassicMesh> MODEL = Meshes.MeshAccessor.create("wmc", "legacy/entity/enderbullet", loader -> loader.loadClassicMesh(ClassicMesh::new));
 public LegacyEnderBlastRenderer(EntityRendererProvider.Context context) { super(context); }
 @Override protected int getBlockLightLevel(LegacyEnderBullet entity, BlockPos pos) { return 15; }
 @Override public void render(LegacyEnderBullet entity, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light) {
  pose.pushPose();
  pose.scale(-1.0f, -1.0f, 1.0f);
  float yRot = Mth.lerp(1.0f, entity.yRotO, entity.getYRot());
  float xRot = Mth.lerp(1.0f, entity.xRotO, entity.getXRot());
  var consumer = buffers.getBuffer(RenderType.entityTranslucent(TEXTURE));
  pose.mulPose(Axis.YP.rotationDegrees(yRot));
  pose.mulPose(Axis.XP.rotationDegrees(xRot));
  MODEL.get().draw(pose, consumer, Mesh.DrawingFunction.NEW_ENTITY, light, 1.0f, 1.0f, 1.0f, 1.0f, OverlayTexture.NO_OVERLAY);
  pose.popPose();
  super.render(entity, yaw, partialTick, pose, buffers, light);
 }
 @Override public ResourceLocation getTextureLocation(LegacyEnderBullet entity) { return TEXTURE; }
}

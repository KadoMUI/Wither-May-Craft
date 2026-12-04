package com.voidjam.occ.port.epicfight.client;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexSorting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.ResourceLocation;
/** Original ACG particle passes. Fixed-function texture toggles were removed in modern Minecraft. */
public final class LegacyACGRenderTypes {
 public static final ResourceLocation BLACK_KNIGHT_TEXTURE = new ResourceLocation("occ", "textures/legacy/acg/particle/blackknight_hit.png");
 private static final ResourceLocation NONE = new ResourceLocation("occ", "textures/legacy/acg/none.png");
 private LegacyACGRenderTypes() {}
 static void bindTexture(ResourceLocation texture) {
  int id = Minecraft.getInstance().getTextureManager().getTexture(texture).getId();
  RenderSystem.bindTexture(id);
  RenderSystem.texParameter(3553, 10242, 33071); RenderSystem.texParameter(3553, 10243, 33071);
  RenderSystem.setShaderTexture(0, id);
 }
 public static final ParticleRenderType AFTER_IMAGE = new ParticleRenderType() {
  public void begin(BufferBuilder buffer, TextureManager textures) {
   RenderSystem.enableBlend(); RenderSystem.disableCull();
   RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
   RenderSystem.enableDepthTest(); RenderSystem.setShader(GameRenderer::getPositionColorTexLightmapShader);
   bindTexture(NONE); buffer.begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR_TEX_LIGHTMAP);
  }
  public void end(Tesselator tessellator) {
   tessellator.getBuilder().setQuadSorting(VertexSorting.DISTANCE_TO_ORIGIN); tessellator.end();
   RenderSystem.disableBlend(); RenderSystem.defaultBlendFunc(); RenderSystem.enableCull();
  }
  public String toString() { return "OCC:LEGACY_ACG_TRANSLUCENT"; }
 };
 public static final ParticleRenderType BLACK_KNIGHT = new ParticleRenderType() {
  public void begin(BufferBuilder buffer, TextureManager textures) {
   RenderSystem.enableBlend(); RenderSystem.disableCull();
   RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
   RenderSystem.enableDepthTest(); RenderSystem.depthMask(true); RenderSystem.setShader(GameRenderer::getParticleShader);
   bindTexture(BLACK_KNIGHT_TEXTURE); buffer.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.PARTICLE);
  }
  public void end(Tesselator tessellator) {
   tessellator.getBuilder().setQuadSorting(VertexSorting.DISTANCE_TO_ORIGIN); tessellator.end();
   RenderSystem.disableBlend(); RenderSystem.defaultBlendFunc(); RenderSystem.enableCull();
  }
  public String toString() { return "OCC:LEGACY_ACG_BLACK_KNIGHT"; }
 };
}

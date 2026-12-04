package com.voidjam.wmc.port.epicfight.client;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
/** Original EF 18 TRANSLUCENT state and no-texture vertex format. */
public final class LegacyWhiteAfterImageRenderType {
 public static final ParticleRenderType INSTANCE=new ParticleRenderType() {
  public void begin(BufferBuilder buffer, TextureManager textures) {
   RenderSystem.enableBlend();RenderSystem.disableCull();
   RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA,GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
   RenderSystem.enableDepthTest();RenderSystem.setShader(GameRenderer::getPositionColorLightmapShader);
   buffer.begin(VertexFormat.Mode.TRIANGLES,DefaultVertexFormat.POSITION_COLOR_LIGHTMAP);
  }
  public void end(Tesselator tessellator) {
   tessellator.getBuilder().setQuadSorting(VertexSorting.DISTANCE_TO_ORIGIN);tessellator.end();
   RenderSystem.disableBlend();RenderSystem.defaultBlendFunc();RenderSystem.enableCull();
  }
  public String toString() {return "WMC:LEGACY_WHITE_AFTERIMAGE";}
 };
 private LegacyWhiteAfterImageRenderType() {}
}

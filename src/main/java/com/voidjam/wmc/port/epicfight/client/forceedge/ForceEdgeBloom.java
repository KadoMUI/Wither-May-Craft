package com.voidjam.wmc.port.epicfight.client.forceedge;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.EffectInstance;
import net.minecraft.server.packs.resources.ResourceManager;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

/** ACG BloomMode=0: five downsample levels, four upsample levels, Unity composite. */
final class ForceEdgeBloom implements AutoCloseable {
    private final EffectInstance down, up, composite, blit, coverage;
    private RenderTarget source, temp, corrected;
    private final RenderTarget[] downs = new RenderTarget[5], ups = new RenderTarget[4];

    ForceEdgeBloom(ResourceManager resources) throws IOException {
        coverage = new EffectInstance(resources, "wmc:forceedge_coverage");
        down = new EffectInstance(resources, "wmc:down_sampling");
        up = new EffectInstance(resources, "wmc:up_sampling");
        composite = new EffectInstance(resources, "wmc:unity_composite");
        blit = new EffectInstance(resources, "wmc:blit");
    }

    private static RenderTarget target(int width, int height, boolean depth) {
        var target = new TextureTarget(Math.max(1, width), Math.max(1, height), depth, Minecraft.ON_OSX);
        target.setClearColor(0, 0, 0, 0);
        target.setFilterMode(GL11.GL_LINEAR);
        return target;
    }

    void begin(RenderTarget main) {
        if (source == null || source.width != main.width || source.height != main.height) {
            releaseTargets();
            source = target(main.width, main.height, true);
            temp = target(main.width, main.height, false);
            corrected = target(main.width, main.height, false);
            for (int i = 0; i < downs.length; i++) downs[i] = target(main.width >> (i + 1), main.height >> (i + 1), false);
            for (int i = 0; i < ups.length; i++) ups[i] = target(main.width >> (i + 1), main.height >> (i + 1), false);
        }
        source.clear(Minecraft.ON_OSX);
        source.copyDepthFrom(main);
        source.bindWrite(true);
    }

    void finish(RenderTarget main) {
        coverage.setSampler("DepthSampler", source::getDepthTextureId);
        coverage.getUniform("InvProjMat").set(new Matrix4f(RenderSystem.getProjectionMatrix()).invert());
        coverage.getUniform("InvViewRot").set(new Matrix4f().set(RenderSystem.getInverseViewRotationMatrix()));
        coverage.getUniform("FogStart").set(RenderSystem.getShaderFogStart());
        coverage.getUniform("FogEnd").set(RenderSystem.getShaderFogEnd());
        float[] fog = RenderSystem.getShaderFogColor();
        coverage.getUniform("FogColor").set(fog[0], fog[1], fog[2], fog[3]);
        coverage.getUniform("FogShape").set(RenderSystem.getShaderFogShape().getIndex());
        process(coverage, source, corrected, null, null);
        process(down, corrected, downs[0], null, null);
        for (int i = 1; i < downs.length; i++) process(down, downs[i - 1], downs[i], null, null);
        process(up, downs[4], ups[3], downs[3], null);
        for (int i = 2; i >= 0; i--) process(up, ups[i + 1], ups[i], downs[i], null);
        process(composite, ups[0], temp, corrected, main);
        // Copy color without clearing main depth; the trail retains ACG's depth-write behavior.
        process(blit, temp, main, null, null);
        main.copyDepthFrom(source);
    }

    private static void process(EffectInstance shader, RenderTarget input, RenderTarget output,
                                RenderTarget extra, RenderTarget background) {
        input.unbindWrite();
        output.bindWrite(true);
        RenderSystem.viewport(0, 0, output.width, output.height);
        shader.setSampler("DiffuseSampler", input::getColorTextureId);
        shader.getUniform("ProjMat").set(new Matrix4f().setOrtho(0, output.width, output.height, 0, 0.1F, 1000));
        shader.getUniform("OutSize").set((float)output.width, (float)output.height);
        var inSize = shader.getUniform("InSize");
        if (inSize != null) inSize.set((float)input.width, (float)input.height);
        if (extra != null) shader.setSampler("DownTexture", extra::getColorTextureId);
        if (background != null) shader.setSampler("Background", background::getColorTextureId);
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        shader.apply();
        var buffer = Tesselator.getInstance().getBuilder();
        buffer.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION);
        buffer.vertex(0, 0, 500).endVertex();
        buffer.vertex(output.width, 0, 500).endVertex();
        buffer.vertex(output.width, output.height, 500).endVertex();
        buffer.vertex(0, output.height, 500).endVertex();
        BufferUploader.draw(buffer.end());
        shader.clear();
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
    }

    private void releaseTargets() {
        if (source != null) { source.destroyBuffers(); source = null; }
        if (corrected != null) { corrected.destroyBuffers(); corrected = null; }
        if (temp != null) { temp.destroyBuffers(); temp = null; }
        for (int i = 0; i < downs.length; i++) if (downs[i] != null) { downs[i].destroyBuffers(); downs[i] = null; }
        for (int i = 0; i < ups.length; i++) if (ups[i] != null) { ups[i].destroyBuffers(); ups[i] = null; }
    }
    @Override public void close() {
        releaseTargets();
        down.close(); up.close(); composite.close(); blit.close(); coverage.close();
    }
}

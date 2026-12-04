package com.voidjam.wmc.port.orb.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.voidjam.wmc.port.orb.OrbEntity;
import com.voidjam.wmc.port.orb.OrbKind;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public final class OrbRenderer extends EntityRenderer<OrbEntity> {
    private final ResourceLocation texture;
    private final float[] vertices;

    public OrbRenderer(EntityRendererProvider.Context context, OrbKind kind) {
        super(context);
        texture = new ResourceLocation("wmc", "textures/entities/orbs/" + kind.id() + ".png");
        ResourceLocation mesh = new ResourceLocation("wmc", "orbs/" + kind.id() + ".bin");
        try (var input = new DataInputStream(new BufferedInputStream(
            Minecraft.getInstance().getResourceManager().getResourceOrThrow(mesh).open()))) {
            vertices = new float[input.readInt() * 8];
            for (int i = 0; i < vertices.length; i++) vertices[i] = input.readFloat();
        } catch (IOException exception) {
            throw new UncheckedIOException("Unable to load " + mesh, exception);
        }
        shadowRadius = .08F;
    }

    @Override public ResourceLocation getTextureLocation(OrbEntity entity) { return texture; }

    @Override public void render(OrbEntity entity, float yaw, float partialTick, PoseStack stack,
                                 MultiBufferSource buffers, int light) {
        float time = entity.tickCount + partialTick;
        stack.pushPose();
        stack.translate(0, .04F + .04F * Mth.sin(time * .15F), 0);
        stack.mulPose(Axis.YP.rotationDegrees(time * 3F));
        var pose = stack.last();
        var buffer = buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        for (int i = 0; i < vertices.length; i += 8) {
            buffer.vertex(pose.pose(), vertices[i], vertices[i+1], vertices[i+2])
                .color(255,255,255,255).uv(vertices[i+3],vertices[i+4])
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(LightTexture.FULL_BRIGHT)
                .normal(pose.normal(),vertices[i+5],vertices[i+6],vertices[i+7]).endVertex();
        }
        stack.popPose();
        super.render(entity, yaw, partialTick, stack, buffers, light);
    }
}

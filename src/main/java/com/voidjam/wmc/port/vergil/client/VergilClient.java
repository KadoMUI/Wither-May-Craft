package com.voidjam.wmc.port.vergil.client;

import com.voidjam.wmc.port.vergil.*;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;
import com.mojang.blaze3d.vertex.PoseStack;
import yesman.epicfight.api.asset.AssetAccessor;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.EntityRenderersEvent;
import yesman.epicfight.api.client.forgeevent.PatchedRenderersEvent;
import yesman.epicfight.api.client.model.Meshes;
import yesman.epicfight.client.mesh.HumanoidMesh;
import yesman.epicfight.client.renderer.patched.entity.PHumanoidRenderer;

public final class VergilClient {
    private static final ResourceLocation TEXTURE = new ResourceLocation("wmc", "textures/entities/vergil.png");
    public static void vanilla(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(VergilEntities.VERGIL.get(), BaseRenderer::new);
        event.registerEntityRenderer(VergilEntities.DOPPELGANGER.get(), BaseRenderer::new);
    }
    public static void patched(PatchedRenderersEvent.Add event) {
        var mesh = Meshes.getOrCreate(new ResourceLocation("wmc", "entity/vergil"), loader -> loader.loadSkinnedMesh(HumanoidMesh::new));
        event.addPatchedEntityRenderer(VergilEntities.VERGIL.get(), type -> new BossRenderer(mesh, event.getContext(), type));
        event.addPatchedEntityRenderer(VergilEntities.DOPPELGANGER.get(), type -> new BossRenderer(mesh, event.getContext(), type));
    }
    private static final class BossRenderer extends PHumanoidRenderer<VergilEntity, VergilPatch, HumanoidModel<VergilEntity>, BaseRenderer, HumanoidMesh> {
        BossRenderer(AssetAccessor<HumanoidMesh> mesh, EntityRendererProvider.Context context, net.minecraft.world.entity.EntityType<?> type) { super(mesh, context, type); }
        @Override public void render(VergilEntity entity, VergilPatch patch, BaseRenderer renderer, MultiBufferSource buffers, PoseStack poses, int light, float partial) {
            if (!entity.isEcho()) { super.render(entity, patch, renderer, buffers, poses, light, partial); return; }
            var armature = patch.getArmature();
            poses.pushPose();
            mulPoseStack(poses, armature, entity, patch, partial);
            prepareVanillaModel(entity, renderer.getModel(), renderer, partial);
            setArmaturePose(patch, armature, partial);
            var body = getMeshProvider(patch).get();
            prepareModel(body, entity, patch, renderer);
            body.draw(poses, buffers, RenderType.entityTranslucent(TEXTURE), light, .25F, .6F, 1, .5F,
                getOverlayCoord(entity, patch, partial), armature, armature.getPoseMatrices());
            renderLayer(renderer, patch, entity, armature.getPoseMatrices(), buffers, poses, light, partial);
            poses.popPose();
        }
    }
    /** EF replaces this body with the supplied GEO-derived mesh. */
    private static class BaseRenderer extends HumanoidMobRenderer<VergilEntity, HumanoidModel<VergilEntity>> {
        BaseRenderer(EntityRendererProvider.Context context) {
            super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), .5F);
            addLayer(new HumanoidArmorLayer<>(this, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)),
                new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager()));
        }
        @Override public ResourceLocation getTextureLocation(VergilEntity entity) { return TEXTURE; }
        @Override protected RenderType getRenderType(VergilEntity entity, boolean visible, boolean translucent, boolean glowing) {
            return entity.isEcho() ? RenderType.entityTranslucent(TEXTURE) : super.getRenderType(entity, visible, translucent, glowing);
        }
    }
    private VergilClient() {}
}

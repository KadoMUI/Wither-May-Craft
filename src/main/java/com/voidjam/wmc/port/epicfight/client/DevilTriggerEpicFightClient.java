package com.voidjam.wmc.port.epicfight.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.voidjam.wmc.port.client.DevilTriggerArmorLayer;
import com.voidjam.wmc.port.client.DevilTriggerClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import yesman.epicfight.api.client.forgeevent.PatchedRenderersEvent;
import yesman.epicfight.api.client.model.Meshes;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.client.mesh.HumanoidMesh;
import yesman.epicfight.client.renderer.patched.entity.PPlayerRenderer;
import yesman.epicfight.client.renderer.patched.layer.PatchedLayer;
import yesman.epicfight.client.renderer.patched.layer.WearableItemLayer;
import yesman.epicfight.client.world.capabilites.entitypatch.player.AbstractClientPlayerPatch;

/** Draw DT armor using Epic Fight's posed armor meshes, not a static vanilla pose. */
public final class DevilTriggerEpicFightClient {
    public static void layers(PatchedRenderersEvent.Modify event) {
        if (!(event.get(EntityType.PLAYER) instanceof PPlayerRenderer renderer)) return;
        var dt = new DTLayer(renderer);
        renderer.addPatchedLayerAlways(DevilTriggerArmorLayer.class, dt);
        renderer.addCustomLayer(dt);
        renderer.addPatchedLayerAlways(HumanoidArmorLayer.class, new WearableItemLayer<
            AbstractClientPlayer, AbstractClientPlayerPatch<AbstractClientPlayer>, PlayerModel<AbstractClientPlayer>, HumanoidMesh>(
                Meshes.BIPED, false, Minecraft.getInstance().getModelManager()) {
            @Override public void renderLayer(AbstractClientPlayerPatch<AbstractClientPlayer> patch, AbstractClientPlayer player,
                HumanoidArmorLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>, PlayerModel<AbstractClientPlayer>> vanilla,
                PoseStack pose, MultiBufferSource buffer, int light, OpenMatrix4f[] matrices,
                float bob, float yRot, float xRot, float partialTick) {
                if (!DevilTriggerClient.isActive(player))
                    super.renderLayer(patch, player, vanilla, pose, buffer, light, matrices, bob, yRot, xRot, partialTick);
            }
        });
        var firstPerson = yesman.epicfight.client.ClientEngine.getInstance().renderEngine.getFirstPersonRenderer();
        if (firstPerson != null) firstPerson.addPatchedLayerAlways(HumanoidArmorLayer.class, new WearableItemLayer<
            net.minecraft.client.player.LocalPlayer, yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch,
            PlayerModel<net.minecraft.client.player.LocalPlayer>, HumanoidMesh>(Meshes.BIPED, true, Minecraft.getInstance().getModelManager()) {
            @Override public void renderLayer(yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch patch,
                net.minecraft.client.player.LocalPlayer player,
                HumanoidArmorLayer<net.minecraft.client.player.LocalPlayer, PlayerModel<net.minecraft.client.player.LocalPlayer>, PlayerModel<net.minecraft.client.player.LocalPlayer>> vanilla,
                PoseStack pose, MultiBufferSource buffer, int light, OpenMatrix4f[] matrices,
                float bob, float yRot, float xRot, float partialTick) {
                if (!DevilTriggerClient.isActive(player)) {
                    super.renderLayer(patch, player, vanilla, pose, buffer, light, matrices, bob, yRot, xRot, partialTick);
                    return;
                }
                if (player.isInvisible() || player.isSpectator()) return;
                var chest = firstPerson.getMeshProvider(patch).get().getHumanoidArmorModel(EquipmentSlot.CHEST).get();
                chest.initialize();
                chest.getAllParts().forEach(part -> part.setHidden(true));
                if (chest.hasPart("leftArm")) chest.getPart("leftArm").setHidden(false);
                if (chest.hasPart("rightArm")) chest.getPart("rightArm").setHidden(false);
                chest.draw(pose, buffer, RenderType.armorCutoutNoCull(DevilTriggerArmorLayer.OUTER), light,
                    1, 1, 1, 1, OverlayTexture.NO_OVERLAY, patch.getArmature(), matrices);
            }
        });
    }
    private static final class DTLayer extends PatchedLayer<AbstractClientPlayer,
        AbstractClientPlayerPatch<AbstractClientPlayer>, PlayerModel<AbstractClientPlayer>,
        RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>>> {
        private final PPlayerRenderer renderer;
        DTLayer(PPlayerRenderer renderer) { this.renderer = renderer; }
        @Override protected void renderLayer(AbstractClientPlayerPatch<AbstractClientPlayer> patch, AbstractClientPlayer player,
            RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> vanilla,
            PoseStack pose, MultiBufferSource buffer, int light, OpenMatrix4f[] matrices,
            float bob, float yRot, float xRot, float partialTick) {
            // The mapped vanilla layer is suppressed; the custom layer draws once.
            if (vanilla != null || !DevilTriggerClient.isActive(player) || player.isInvisible() || player.isSpectator()) return;
            var body = renderer.getMeshProvider(patch).get();
            for (var slot : new EquipmentSlot[]{EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.FEET, EquipmentSlot.HEAD}) {
                var armor = body.getHumanoidArmorModel(slot).get();
                armor.initialize();
                armor.draw(pose, buffer, RenderType.armorCutoutNoCull(slot == EquipmentSlot.LEGS ?
                    DevilTriggerArmorLayer.INNER : DevilTriggerArmorLayer.OUTER), light,
                    1, 1, 1, 1, OverlayTexture.NO_OVERLAY, patch.getArmature(), matrices);
            }
        }
    }
    private DevilTriggerEpicFightClient() {}
}

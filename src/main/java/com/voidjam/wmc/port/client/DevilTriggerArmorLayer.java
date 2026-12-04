package com.voidjam.wmc.port.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

/** Visual overlay only: never swaps or edits the player's equipped ItemStacks. */
public final class DevilTriggerArmorLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    public static final ResourceLocation OUTER = new ResourceLocation("wmc", "textures/models/armor/dtarmor__layer_1.png");
    public static final ResourceLocation INNER = new ResourceLocation("wmc", "textures/models/armor/dtarmor__layer_2.png");
    private final HumanoidModel<AbstractClientPlayer> outer;
    private final HumanoidModel<AbstractClientPlayer> inner;
    public DevilTriggerArmorLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent, EntityModelSet models) {
        super(parent);
        outer = new HumanoidModel<>(models.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR));
        inner = new HumanoidModel<>(models.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR));
    }
    @Override public void render(PoseStack pose, MultiBufferSource buffer, int light, AbstractClientPlayer player,
        float limbSwing, float limbAmount, float partialTick, float age, float headYaw, float headPitch) {
        if (!DevilTriggerClient.isActive(player) || player.isInvisible() || player.isSpectator()) return;
        // Vanilla already draws the equipped transformation pieces.
        if (java.util.stream.StreamSupport.stream(player.getArmorSlots().spliterator(), false)
            .allMatch(com.voidjam.wmc.port.deviltrigger.DevilTriggerEquipment::isTransformationArmor)) return;
        getParentModel().copyPropertiesTo(outer);
        getParentModel().copyPropertiesTo(inner);
        outer.setAllVisible(true);
        inner.setAllVisible(false);
        inner.body.visible = inner.leftLeg.visible = inner.rightLeg.visible = true;
        // Tiny expansion keeps the overlay above ordinary armor without touching equipment.
        pose.pushPose();
        pose.scale(1.002F, 1.002F, 1.002F);
        inner.renderToBuffer(pose, buffer.getBuffer(RenderType.armorCutoutNoCull(INNER)), light, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        outer.renderToBuffer(pose, buffer.getBuffer(RenderType.armorCutoutNoCull(OUTER)), light, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        pose.popPose();
    }
}

package com.voidjam.wmc.port.client;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import com.mojang.blaze3d.platform.InputConstants;
import com.voidjam.wmc.port.deviltrigger.DevilTriggerMeter;
import com.voidjam.wmc.port.deviltrigger.DevilTriggerNetwork;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

public final class DevilTriggerClient {
    private static net.minecraft.client.model.HumanoidModel<net.minecraft.client.player.AbstractClientPlayer> firstPersonArms;
    private static final Map<UUID, DevilTriggerNetwork.State> STATES = new HashMap<>();
    private static final KeyMapping TOGGLE = new KeyMapping("key.wmc.devil_trigger", KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_V, "key.categories.wmc");
    public static void register(net.minecraftforge.eventbus.api.IEventBus modBus) {
        modBus.addListener(Registration::keys);
        modBus.addListener(Registration::layers);
        modBus.addListener(Registration::hud);
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(Input.class);
    }
    public static void receive(DevilTriggerNetwork.State packet) {
        var validated = new DevilTriggerMeter(packet.charge(), packet.active(), 0, packet.capacity());
        STATES.put(packet.player(), new DevilTriggerNetwork.State(packet.player(), validated.charge(), validated.active(), validated.capacity()));
    }
    public static boolean isActive(Player player) {
        var state = STATES.get(player.getUUID());
        return state != null && state.active();
    }
    public static final class Registration {
        @SubscribeEvent public static void keys(RegisterKeyMappingsEvent event) { event.register(TOGGLE); }
        @SubscribeEvent public static void layers(EntityRenderersEvent.AddLayers event) {
            firstPersonArms = new net.minecraft.client.model.HumanoidModel<>(event.getEntityModels().bakeLayer(
                net.minecraft.client.model.geom.ModelLayers.PLAYER_OUTER_ARMOR));
            for (String skin : event.getSkins()) {
                net.minecraft.client.renderer.entity.player.PlayerRenderer renderer = event.getSkin(skin);
                if (renderer != null) renderer.addLayer(new DevilTriggerArmorLayer(renderer, event.getEntityModels()));
            }
        }
        @SubscribeEvent public static void hud(RegisterGuiOverlaysEvent event) {
            event.registerAboveAll("devil_trigger", (gui, graphics, partialTick, width, height) -> {
                var mc = Minecraft.getInstance();
                if (mc.player == null || mc.options.hideGui || mc.player.isSpectator()) return;
                var state = STATES.get(mc.player.getUUID());
                double charge = state == null ? 0 : state.charge();
                boolean active = state != null && state.active();
                int capacity = state == null ? (int) DevilTriggerMeter.CAPACITY : state.capacity();
                int x = width / 2 - 91, y = height - 65;
                graphics.fill(x, y, x + 92, y + 7, 0xC0000000);
                graphics.fill(x + 1, y + 1, x + 1 + (int)Math.floor(charge / capacity * 90.0), y + 6,
                    active ? 0xFFDA264D : charge >= Math.min(DevilTriggerMeter.MINIMUM_ACTIVATION, capacity) ? 0xFFA84FFF : 0xFF63516F);
                graphics.drawString(mc.font, Component.translatable(active ? (com.voidjam.wmc.port.deviltrigger.SinDevilTrigger.hasSword(mc.player) ? "hud.wmc.sin_dt_active" : "hud.wmc.dt_active") : "hud.wmc.dt_charge",
                    (int)Math.floor(charge), capacity), x, y - 10, 0xFFE4CFFF, true);
            });
        }
    }
    public static final class Input {
        @SubscribeEvent(priority = net.minecraftforge.eventbus.api.EventPriority.LOWEST)
        public static void jump(net.minecraftforge.event.entity.living.LivingEvent.LivingJumpEvent event) {
            var player = Minecraft.getInstance().player;
            if (player != null && event.getEntity() == player && player.level().isClientSide
                && isActive(player) && com.voidjam.wmc.port.deviltrigger.SinDevilTrigger.hasSword(player))
                com.voidjam.wmc.port.deviltrigger.SinDevilTrigger.jump(player);
        }
        @SubscribeEvent public static void tick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END) return;
            var mc = Minecraft.getInstance();
            while (TOGGLE.consumeClick()) {
                if (mc.player != null && mc.level != null && mc.screen == null && mc.isWindowActive() && !mc.player.isSpectator())
                    DevilTriggerNetwork.CHANNEL.sendToServer(new DevilTriggerNetwork.Toggle());
            }
        }
        @SubscribeEvent public static void arm(net.minecraftforge.client.event.RenderArmEvent event) {
            if (firstPersonArms == null || !isActive(event.getPlayer()) || event.getPlayer().isInvisible()) return;
            firstPersonArms.setAllVisible(false);
            var arm = event.getArm() == net.minecraft.world.entity.HumanoidArm.RIGHT ? firstPersonArms.rightArm : firstPersonArms.leftArm;
            arm.loadPose(arm.getInitialPose());
            arm.xRot = 0;
            arm.visible = true;
            firstPersonArms.renderToBuffer(event.getPoseStack(), event.getMultiBufferSource().getBuffer(
                net.minecraft.client.renderer.RenderType.armorCutoutNoCull(DevilTriggerArmorLayer.OUTER)),
                event.getPackedLight(), net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
            event.setCanceled(true);
        }
        @SubscribeEvent public static void logout(ClientPlayerNetworkEvent.LoggingOut event) { STATES.clear(); }
    }
    private DevilTriggerClient() {}
}

package com.voidjam.wmc.port.orb.client;

import com.voidjam.wmc.port.orb.OrbEntities;
import com.voidjam.wmc.port.orb.OrbNetwork;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.api.distmarker.Dist;

public final class OrbClient {
    private static OrbNetwork.Balance balance = new OrbNetwork.Balance(0, 0, 0, 0);

    public static void receive(OrbNetwork.Balance value) { balance = value; }

    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        OrbEntities.TYPES.forEach((kind, type) ->
            event.registerEntityRenderer(type.get(), context -> new OrbRenderer(context, kind)));
    }

    public static void hud(RegisterGuiOverlaysEvent event) {
        event.registerAboveAll("orb_counter", (gui, graphics, partialTick, width, height) -> {
            var mc = Minecraft.getInstance();
            if (mc.player == null || mc.player.isSpectator() || mc.options.hideGui) return;
            var red = Component.translatable("hud.wmc.red_orbs", balance.red());
            var gold = Component.translatable("hud.wmc.gold_orbs", balance.gold());
            int x = width - 8;
            graphics.drawString(mc.font, red, x - mc.font.width(red), 8, 0xFFFF5555, true);
            graphics.drawString(mc.font, gold, x - mc.font.width(gold), 20, 0xFFFFD65A, true);
        });
    }

    @Mod.EventBusSubscriber(modid = "wmc", value = Dist.CLIENT)
    public static final class Events {
        @SubscribeEvent public static void logout(ClientPlayerNetworkEvent.LoggingOut event) {
            balance = new OrbNetwork.Balance(0, 0, 0, 0);
        }
    }
    private OrbClient() {}
}

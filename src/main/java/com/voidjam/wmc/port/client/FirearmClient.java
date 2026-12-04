package com.voidjam.wmc.port.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.voidjam.wmc.port.FirearmItem;
import com.voidjam.wmc.port.FirearmNetwork;
import com.voidjam.wmc.port.WMCEntities;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

public final class FirearmClient {
    private static final KeyMapping FIRE = new KeyMapping("key.wmc.fire", KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_G, "key.categories.wmc");
    public static void register(net.minecraftforge.eventbus.api.IEventBus bus) {
        bus.addListener(Registration::keys);
        bus.addListener(Registration::renderers);
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(Input.class);
    }
    private static boolean keySession;
    private static int ticks;

    public static final class Registration {
        @SubscribeEvent
        public static void keys(RegisterKeyMappingsEvent event) { event.register(FIRE); }
        @SubscribeEvent
        public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(WMCEntities.ROCKET.get(), context -> new ThrownItemRenderer<>(context, 0.65F, true));
        }
    }

    public static final class Input {
        @SubscribeEvent
        public static void tick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END) return;
            Minecraft client = Minecraft.getInstance();
            if (client.player == null || client.level == null) { keySession = false; return; }
            boolean firing = client.screen == null && client.isWindowActive() && (FIRE.isDown() || (client.options.keyUse.isDown()
                    && com.voidjam.wmc.port.epicfight.EnderblasterFireInput.handles(client.player, client.player.getMainHandItem())))
                && client.player.getMainHandItem().getItem() instanceof FirearmItem && !client.player.isSpectator();
            if (firing && (!keySession || (!client.player.isUsingItem() && ++ticks % 4 == 0))) {
                FirearmNetwork.CHANNEL.sendToServer(new FirearmNetwork.FireInput(true));
                keySession = true;
            } else if (!firing && keySession) {
                FirearmNetwork.CHANNEL.sendToServer(new FirearmNetwork.FireInput(false));
                keySession = false;
            }
        }
    }

    private FirearmClient() {}
}

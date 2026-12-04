package com.voidjam.wmc.port.epicfight.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.voidjam.wmc.port.WMCContentPort;
import com.voidjam.wmc.port.epicfight.heartpiercer.HeartpiercerAnimations;
import com.voidjam.wmc.port.epicfight.heartpiercer.HeartpiercerNetwork;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import org.lwjgl.glfw.GLFW;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;

public final class HeartpiercerClient {
    private static final int TAP_WINDOW=10;
    private static boolean forwardDown, claimed;
    private static int firstTap=-100, secondTap=-100, requested=-100;

    public static void register() { net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(Input.class); }

    private static boolean eligible() {
        var mc=Minecraft.getInstance();
        if(mc.player==null || mc.level==null || mc.screen!=null || !mc.isWindowActive()
            || !mc.player.isAlive() || mc.player.isSpectator()
            || !WMCContentPort.supportsMillionStabs(mc.player.getMainHandItem().getItem())) return false;
        var patch=EpicFightCapabilities.getEntityPatch(mc.player,PlayerPatch.class);
        return patch!=null && patch.isEpicFightMode();
    }

    private static boolean down(KeyMapping mapping) {
        var mc=Minecraft.getInstance();
        var key=mapping.getKey();
        long window=mc.getWindow().getWindow();
        if(key.getType()==InputConstants.Type.MOUSE)
            return GLFW.glfwGetMouseButton(window,key.getValue())==GLFW.GLFW_PRESS;
        if(key.getType()==InputConstants.Type.KEYSYM) return InputConstants.isKeyDown(window,key.getValue());
        return mapping.isDown();
    }

    private static void sampleForward() {
        var mc=Minecraft.getInstance();
        if(mc.player==null) return;
        boolean held=down(mc.options.keyUp);
        int now=mc.player.tickCount;
        if(held && !forwardDown) {
            if(now-firstTap<=TAP_WINDOW) {
                secondTap=now;
                firstTap=-100;
            } else {
                firstTap=now;
                secondTap=-100;
            }
        }
        if(!held) secondTap=-100;
        forwardDown=held;
    }

    private static boolean playing() {
        var mc=Minecraft.getInstance();
        if(mc.player==null || HeartpiercerAnimations.HEARTPIERCER==null) return false;
        var patch=EpicFightCapabilities.getEntityPatch(mc.player,PlayerPatch.class);
        if(patch==null) return false;
        var animation=patch.getAnimator().getPlayerFor(HeartpiercerAnimations.HEARTPIERCER);
        return animation!=null && animation.getRealAnimation().equals(HeartpiercerAnimations.HEARTPIERCER) && !animation.isEnd();
    }

    public static boolean interceptAttack() {
        if(!eligible()) return false;
        sampleForward();
        var mc=Minecraft.getInstance();
        return claimed && (playing() || mc.player.tickCount-requested<=20)
            || mc.player.onGround() && !mc.player.isUsingItem() && forwardDown && mc.player.tickCount-secondTap<=TAP_WINDOW;
    }

    private static void attackPressed() {
        var mc=Minecraft.getInstance();
        if(!interceptAttack()) return;
        if(claimed && (playing() || mc.player.tickCount-requested<=20)) {
            HeartpiercerNetwork.CHANNEL.sendToServer(new HeartpiercerNetwork.Mash());
        } else {
            claimed=true;
            requested=mc.player.tickCount;
            firstTap=secondTap=-100;
            HeartpiercerNetwork.CHANNEL.sendToServer(new HeartpiercerNetwork.Activate());
        }
    }

    public static void seek(int entityId,float time) {
        var mc=Minecraft.getInstance();if(mc.level==null) return;
        var entity=mc.level.getEntity(entityId);if(entity==null) return;
        var patch=EpicFightCapabilities.getEntityPatch(entity,yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch.class);if(patch==null) return;
        var player=patch.getAnimator().getPlayerFor(HeartpiercerAnimations.HEARTPIERCER);
        if(player!=null && player.getRealAnimation().equals(HeartpiercerAnimations.HEARTPIERCER)) {
            if(entity instanceof net.minecraft.world.entity.player.Player living
                && HeartpiercerAnimations.HEARTPIERCER.get() instanceof com.voidjam.wmc.port.epicfight.heartpiercer.MillionStabsAnimation heartpiercer)
                heartpiercer.acceptSeek(living,time);
            // Let a late local client finish its initial movement before any
            // forward seek. Rewinds after that phase still apply immediately.
            if(!player.getAnimation().get().isLinkAnimation()
                && (!(entity instanceof net.minecraft.world.entity.player.Player)||player.getElapsedTime()>=.34f)) {
                player.setElapsedTime(time);patch.updateEntityState();
            }
        }
    }

    public static final class Input {
        @SubscribeEvent public static void tooltip(net.minecraftforge.event.entity.player.ItemTooltipEvent event) {
            if(WMCContentPort.supportsMillionStabs(event.getItemStack().getItem()))
                event.getToolTip().add(net.minecraft.network.chat.Component.translatable("item.wmc.heartpiercer_hint"));
        }
        @SubscribeEvent(priority=EventPriority.HIGHEST,receiveCanceled=true)
        public static void mouse(InputEvent.MouseButton.Pre event) {
            var key=Minecraft.getInstance().options.keyAttack.getKey();
            if(event.getAction()!=GLFW.GLFW_PRESS || key.getType()!=InputConstants.Type.MOUSE
                || key.getValue()!=event.getButton() || !interceptAttack()) return;
            event.setCanceled(true);
            attackPressed();
        }
        @SubscribeEvent(priority=EventPriority.HIGHEST)
        public static void key(InputEvent.Key event) {
            if(eligible()) sampleForward();
            var key=Minecraft.getInstance().options.keyAttack.getKey();
            if(event.getAction()==GLFW.GLFW_PRESS && key.getType()==InputConstants.Type.KEYSYM
                && key.getValue()==event.getKey()) attackPressed();
        }
        @SubscribeEvent(priority=EventPriority.HIGHEST)
        public static void interaction(InputEvent.InteractionKeyMappingTriggered event) {
            if(event.isAttack() && interceptAttack()) { event.setCanceled(true);event.setSwingHand(false); }
        }
        @SubscribeEvent public static void tick(TickEvent.ClientTickEvent event) {
            if(event.phase!=TickEvent.Phase.END) return;
            var mc=Minecraft.getInstance();
            if(!eligible()) {
                if(claimed && mc.getConnection()!=null) HeartpiercerNetwork.CHANNEL.sendToServer(new HeartpiercerNetwork.Release());
                reset();
                return;
            }
            sampleForward();
            if(claimed && !playing() && mc.player.tickCount-requested>20) claimed=false;
        }
        @SubscribeEvent public static void logout(ClientPlayerNetworkEvent.LoggingOut event) { reset(); }
    }

    private static void reset() { claimed=false;forwardDown=false;firstTap=secondTap=requested=-100; }
    private HeartpiercerClient() {}
}

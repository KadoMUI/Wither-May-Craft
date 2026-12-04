/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.InputConstants$Key
 *  com.mojang.blaze3d.platform.InputConstants$Type
 *  net.minecraft.client.KeyMapping
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.client.ClientRegistry
 *  net.minecraftforge.client.event.InputEvent$KeyInputEvent
 *  net.minecraftforge.client.event.InputEvent$MouseScrollEvent
 *  net.minecraftforge.eventbus.api.EventPriority
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package com.dfdyz.epicacg.event;

import com.dfdyz.epicacg.network.Client.C_RollSkillSelect;
import com.dfdyz.epicacg.network.Netmgr;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.ClientRegistry;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@OnlyIn(value=Dist.CLIENT)
@Mod.EventBusSubscriber(modid="epicacg", value={Dist.CLIENT})
public class ControllerEvent {
    private static boolean isCtrlPressed = false;
    private static int roll_unit = 0;

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void mouseEvent(InputEvent.MouseScrollEvent event) {
        if (isCtrlPressed) {
            double delta = event.getScrollDelta();
            if (delta > 0.0) {
                Netmgr.sendToServer(new C_RollSkillSelect(-1));
            } else if (delta < 0.0) {
                Netmgr.sendToServer(new C_RollSkillSelect(1));
            }
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void keyboardEvent(InputEvent.KeyInputEvent event) {
        InputConstants.Key input = InputConstants.Type.KEYSYM.m_84895_(event.getKey());
        int act = event.getAction();
        if (input == EpicAddonKeyMapping.SwitchSkill.getKey()) {
            if (act == 1) {
                isCtrlPressed = true;
            } else if (act == 0) {
                isCtrlPressed = false;
            }
        }
    }

    @OnlyIn(value=Dist.CLIENT)
    public static class EpicAddonKeyMapping {
        public static final KeyMapping SwitchSkill = new KeyMapping("key.epicacg.switch_skill", 66, "key.epicacg.gui");

        public static void Reg() {
            ClientRegistry.registerKeyBinding((KeyMapping)SwitchSkill);
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 *  net.minecraft.network.chat.Component
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.client.event.RegisterClientCommandsEvent
 */
package com.dfdyz.epicacg.command;

import com.dfdyz.epicacg.config.ClientConfig;
import com.dfdyz.epicacg.registry.MyAnimations;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;

@OnlyIn(value=Dist.CLIENT)
public class ClientCommands {
    protected static LiteralArgumentBuilder<CommandSourceStack> command;

    public static void MSGClient(String str) {
        LocalPlayer player = Minecraft.m_91087_().f_91074_;
        if (player != null) {
            player.m_5661_(Component.m_130674_((String)str), false);
        }
    }

    public static void Debug() {
    }

    public static void registerClientCommands(RegisterClientCommandsEvent event) {
        CommandDispatcher dispatcher = event.getDispatcher();
        command = (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.m_82127_((String)"epicacg").executes(context -> {
            LocalPlayer player = Minecraft.m_91087_().f_91074_;
            if (player != null) {
                player.m_5661_(Component.m_130674_((String)"Function:\nReload\nOption:\nGenShinVoice <boolean>\nDeathParticle <boolean>"), false);
            }
            return 1;
        })).then(Commands.m_82127_((String)"Reload").executes(context -> {
            ClientConfig.Load(true);
            MyAnimations.LoadCamAnims();
            ClientCommands.MSGClient("[EpicACG]Reload All Config.");
            return 1;
        }))).then(Commands.m_82127_((String)"Debug").executes(context -> {
            ClientCommands.Debug();
            return 1;
        }))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.m_82127_((String)"DeathParticle").executes(context -> {
            ClientCommands.MSGClient("[EpicACG]DeathParticle: " + ClientConfig.cfg.EnableDeathParticle);
            return 1;
        })).then(Commands.m_82127_((String)"true").executes(context -> {
            ClientConfig.cfg.EnableDeathParticle = true;
            ClientConfig.SaveClientCfg();
            ClientCommands.MSGClient("[EpicACG]Enabled DeathParticle.");
            return 1;
        }))).then(Commands.m_82127_((String)"false").executes(context -> {
            ClientConfig.cfg.EnableDeathParticle = false;
            ClientConfig.SaveClientCfg();
            ClientCommands.MSGClient("[EpicACG]Disabled DeathParticle.");
            return 1;
        })))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.m_82127_((String)"GenShinVoice").executes(context -> {
            ClientCommands.MSGClient("[EpicACG]GenShinVoice: " + (ClientConfig.cfg.EnableGenShinVoice ? "Enable" : "Disable"));
            return 1;
        })).then(Commands.m_82127_((String)"true").executes(context -> {
            ClientConfig.cfg.EnableGenShinVoice = true;
            ClientConfig.SaveClientCfg();
            ClientCommands.MSGClient("[EpicACG]Enabled GenShinVoice.");
            return 1;
        }))).then(Commands.m_82127_((String)"false").executes(context -> {
            ClientConfig.cfg.EnableGenShinVoice = false;
            ClientConfig.SaveClientCfg();
            ClientCommands.MSGClient("[EpicACG]Disabled GenShinVoice.");
            return 1;
        })));
        dispatcher.register(command);
    }
}


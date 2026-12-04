package com.voidjam.wmc.port.deviltrigger;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public final class DevilTriggerCommands {
    @SubscribeEvent public static void register(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("wmc")
            .requires(source -> source.hasPermission(2))
            .then(Commands.literal("deviltrigger")
                .then(Commands.literal("capacity")
                    .executes(context -> {
                        int points = DevilTriggerSettings.get(context.getSource().getServer()).capacity();
                        context.getSource().sendSuccess(() -> Component.literal(
                            "Base Devil Trigger capacity: " + points + " points (" + (points / 5.0) + " seconds at full charge)."), false);
                        return points;
                    })
                    .then(Commands.argument("points", IntegerArgumentType.integer(1, 999))
                        .executes(context -> {
                            int points = IntegerArgumentType.getInteger(context, "points");
                            var server = context.getSource().getServer();
                            DevilTriggerSettings.get(server).capacity(points);
                            for (var player : server.getPlayerList().getPlayers()) DevilTrigger.refreshCapacity(player);
                            context.getSource().sendSuccess(() -> Component.literal(
                                "Base Devil Trigger capacity set to " + points + " points (" + (points / 5.0) + " seconds at full charge)."), true);
                            return points;
                        })))));
    }
    private DevilTriggerCommands() {}
}

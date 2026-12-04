package com.voidjam.wmc.port;

import java.util.function.Supplier;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.world.item.ItemStack;

public final class FirearmNetwork {
    private static final String VERSION = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(new ResourceLocation("wmc", "firearms"),
        () -> VERSION, VERSION::equals, VERSION::equals);
    private static final Map<UUID, HeldFire> HELD = new HashMap<>();

    private static final class HeldFire {
        final ItemStack stack;
        final FirearmItem gun;
        final boolean charging;
        final long start;
        long lastSeen;
        HeldFire(ItemStack stack, FirearmItem gun, boolean charging, long now) {
            this.stack = stack; this.gun = gun; this.charging = charging;
            this.start = now; this.lastSeen = now;
        }
    }
    public record FireInput(boolean pressed) {
        public static void encode(FireInput input, FriendlyByteBuf buffer) { buffer.writeBoolean(input.pressed); }
        public static FireInput decode(FriendlyByteBuf buffer) { return new FireInput(buffer.readBoolean()); }
        public static void handle(FireInput input, Supplier<NetworkEvent.Context> supplier) {
            NetworkEvent.Context context = supplier.get();
            context.enqueueWork(() -> {
                ServerPlayer player = context.getSender();
                if (player == null || player.isSpectator() || !player.isAlive()) return;
                if (input.pressed) {
                    ItemStack stack = player.getMainHandItem();
                    if (!player.isUsingItem() && stack.getItem() instanceof FirearmItem gun) {
                        long now = player.serverLevel().getGameTime();
                        HeldFire current = HELD.get(player.getUUID());
                        if (current != null && current.stack == stack) {
                            current.lastSeen = now;
                        } else {
                            boolean charging = gun.wantsCharge(player);
                            HELD.put(player.getUUID(), new HeldFire(stack, gun, charging, now));
                            gun.beginHeld(player.serverLevel(), player, stack, charging);
                        }
                    }
                } else {
                    HeldFire held = HELD.remove(player.getUUID());
                    if (held != null && player.getMainHandItem() == held.stack && !player.isUsingItem()) {
                        held.gun.endHeld(player.serverLevel(), player, held.stack, held.charging,
                            (int) (player.serverLevel().getGameTime() - held.start));
                    }
                }
            });
            context.setPacketHandled(true);
        }
    }

    public static final class ServerTicks {
        @SubscribeEvent
        public static void tick(TickEvent.ServerTickEvent event) {
            if (event.phase != TickEvent.Phase.END) return;
            long now = event.getServer().overworld().getGameTime();
            HELD.entrySet().removeIf(entry -> {
                ServerPlayer player = event.getServer().getPlayerList().getPlayer(entry.getKey());
                HeldFire held = entry.getValue();
                if (player == null || !player.isAlive() || player.isSpectator() || player.isUsingItem()
                    || player.getMainHandItem() != held.stack || held.stack.isEmpty() || now - held.lastSeen > 20) return true;
                held.gun.tickHeld(player.serverLevel(), player, held.stack, held.charging, (int) (now - held.start));
                return false;
            });
        }
    }

    public static void register() {
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(ServerTicks.class);
        CHANNEL.messageBuilder(FireInput.class, 0, NetworkDirection.PLAY_TO_SERVER)
            .encoder(FireInput::encode).decoder(FireInput::decode).consumerNetworkThread(FireInput::handle).add();
    }

    private FirearmNetwork() {}
}

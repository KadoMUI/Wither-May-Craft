package com.voidjam.wmc.port.deviltrigger;

import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public final class DevilTriggerNetwork {
    private static final String VERSION = "2";
    private static final Map<ServerPlayer, Integer> INPUT_AFTER = new WeakHashMap<>();
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(new ResourceLocation("wmc", "devil_trigger"),
        () -> VERSION, VERSION::equals, VERSION::equals);
    public record Toggle() {
        static void encode(Toggle packet, FriendlyByteBuf buffer) {}
        static Toggle decode(FriendlyByteBuf buffer) { return new Toggle(); }
        static void handle(Toggle packet, Supplier<NetworkEvent.Context> supplier) {
            var context = supplier.get();
            context.enqueueWork(() -> {
                var player = context.getSender();
                if (player == null || player.tickCount < INPUT_AFTER.getOrDefault(player, 0)) return;
                INPUT_AFTER.put(player, player.tickCount + 4);
                DevilTrigger.toggle(player);
            });
            context.setPacketHandled(true);
        }
    }
    public record State(UUID player, double charge, boolean active, int capacity) {
        static void encode(State packet, FriendlyByteBuf buffer) {
            buffer.writeUUID(packet.player); buffer.writeDouble(packet.charge); buffer.writeBoolean(packet.active); buffer.writeVarInt(packet.capacity);
        }
        static State decode(FriendlyByteBuf buffer) {
            return new State(buffer.readUUID(), buffer.readDouble(), buffer.readBoolean(), buffer.readVarInt());
        }
        static void handle(State packet, Supplier<NetworkEvent.Context> supplier) {
            var context = supplier.get();
            context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
                () -> () -> com.voidjam.wmc.port.client.DevilTriggerClient.receive(packet)));
            context.setPacketHandled(true);
        }
    }
    private static State state(ServerPlayer player) {
        var meter = DevilTrigger.meter(player);
        return new State(player.getUUID(), meter.charge(), meter.active(), meter.capacity());
    }
    public static void syncOwner(ServerPlayer player) { syncTo(player, player); }
    public static void syncTo(ServerPlayer target, ServerPlayer observer) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> observer), state(target));
    }
    public static void syncTracking(ServerPlayer player) {
        CHANNEL.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> player), state(player));
    }
    public static void register() {
        CHANNEL.messageBuilder(Toggle.class, 0, NetworkDirection.PLAY_TO_SERVER)
            .encoder(Toggle::encode).decoder(Toggle::decode).consumerNetworkThread(Toggle::handle).add();
        CHANNEL.messageBuilder(State.class, 1, NetworkDirection.PLAY_TO_CLIENT)
            .encoder(State::encode).decoder(State::decode).consumerNetworkThread(State::handle).add();
    }
    private DevilTriggerNetwork() {}
}

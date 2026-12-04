package com.voidjam.wmc.port.music;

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

public final class CombatMusicNetwork {
    private static final String VERSION = "3";
    private static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(new ResourceLocation("wmc", "combat_music"),
        () -> VERSION, VERSION::equals, VERSION::equals);
    public record State(ResourceLocation dimension, boolean combat, boolean vergil, boolean dante,
            boolean trish, boolean lady, boolean nero) {
        static void encode(State packet, FriendlyByteBuf buffer) {
            buffer.writeResourceLocation(packet.dimension());
            buffer.writeBoolean(packet.combat()); buffer.writeBoolean(packet.vergil()); buffer.writeBoolean(packet.dante());
            buffer.writeBoolean(packet.trish()); buffer.writeBoolean(packet.lady()); buffer.writeBoolean(packet.nero());
        }
        static State decode(FriendlyByteBuf buffer) {
            return new State(buffer.readResourceLocation(), buffer.readBoolean(), buffer.readBoolean(), buffer.readBoolean(),
                buffer.readBoolean(), buffer.readBoolean(), buffer.readBoolean());
        }
        static void handle(State packet, Supplier<NetworkEvent.Context> supplier) {
            var context = supplier.get();
            context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
                () -> () -> com.voidjam.wmc.port.client.CombatMusicClient.receive(packet)));
            context.setPacketHandled(true);
        }
    }
    public static void sync(ServerPlayer player, boolean combat, boolean vergil, boolean dante,
            boolean trish, boolean lady, boolean nero) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player),
            new State(player.level().dimension().location(), combat, vergil, dante, trish, lady, nero));
    }
    public static void register() {
        CHANNEL.messageBuilder(State.class, 0, NetworkDirection.PLAY_TO_CLIENT)
            .encoder(State::encode).decoder(State::decode).consumerNetworkThread(State::handle).add();
    }
    private CombatMusicNetwork() {}
}

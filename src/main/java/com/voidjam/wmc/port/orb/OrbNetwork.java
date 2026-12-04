package com.voidjam.wmc.port.orb;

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

public final class OrbNetwork {
    private static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
        new ResourceLocation("wmc", "orbs"), () -> "1", "1"::equals, "1"::equals);

    public record Balance(long red, int gold, int blue, int purple) {
        static void encode(Balance packet, FriendlyByteBuf buffer) {
            buffer.writeLong(packet.red);
            buffer.writeVarInt(packet.gold);
            buffer.writeVarInt(packet.blue);
            buffer.writeVarInt(packet.purple);
        }
        static Balance decode(FriendlyByteBuf buffer) {
            return new Balance(buffer.readLong(), buffer.readVarInt(), buffer.readVarInt(), buffer.readVarInt());
        }
        static void handle(Balance packet, Supplier<NetworkEvent.Context> supplier) {
            var context = supplier.get();
            context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
                () -> () -> com.voidjam.wmc.port.orb.client.OrbClient.receive(packet)));
            context.setPacketHandled(true);
        }
    }

    public static void sync(ServerPlayer player) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player),
            new Balance(OrbProgress.red(player), OrbProgress.gold(player), OrbProgress.blue(player), OrbProgress.purple(player)));
    }
    public static void register() {
        CHANNEL.messageBuilder(Balance.class, 0, NetworkDirection.PLAY_TO_CLIENT)
            .encoder(Balance::encode).decoder(Balance::decode).consumerNetworkThread(Balance::handle).add();
    }
    private OrbNetwork() {}
}

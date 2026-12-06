package dev.ryanhcode.sable.network.api;

import net.fabricmc.api.EnvType;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

/**
 * Minimal replacement for Veil's SablePacketManager on top of Fabric API networking.
 */
public final class SablePacketManager {

    /**
     * Something packets can be sent to.
     */
    @FunctionalInterface
    public interface PacketSink {

        void sendPacket(CustomPacketPayload packet);

        default void sendPacket(final CustomPacketPayload... packets) {
            for (final CustomPacketPayload packet : packets) {
                this.sendPacket(packet);
            }
        }
    }

    @FunctionalInterface
    public interface PacketHandler<T extends CustomPacketPayload> {
        void handle(T packet, PacketContext context);
    }

    private final String modId;
    private final String version;

    private SablePacketManager(final String modId, final String version) {
        this.modId = modId;
        this.version = version;
    }

    public static SablePacketManager create(final String modId, final String version) {
        return new SablePacketManager(modId, version);
    }

    public <T extends CustomPacketPayload> void registerClientbound(final CustomPacketPayload.Type<T> type, final StreamCodec<? super RegistryFriendlyByteBuf, T> codec, final PacketHandler<T> handler) {
        PayloadTypeRegistry.clientboundPlay().register(type, codec);
        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
            SableClientNetworking.registerReceiver(type, handler);
        }
    }

    public <T extends CustomPacketPayload> void registerServerbound(final CustomPacketPayload.Type<T> type, final StreamCodec<? super RegistryFriendlyByteBuf, T> codec, final PacketHandler<T> handler) {
        PayloadTypeRegistry.serverboundPlay().register(type, codec);
        ServerPlayNetworking.registerGlobalReceiver(type, (payload, context) -> handler.handle(payload, context::player));
    }

    /**
     * @return a sink that sends packets from the client to the server
     */
    public static PacketSink server() {
        return SableClientNetworking.serverSink();
    }

    /**
     * @return a sink that sends packets to a specific player
     */
    public static PacketSink player(final ServerPlayer player) {
        return packet -> ServerPlayNetworking.send(player, packet);
    }
}

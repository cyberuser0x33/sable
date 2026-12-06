package dev.ryanhcode.sable.network.api;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

/**
 * Client-only networking glue. Only loaded on the physical client.
 */
final class SableClientNetworking {

    private SableClientNetworking() {
    }

    static <T extends CustomPacketPayload> void registerReceiver(final CustomPacketPayload.Type<T> type, final SablePacketManager.PacketHandler<T> handler) {
        ClientPlayNetworking.registerGlobalReceiver(type, (payload, context) -> handler.handle(payload, context::player));
    }

    static SablePacketManager.PacketSink serverSink() {
        return ClientPlayNetworking::send;
    }
}

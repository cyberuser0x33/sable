package dev.ryanhcode.sable.network.tcp;

import dev.ryanhcode.sable.network.api.PacketContext;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public interface SableTCPPacket extends CustomPacketPayload {

    void handle(PacketContext context);
}

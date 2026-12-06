package dev.ryanhcode.sable.network.api;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/**
 * Replacement for Veil's PacketContext. Handlers run on the game thread.
 */
public interface PacketContext {

    /**
     * @return the player that received (clientbound) or sent (serverbound) the packet
     */
    Player player();

    /**
     * @return the level of the player
     */
    default Level level() {
        return this.player().level();
    }
}

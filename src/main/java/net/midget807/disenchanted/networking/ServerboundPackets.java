package net.midget807.disenchanted.networking;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.midget807.disenchanted.util.injector.TripleShotMenuInjector;
import net.midget807.disenchanted.networking.payload.c2s.SelectTripleShotItemC2SPayload;

public class ServerboundPackets {
    public static void handleSelectTripleShotItemPayload(SelectTripleShotItemC2SPayload packet, ServerPlayNetworking.Context context) {
        ((TripleShotMenuInjector) context.player().containerMenu).disenchanted$setSelectedTripleShotItem(packet.slotId(), packet.selectedItemIndex());
    }
}

package net.midget807.disenchanted.registry;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.networking.ServerboundPackets;
import net.midget807.disenchanted.networking.payload.c2s.SelectTripleShotItemC2SPayload;
import net.minecraft.network.RegistryFriendlyByteBuf;

public class DisenchantedNetworking {

    private static void registerClientbound(PayloadTypeRegistry<RegistryFriendlyByteBuf> registry) {
        // These are S2C
    }
    private static void registerServerbound(PayloadTypeRegistry<RegistryFriendlyByteBuf> registry) {
        // These are C2S

        registry.register(SelectTripleShotItemC2SPayload.TYPE, SelectTripleShotItemC2SPayload.STREAM_CODEC);
        ServerPlayNetworking.registerGlobalReceiver(SelectTripleShotItemC2SPayload.TYPE, ServerboundPackets::handleSelectTripleShotItemPayload);
    }

    public static void registerModNetworkingServerside() {
        DisenchantedMain.LOGGER.info("Registering Disenchanted Networking Serverside");
        registerClientbound(PayloadTypeRegistry.clientboundPlay());
        registerServerbound(PayloadTypeRegistry.serverboundPlay());
    }
}

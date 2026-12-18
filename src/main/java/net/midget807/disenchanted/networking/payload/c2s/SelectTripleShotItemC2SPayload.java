package net.midget807.disenchanted.networking.payload.c2s;

import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record SelectTripleShotItemC2SPayload(int slotId, int selectedItemIndex) implements CustomPacketPayload {
    public static final Type<SelectTripleShotItemC2SPayload> TYPE = new Type<>(DisenchantedMain.id("select_triple_shot_item"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SelectTripleShotItemC2SPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, SelectTripleShotItemC2SPayload::slotId,
            ByteBufCodecs.INT, SelectTripleShotItemC2SPayload::selectedItemIndex,
            SelectTripleShotItemC2SPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

package gro.weirdshit.miencrap3minerat.net.classes;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.trading.MerchantOffers;

public record PlumberOffersPayload(int id, MerchantOffers offers) implements CustomPacketPayload {
    public static final Identifier TRANSITION_PAYLOAD_ID = Identifier.fromNamespaceAndPath(MIENCRAP3MINERAT.MOD_ID, "plumber_offers");

	public static final CustomPacketPayload.Type<PlumberOffersPayload> TYPE = new CustomPacketPayload.Type<>(TRANSITION_PAYLOAD_ID);

	public static final StreamCodec<RegistryFriendlyByteBuf, PlumberOffersPayload> CODEC = 
		StreamCodec.composite(
            ByteBufCodecs.INT, PlumberOffersPayload::id,
			MerchantOffers.STREAM_CODEC, PlumberOffersPayload::offers,

			PlumberOffersPayload::new);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
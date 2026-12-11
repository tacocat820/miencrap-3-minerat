package gro.weirdshit.miencrap3minerat.net.classes;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record ShowOnscreenMessagePayload(String trans, int r, int g, int b, float x, float y, long duration) implements CustomPacketPayload {
    public static final Identifier SHOW_ONSCREEN_MESSAGE_PAYLOAD_ID = Identifier.fromNamespaceAndPath(MIENCRAP3MINERAT.MOD_ID, "show_onscreen_msg");

	public static final CustomPacketPayload.Type<ShowOnscreenMessagePayload> TYPE = new CustomPacketPayload.Type<>(SHOW_ONSCREEN_MESSAGE_PAYLOAD_ID);

	public static final StreamCodec<RegistryFriendlyByteBuf, ShowOnscreenMessagePayload> CODEC = 
		StreamCodec.composite(
			ByteBufCodecs.STRING_UTF8, ShowOnscreenMessagePayload::trans, 
			ByteBufCodecs.INT, ShowOnscreenMessagePayload::r, 
			ByteBufCodecs.INT, ShowOnscreenMessagePayload::g, 
			ByteBufCodecs.INT, ShowOnscreenMessagePayload::b, 
			ByteBufCodecs.FLOAT, ShowOnscreenMessagePayload::x,
			ByteBufCodecs.FLOAT, ShowOnscreenMessagePayload::y,
			ByteBufCodecs.LONG, ShowOnscreenMessagePayload::duration,
			
			ShowOnscreenMessagePayload::new);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
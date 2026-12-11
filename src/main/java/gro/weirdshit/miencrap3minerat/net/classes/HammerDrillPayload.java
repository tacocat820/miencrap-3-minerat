package gro.weirdshit.miencrap3minerat.net.classes;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;

public record HammerDrillPayload(float power, float sound_power, BlockPos pos, Vec3 clickloc) implements CustomPacketPayload {
    public static final Identifier HAMMERDRILL_PAYLOAD_ID = Identifier.fromNamespaceAndPath(MIENCRAP3MINERAT.MOD_ID, "hammer_drill");

	public static final CustomPacketPayload.Type<HammerDrillPayload> TYPE = new CustomPacketPayload.Type<>(HAMMERDRILL_PAYLOAD_ID);

	public static final StreamCodec<RegistryFriendlyByteBuf, HammerDrillPayload> CODEC = StreamCodec.composite(
		ByteBufCodecs.FLOAT, HammerDrillPayload::power,
		ByteBufCodecs.FLOAT, HammerDrillPayload::sound_power,
		BlockPos.STREAM_CODEC, HammerDrillPayload::pos,
		Vec3.STREAM_CODEC, HammerDrillPayload::clickloc,

		HammerDrillPayload::new
	);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
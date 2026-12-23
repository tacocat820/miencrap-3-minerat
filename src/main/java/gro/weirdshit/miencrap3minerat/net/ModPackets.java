package gro.weirdshit.miencrap3minerat.net;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import gro.weirdshit.miencrap3minerat.menu.classes.WatercoolerMenu;
import gro.weirdshit.miencrap3minerat.net.classes.CT2RecipesPayload;
import gro.weirdshit.miencrap3minerat.net.classes.DolandAppearPayload;
import gro.weirdshit.miencrap3minerat.net.classes.FlashPayload;
import gro.weirdshit.miencrap3minerat.net.classes.HammerDrillPayload;
import gro.weirdshit.miencrap3minerat.net.classes.PlayerHitTensionPayload;
import gro.weirdshit.miencrap3minerat.net.classes.PlumberOffersPayload;
import gro.weirdshit.miencrap3minerat.net.classes.ReverseTransitionTeleportingPayload;
import gro.weirdshit.miencrap3minerat.net.classes.ScreenshakePayload;
import gro.weirdshit.miencrap3minerat.net.classes.ServerClientItemDesyncWhenTheItemIsAirWorkaroundPayload;
import gro.weirdshit.miencrap3minerat.net.classes.ShowOnscreenMessagePayload;
import gro.weirdshit.miencrap3minerat.net.classes.StartBoxTransitionPayload;
import gro.weirdshit.miencrap3minerat.net.classes.StartCreditsPayload;
import gro.weirdshit.miencrap3minerat.net.classes.StartTransitionPayload;
import gro.weirdshit.miencrap3minerat.net.classes.TtsPayload;
import gro.weirdshit.miencrap3minerat.net.classes.WatercoolerPutPayload;
import gro.weirdshit.miencrap3minerat.net.classes.WatercoolerUsePayload;
import gro.weirdshit.miencrap3minerat.net.classes.WtfPayload;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class ModPackets {
    public static CustomPacketPayload.TypeAndCodec<?, ?> WATERCOOLER_PUT_PAYLOAD = PayloadTypeRegistry.serverboundPlay().register(WatercoolerPutPayload.TYPE, WatercoolerPutPayload.CODEC);
    public static CustomPacketPayload.TypeAndCodec<?, ?> WATERCOOLER_USE_PAYLOAD = PayloadTypeRegistry.serverboundPlay().register(WatercoolerUsePayload.TYPE, WatercoolerUsePayload.CODEC);

    public static CustomPacketPayload.TypeAndCodec<?, ?> FLASH_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(FlashPayload.TYPE, FlashPayload.CODEC);
    public static CustomPacketPayload.TypeAndCodec<?, ?> WTF_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(WtfPayload.TYPE, WtfPayload.CODEC);
    public static CustomPacketPayload.TypeAndCodec<?, ?> SCREENSHAKE_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(ScreenshakePayload.TYPE, ScreenshakePayload.CODEC);
    public static CustomPacketPayload.TypeAndCodec<?, ?> HAMMERDRILL_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(HammerDrillPayload.TYPE, HammerDrillPayload.CODEC);
    public static CustomPacketPayload.TypeAndCodec<?, ?> PLAYER_HIT_TENSION_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(PlayerHitTensionPayload.TYPE, PlayerHitTensionPayload.CODEC);
    public static CustomPacketPayload.TypeAndCodec<?, ?> TTS_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(TtsPayload.TYPE, TtsPayload.CODEC);
    public static CustomPacketPayload.TypeAndCodec<?, ?> BOX_TRANSITION_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(StartBoxTransitionPayload.TYPE, StartBoxTransitionPayload.CODEC);
    public static CustomPacketPayload.TypeAndCodec<?, ?> TRANSITION_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(StartTransitionPayload.TYPE, StartTransitionPayload.CODEC);
    public static CustomPacketPayload.TypeAndCodec<?, ?> REVERSE_TRANSITION_TELEPORTING_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(ReverseTransitionTeleportingPayload.TYPE, ReverseTransitionTeleportingPayload.CODEC);
    public static CustomPacketPayload.TypeAndCodec<?, ?> CT2_RECIPES_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(CT2RecipesPayload.TYPE, CT2RecipesPayload.CODEC);
    public static CustomPacketPayload.TypeAndCodec<?, ?> SERVER_CLIENT_ITEM_DESYNC_WHEN_THE_ITEM_IS_AIR_WORKAROUND_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(ServerClientItemDesyncWhenTheItemIsAirWorkaroundPayload.TYPE, ServerClientItemDesyncWhenTheItemIsAirWorkaroundPayload.CODEC);
    public static CustomPacketPayload.TypeAndCodec<?, ?> START_CREDITS_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(StartCreditsPayload.TYPE, StartCreditsPayload.CODEC);
    public static CustomPacketPayload.TypeAndCodec<?, ?> SHOW_ONSCREEN_MESSAGE_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(ShowOnscreenMessagePayload.TYPE, ShowOnscreenMessagePayload.CODEC);
    public static CustomPacketPayload.TypeAndCodec<?, ?> DOLAND_APPEAR_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(DolandAppearPayload.TYPE, DolandAppearPayload.CODEC);
    public static CustomPacketPayload.TypeAndCodec<?, ?> PLUMBER_OFFERS_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(PlumberOffersPayload.TYPE, PlumberOffersPayload.CODEC);
    
    //public static CustomPacketPayload.TypeAndCodec<?, ?> MICROWAVE_SOUND_PAYLOAD = PayloadTypeRegistry.clientboundPlay().register(MicrowaveSoundPayload.TYPE, MicrowaveSoundPayload.CODEC);

    public static void clientGenerate() {}
    public static void generate() {
        ServerPlayNetworking.registerGlobalReceiver(WatercoolerPutPayload.TYPE, (payload, context) -> {
            if (context.player().containerMenu instanceof WatercoolerMenu menu) {
                if (!context.player().containerMenu.stillValid(context.player())) {
                    MIENCRAP3MINERAT.LOGGER.debug("Dumbass {} interacted with invalid menu {}", context.player(), context.player().containerMenu);
                    return;
                }

                menu.putBucketSlot();
            }
        });

        ServerPlayNetworking.registerGlobalReceiver(WatercoolerUsePayload.TYPE, (payload, context) -> {
            if (context.player().containerMenu instanceof WatercoolerMenu menu) {
                if (!context.player().containerMenu.stillValid(context.player())) {
                    MIENCRAP3MINERAT.LOGGER.debug("Dumbass {} interacted with invalid menu {}", context.player(), context.player().containerMenu);
                    return;
                }

                menu.use(payload.variant());
            }
        });
    }
}

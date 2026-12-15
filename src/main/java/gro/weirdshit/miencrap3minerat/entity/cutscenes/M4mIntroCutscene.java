package gro.weirdshit.miencrap3minerat.entity.cutscenes;

import java.util.Arrays;
import java.util.List;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import gro.weirdshit.miencrap3minerat.entity.AbstractCutsceneMarker;
import gro.weirdshit.miencrap3minerat.entity.ModEntityTypes;
import gro.weirdshit.miencrap3minerat.net.classes.DolandAppearPayload;
import gro.weirdshit.miencrap3minerat.net.classes.ShowOnscreenMessagePayload;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class M4mIntroCutscene extends AbstractCutsceneMarker<M4mIntroCutscene> {

    private static class Die extends AbstractCutsceneEvent<AbstractCutsceneMarker<M4mIntroCutscene>> {
        
        public Die(long i) {
            super(i);
        }
        
        public void run(AbstractCutsceneMarker<M4mIntroCutscene> cutsceneMarker, long time) {
            MIENCRAP3MINERAT.LOGGER.info("DIES");
            
            
            cutsceneMarker.discard();
        }

    }    

    private static class DolandAppear extends AbstractCutsceneEvent<AbstractCutsceneMarker<M4mIntroCutscene>> {
        
        public DolandAppear(long i) {
            super(i);
        }
        
        public void run(AbstractCutsceneMarker<M4mIntroCutscene> cutsceneMarker, long time) {
            
            if (time == 0) cutsceneMarker.dis().appear();
            
        }

    }    

    private static class DolandDisappear extends AbstractCutsceneEvent<AbstractCutsceneMarker<M4mIntroCutscene>> {
        
        public DolandDisappear(long i) {
            super(i);
        }
        
        public void run(AbstractCutsceneMarker<M4mIntroCutscene> cutsceneMarker, long time) {
            
            cutsceneMarker.dis().setblock(BlockPos.containing(-1028,  40,  -1055), Blocks.AIR.defaultBlockState());
            if (time == 0) cutsceneMarker.dis().disappear();
            
        }

    }    

    private static class DolandSay extends AbstractCutsceneEvent<AbstractCutsceneMarker<M4mIntroCutscene>> {
        
        String trans; 
        int r; 
        int g; 
        int b;
        float x; 
        float y;

        public DolandSay(long i, String trans, int r, int g, int b, float x, float y) {
            
            this.trans = trans; 
            this.r = r; this.g = g; this.b = b; 
            this.x = x; this.y = y;
            super(i);
        }
        
        public void run(AbstractCutsceneMarker<M4mIntroCutscene> cutsceneMarker, long time) {
            
            if (time == 0) cutsceneMarker.dis().say(trans, r, g, b, x, y);;
            
        }

    }    

    public M4mIntroCutscene(final EntityType<?> type, final Level level) {
		super(type, level);
	}

	public M4mIntroCutscene(Level world) {
		super(ModEntityTypes.M4M_INTRO_CUTSCENE, world);
	}

    public void appear() {
        sendPayloadToNearbyPlayers(new DolandAppearPayload(1));
    }
    public void disappear() {
        sendPayloadToNearbyPlayers(new DolandAppearPayload(-500));
    }

    public void setblock(BlockPos p, BlockState state) {
        if (level()instanceof ServerLevel serverLevel) {
            serverLevel.setBlockAndUpdate(p, state);
        }
    }
    public void say(String trans, int r, int g, int b, float x, float y) {
        sendPayloadToNearbyPlayers(new ShowOnscreenMessagePayload(
            trans, r, g, b, x, y, 3000
        ));
    }

    public void sendPayloadToNearbyPlayers(CustomPacketPayload payload) {
        if (level()instanceof ServerLevel serverLevel) {
            List<ServerPlayer> players = serverLevel.getEntitiesOfClass(ServerPlayer.class, getBoundingBox().inflate(30.0, 30.0, 30.0));

            for (ServerPlayer p : players) {
                ServerPlayNetworking.send(p, payload);
            }
        }
    }

    private int si = 0;
    private String next() {
        return "msg.miencrap3minerat.m4m.intro." + String.valueOf(si++);
    }
    
    List<AbstractCutsceneEvent<AbstractCutsceneMarker<M4mIntroCutscene>>> script = Arrays.asList(
        new DolandAppear(10),

        new DolandSay(70, next(), 255, 0, 0, 0.3f, 0.5f),
        new DolandSay(70 + 40 * 1, next(), 0, 255, 0, 0.1f, 0.6f),
        new DolandSay(70 + 40 * 2, next(), 0, 0, 255, 0.3f, 0.5f),
        new DolandSay(70 + 40 * 3, next(), 255, 0, 0, 0.3f, 0.4f),
        new DolandSay(70 + 40 * 4, next(), 255, 0, 0, 0.2f, 0.2f),
        new DolandSay(70 + 40 * 5, next(), 255, 0, 255, 0.2f, 0.8f),
        new DolandSay(70 + 40 * 6, next(), 255, 255, 0, 0.2f, 0.67f),
        new DolandSay(70 + 40 * 7, next(), 255, 255, 255, 0.3f, 0.3f),
        new DolandSay(70 + 40 * 8, next(), 255, 0, 0, 0.34f, 0.3f),
        new DolandSay(70 + 40 * 9, next(), 100, 255, 100, 0.16f, 0.53f),
        new DolandSay(70 + 40 * 10, next(), 255, 50, 50, 0.3f, 0.34f),
        new DolandSay(70 + 40 * 11, next(), 50, 50, 255, 0.121f, 0.53f),
        new DolandSay(70 + 40 * 12, next(), 255, 255, 100, 0.143f, 0.5f),
        new DolandSay(70 + 40 * 13, next(), 102, 0, 100, 0.113f, 0.74f),
        new DolandSay(70 + 40 * 14, next(), 3, 10, 3, 0.0f, 0.69f),
        new DolandSay(70 + 40 * 15, next(), 255, 0, 0, 0.31f, 0.12f),
        new DolandSay(70 + 40 * 16, next(), 255, 255, 0, 0.26f, 0.32f),
        new DolandSay(70 + 40 * 17, next(), 255, 0, 255, 0.41f, 0.64f),
        new DolandSay(70 + 40 * 18, next(), 255, 255, 0, 0.31f, 0.82f),
        new DolandSay(70 + 40 * 19, next(), 255, 0, 255, 0.38f, 0.12f),
        new DolandSay(70 + 40 * 20, next(), 0, 255, 255, 0.1f, 0.05f),
        new DolandSay(70 + 40 * 21, next(), 100, 0, 255, 0.12f, 0.123f),
        new DolandSay(70 + 40 * 22, next(), 255, 100, 255, 0.13f, 0.324f),
        new DolandSay(70 + 40 * 23, next(), 100, 0, 255, 0.14f, 0.544f),
        new DolandSay(70 + 40 * 24, next(), 255, 50, 0, 0.19f, 0.777f),
        new DolandSay(70 + 40 * 25, next(), 50, 0, 50, 0.32f, 0.33f),

        new DolandDisappear(70 + 40 * 26),
        new Die(70 + 40 * 27)
    );
    public List<AbstractCutsceneEvent<AbstractCutsceneMarker<M4mIntroCutscene>>> getScript() {
        return script;
    }

    public M4mIntroCutscene dis() {
        return this;
    }
}

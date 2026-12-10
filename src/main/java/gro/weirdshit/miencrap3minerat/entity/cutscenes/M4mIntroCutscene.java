package gro.weirdshit.miencrap3minerat.entity.cutscenes;

import java.util.Arrays;
import java.util.List;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import gro.weirdshit.miencrap3minerat.entity.AbstractCutsceneMarker;
import gro.weirdshit.miencrap3minerat.entity.ModEntityTypes;
import gro.weirdshit.miencrap3minerat.net.classes.DolandAppearPayload;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.Level.ExplosionInteraction;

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

    public M4mIntroCutscene(final EntityType<?> type, final Level level) {
		super(type, level);
	}

	public M4mIntroCutscene(Level world) {
		super(ModEntityTypes.M4M_INTRO_CUTSCENE, world);
	}

    public void appear() {
        if (level()instanceof ServerLevel serverLevel) {
            List<ServerPlayer> players = serverLevel.getEntitiesOfClass(ServerPlayer.class, getBoundingBox().inflate(30.0, 30.0, 30.0));

            for (ServerPlayer p : players) {
                ServerPlayNetworking.send(p, new DolandAppearPayload(0.0f));
            }
        }
    }

    List<AbstractCutsceneEvent<AbstractCutsceneMarker<M4mIntroCutscene>>> script = Arrays.asList(
        new DolandAppear(10),
        new Die(100)
    );
    public List<AbstractCutsceneEvent<AbstractCutsceneMarker<M4mIntroCutscene>>> getScript() {
        return script;
    }

    public M4mIntroCutscene dis() {
        return this;
    }
}

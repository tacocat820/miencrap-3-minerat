package gro.weirdshit.miencrap3minerat.entity.cutscenes;

import java.util.Arrays;
import java.util.List;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import gro.weirdshit.miencrap3minerat.entity.AbstractCutsceneMarker;
import gro.weirdshit.miencrap3minerat.entity.ModEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.Level.ExplosionInteraction;
import net.minecraft.world.level.block.state.BlockState;

public class TestCutscene extends AbstractCutsceneMarker<TestCutscene> {

    private static class Die extends AbstractCutsceneEvent<AbstractCutsceneMarker<TestCutscene>> {
        
        public Die(long i) {
            super(i);
        }
        
        public void run(AbstractCutsceneMarker<TestCutscene> cutsceneMarker, long time) {
            MIENCRAP3MINERAT.LOGGER.info("DIES");
            
            // -1028 40 -1055
            cutsceneMarker.dis().explode();
            cutsceneMarker.discard();
        }

    }    

    private static class HelloWorld extends AbstractCutsceneEvent<AbstractCutsceneMarker<TestCutscene>> {
        
        public HelloWorld(long i) {
            super(i);
        }
        
        public void run(AbstractCutsceneMarker<TestCutscene> cutsceneMarker, long time) {
            MIENCRAP3MINERAT.LOGGER.info(String.valueOf(time));
        }

    }    

    public TestCutscene(final EntityType<?> type, final Level level) {
		super(type, level);
	}

	public TestCutscene(Level world) {
		super(ModEntityTypes.TEST_CUTSCENE, world);
	}

    public void explode() {
        if (level()instanceof ServerLevel serverLevel) {
            serverLevel.explode(this, this.getX(), this.getY(), this.getZ(), 3.0f, ExplosionInteraction.TNT);
        }
    }

    List<AbstractCutsceneEvent<AbstractCutsceneMarker<TestCutscene>>> script = Arrays.asList(
        new HelloWorld(0),
        new Die(100)
    );
    public List<AbstractCutsceneEvent<AbstractCutsceneMarker<TestCutscene>>> getScript() {
        return script;
    }

    public TestCutscene dis() {
        return this;
    }
}

package gro.weirdshit.miencrap3minerat.entity;

import java.util.List;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import gro.weirdshit.miencrap3minerat.entity.cutscenes.AbstractCutsceneEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Marker;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public abstract class AbstractCutsceneMarker<THIS extends AbstractCutsceneMarker<THIS>> extends Marker {
    
	public AbstractCutsceneMarker(final EntityType<?> type, final Level level) {
		super(type, level);
		this.noPhysics = true;
	}

    public abstract List<AbstractCutsceneEvent<AbstractCutsceneMarker<THIS>>> getScript();
    public long born;

    public void tick() {
        super.tick();        
		if (!(level() instanceof ServerLevel serverLevel)) return;
            
        if (this.born == 0) this.born = serverLevel.getGameTime();

        List<AbstractCutsceneEvent<AbstractCutsceneMarker<THIS>>> script = getScript();
        
        int l = 0, r = script.size();
        long time = serverLevel.getGameTime() - born;

        while (r - l > 1) {
            int m = l + (r - l) / 2;

            if (script.get(m).i > time) r = m;
            else l = m;
        }

        long i = script.get(l).i;
        script.get(l).run(this, time - i);

    }

	@Override
	protected void addAdditionalSaveData(final ValueOutput output) {
		super.addAdditionalSaveData(output);
		output.putLong("born", this.born);
	}

	@Override
	protected void readAdditionalSaveData(final ValueInput input) {
		super.readAdditionalSaveData(input);
		this.born = input.getLongOr("born", 0);
	}

}

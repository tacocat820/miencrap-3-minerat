package gro.weirdshit.miencrap3minerat.entity.cutscenes;

import gro.weirdshit.miencrap3minerat.entity.AbstractCutsceneMarker;

public abstract class AbstractCutsceneEvent<T extends AbstractCutsceneMarker<?>> {
    public long i;
    public AbstractCutsceneEvent(long i) {
        this.i = i;
    }
    
    public abstract void run(T cutsceneMarker, long tick); 
}

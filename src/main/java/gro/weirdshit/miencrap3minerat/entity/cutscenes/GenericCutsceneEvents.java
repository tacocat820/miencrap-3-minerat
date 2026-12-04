package gro.weirdshit.miencrap3minerat.entity.cutscenes;

import gro.weirdshit.miencrap3minerat.entity.AbstractCutsceneMarker;

public class GenericCutsceneEvents {
    public static class Kys extends AbstractCutsceneEvent<AbstractCutsceneMarker<?>> {
        
        public Kys(long i) {
            super(i);
        }
        
        public void run(AbstractCutsceneMarker<?> cutsceneMarker, long time) {
            cutsceneMarker.discard();
        }

    }    
}

package gro.weirdshit.miencrap3minerat.client.special;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import gro.weirdshit.miencrap3minerat.client.transitions.overlay_transitions.OverlayTransition.OverlayTransitionDirection;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.util.ARGB;
import net.minecraft.util.Util;

public class OnscreenMessage {
    public static String msg = "";
    public static int r = 0;
    public static int g = 0;
    public static int b = 0;

    public static float x = 0;
    public static float y = 0;
    
    public static long until = 0;
    
    public static void draw(GuiGraphicsExtractor graphics) {

        if (until < Util.getMillis()) return;

        graphics.text(
            Minecraft.getInstance().font, 
            msg, 
            (int)(graphics.guiWidth() * x), 
            (int)(graphics.guiHeight() * y), 
            ARGB.color(255, r, g, b));
        
    }
    
    public static void set(
        String trans, 
        int new_r, int new_g, int new_b,
        float new_x, float new_y, 
        long duration
    ) {
        
        msg = I18n.get(trans);

        r = new_r; g = new_g; b = new_b; 
        x = new_x; y = new_y;

        until = Util.getMillis() + duration;

    }

}

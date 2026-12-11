package gro.weirdshit.miencrap3minerat.client.skyboxes.meta;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import gro.weirdshit.miencrap3minerat.client.skyboxes.Skybox;
import gro.weirdshit.miencrap3minerat.client.special.RenderedBox;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;

public class M4mSkybox extends Skybox {

    public static int progress;

    RenderedBox trump = new RenderedBox(new RenderedBox.Texture("textures/etc/trump.png"));

    public M4mSkybox() {
        super(Identifier.fromNamespaceAndPath(MIENCRAP3MINERAT.MOD_ID, "textures/sky/overworld_day_2.png"));
    }

    double blend(double t) {
        if (t <= 0.5f)
            return 2.0 * t * t;
        t -= 0.5;
        return 2.0 * t * (1.0 - t) + 0.5;
    }

    public void additionalDrawing(LevelRenderContext context) {

        float x = -1020;
        float y = 45;
        float z = -1054;
        float s = 3.0f;
        float zs = 1.0f;

        if (progress != 0 && progress < 500) ++progress;
        double b = blend(Math.abs((double)progress) / 500.0);

        s *= b;
        zs *= b;

        trump.renderAndDraw(context, getPipeline(), 
            x - s, y - s, z - zs, 
            x + s, y + s, z + zs, 
            1.0f, 1.0f, 1.0f, 0.5f);
    }


} 

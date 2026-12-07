package gro.weirdshit.miencrap3minerat.client.skyboxes.meta;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import gro.weirdshit.miencrap3minerat.client.skyboxes.Skybox;
import gro.weirdshit.miencrap3minerat.client.special.RenderedBox;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.resources.Identifier;

public class M4mSkybox extends Skybox {

    RenderedBox trump = new RenderedBox(new RenderedBox.Texture("textures/etc/trump.png"));

    public M4mSkybox() {
        super(Identifier.fromNamespaceAndPath(MIENCRAP3MINERAT.MOD_ID, "textures/sky/overworld_day_2.png"));
    }

    public void additionalDrawing(LevelRenderContext context) {
        trump.renderAndDraw(context, getPipeline(), 
            0, 0, 0, 
            10, 10, 10, 
            1.0f, 1.0f, 1.0f, 0.5f);
    }


} 

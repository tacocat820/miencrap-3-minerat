package gro.weirdshit.miencrap3minerat.client.entity.classes;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import gro.weirdshit.miencrap3minerat.client.entity.MobRenderInterface;
import gro.weirdshit.miencrap3minerat.client.entity.ModEntityModelLayers;
import gro.weirdshit.miencrap3minerat.entity.ModEntityTypes;
import gro.weirdshit.miencrap3minerat.entity.Puffercopter;
import gro.weirdshit.miencrap3minerat.entity.Toilet;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.AnimationState;

public class ToiletRenderer extends MobRenderInterface {

    public static class Model extends EntityModel<RenderState> {
	
        // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
        private final ModelPart body;
        private final ModelPart seat;
        private final ModelPart b;

        public Model(ModelPart root) {
            super(root);
            this.body = root.getChild("body");
            this.seat = this.body.getChild("seat");
            this.b = this.body.getChild("b");
        }

        static double blend(double t) {
            if (t <= 0.5)
                return 2.0 * t * t;
            t -= 0.5;
            return 2.0 * t * (1.0 - t) + 0.5;
        }

        public static LayerDefinition getTexturedModelData() {
        	MeshDefinition meshdefinition = new MeshDefinition();
            PartDefinition partdefinition = meshdefinition.getRoot();

            PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(54, 17).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
            .texOffs(0, 0).addBox(-8.0F, -31.0F, -19.0F, 16.0F, 31.0F, 11.0F, new CubeDeformation(0.0F))
            .texOffs(0, 60).addBox(5.0F, -16.0F, -8.0F, 3.0F, 8.0F, 16.0F, new CubeDeformation(0.0F))
            .texOffs(70, 57).addBox(-5.0F, -16.0F, -8.0F, 10.0F, 8.0F, 3.0F, new CubeDeformation(0.0F))
            .texOffs(38, 60).addBox(-8.0F, -16.0F, -8.0F, 3.0F, 8.0F, 13.0F, new CubeDeformation(0.0F))
            .texOffs(60, 46).addBox(-8.0F, -16.0F, 5.0F, 13.0F, 8.0F, 3.0F, new CubeDeformation(0.0F))
            .texOffs(60, 33).addBox(-5.0F, -13.0F, -6.0F, 10.0F, 2.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

            PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(54, 0).addBox(-8.0F, -6.0F, 0.0F, 16.0F, 6.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7854F, 0.0F, 0.0F));

            PartDefinition seat = body.addOrReplaceChild("seat", CubeListBuilder.create().texOffs(0, 42).addBox(-7.0F, -2.0F, 0.0F, 14.0F, 2.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -16.0F, -8.0F));

            PartDefinition b = body.addOrReplaceChild("b", CubeListBuilder.create().texOffs(70, 68).addBox(-4.0F, -2.0F, -2.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, -31.0F, -13.0F));

            return LayerDefinition.create(meshdefinition, 128, 128);
        }

        @Override
        public void setupAnim(RenderState state) {
            super.setupAnim(state);

            float limbSwingAmplitude = state.walkAnimationSpeed;
            float limbSwingAnimationProgress = state.walkAnimationPos;
            
            this.seat.xRot = Mth.cos(limbSwingAnimationProgress * 1.5f + Mth.PI) * 0.5f * limbSwingAmplitude;
            this.body.xRot = Mth.cos(limbSwingAnimationProgress * 1.5f + Mth.PI) * 0.5f * limbSwingAmplitude;
            this.body.x += Mth.cos(limbSwingAnimationProgress * 1.5f + Mth.PI) * 7.5f * limbSwingAmplitude;


            float b = (float)blend(state.pregnancyAnimation * 3.14 / 2.0);
            this.seat.xRot += b;

            if (state.passengers) this.seat.xRot = 2.0f;
        }
    }
    public static class EntityRenderer extends MobRenderer<Toilet, RenderState, Model> {
        private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(MIENCRAP3MINERAT.MOD_ID, "textures/entity/toilet.png");

        public EntityRenderer(EntityRendererProvider.Context context) {
            super(context, new Model(context.bakeLayer(ModEntityModelLayers.TOILET)), 0.375f); // 0.375 shadow radius
        }

        @Override
        public RenderState createRenderState() {
            return new RenderState();
        }

        @Override
        public void extractRenderState(Toilet entity, RenderState state, float tickProgress) {
            super.extractRenderState(entity, state, tickProgress);

            long pregnancy = entity.level().getGameTime() - entity.getLastPregnancy();
            if (pregnancy > 500) {
                state.pregnancyAnimation = 1.0;
            } else {
                state.pregnancyAnimation = ((double)pregnancy + Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(true)) / 500.0;
            }
            
            if (entity.getPassengers().size() > 0) state.passengers = true; 
            else state.passengers = false;
        }

        @Override
        public Identifier getTextureLocation(RenderState state) {
            return TEXTURE;
        }
    }

    public static class RenderState extends LivingEntityRenderState {
        
        double pregnancyAnimation = 0.0;
        boolean passengers = false;
    }

    public static void register(ModelLayerLocation location) {

		ModelLayerRegistry.registerModelLayer(location, Model::getTexturedModelData);
		EntityRenderers.register(ModEntityTypes.TOILET, EntityRenderer::new);
    }
}

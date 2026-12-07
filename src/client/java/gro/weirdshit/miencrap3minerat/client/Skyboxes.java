package gro.weirdshit.miencrap3minerat.client;

import java.util.OptionalDouble;
import java.util.OptionalInt;

import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryUtil;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import gro.weirdshit.miencrap3minerat.client.skyboxes.ConvoSkybox;
import gro.weirdshit.miencrap3minerat.client.skyboxes.EndSkybox;
import gro.weirdshit.miencrap3minerat.client.skyboxes.MetaSkybox;
import gro.weirdshit.miencrap3minerat.client.skyboxes.NetherSkybox;
import gro.weirdshit.miencrap3minerat.client.skyboxes.OverworldSkybox;
import gro.weirdshit.miencrap3minerat.client.skyboxes.HeavenSkybox;
import gro.weirdshit.miencrap3minerat.client.skyboxes.Pipelines;
import gro.weirdshit.miencrap3minerat.client.skyboxes.PostNetherOverworldSkybox;
import gro.weirdshit.miencrap3minerat.client.skyboxes.Skybox;
import gro.weirdshit.miencrap3minerat.client.skyboxes.meta.M4mSkybox;
import gro.weirdshit.miencrap3minerat.client.special.ClientWtf;
import gro.weirdshit.miencrap3minerat.etc.SynchedEventIDMixinInterface;
import gro.weirdshit.miencrap3minerat.client.skyboxes.OperaSkybox;
import gro.weirdshit.miencrap3minerat.client.skyboxes.OrangeSkybox;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionContext;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MappableRingBuffer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.phys.Vec3;

public class Skyboxes {

    private static final Skybox TEST_SKYBOX = new Skybox(Identifier.fromNamespaceAndPath("miencrap3minerat", "textures/sky/overworld_day_2.png"));
    
	private static final Skybox OVERWORLD_SKYBOX = new OverworldSkybox();
	private static final Skybox NETHER_SKYBOX = new NetherSkybox();
	private static final Skybox HEAVEN_SKYBOX = new HeavenSkybox();
	private static final Skybox END_SKYBOX = new EndSkybox();
	private static final Skybox META_SKYBOX = new MetaSkybox();
	private static final Skybox OPERA_SKYBOX = new OperaSkybox();
	private static final Skybox CONVO_SKYBOX = new ConvoSkybox();
	private static final Skybox ORANGE_SKYBOX = new OrangeSkybox();
	private static final Skybox POST_NETHER_OVERWORLD_SKYBOX = new PostNetherOverworldSkybox();
	
	private static final Skybox META_M4M_SKYBOX = new M4mSkybox();

	public static final Identifier META_DIMENSION = Identifier.fromNamespaceAndPath(MIENCRAP3MINERAT.MOD_ID, "meta");
	public static final Identifier OPERA_DIMENSION = Identifier.fromNamespaceAndPath(MIENCRAP3MINERAT.MOD_ID, "opera"); 
	public static final Identifier CONVO_DIMENSION = Identifier.fromNamespaceAndPath(MIENCRAP3MINERAT.MOD_ID, "convo"); 
	public static final Identifier ORANGE_DIMENSION = Identifier.fromNamespaceAndPath(MIENCRAP3MINERAT.MOD_ID, "orange"); 
	public static final Identifier HEAVEN_DIMENSION = Identifier.fromNamespaceAndPath(MIENCRAP3MINERAT.MOD_ID, "heaven"); 

    @SuppressWarnings("unchecked")
    private static <T extends Skybox> T getCurrentMetaSkybox() {
		Player p = (Player)Minecraft.getInstance().player;
		SynchedEventIDMixinInterface seidmi = (SynchedEventIDMixinInterface)(Object)p;;
		
		
		switch (seidmi.getCurrentEventID()) {
			case "miencrap4minerat": return (T)META_M4M_SKYBOX;
			case "backrooms": return (T)POST_NETHER_OVERWORLD_SKYBOX;
			default: return (T)META_SKYBOX;
		}
	}

    @SuppressWarnings("unchecked")
    private static <T extends Skybox> T getCurrentSkybox() {
		Identifier dimension = Minecraft.getInstance().player.level().dimension().identifier();
		//MIENCRAP3MINERAT.LOGGER.info(dimension.toString());
		//TODO: igduiqwdhuqgdqh

		if (dimension.equals(BuiltinDimensionTypes.OVERWORLD.identifier())) {
			if (ClientWtf.wtf == 100) return (T)POST_NETHER_OVERWORLD_SKYBOX;
			return (T)OVERWORLD_SKYBOX;
		} else if (dimension.equals(BuiltinDimensionTypes.NETHER.identifier())) {
			return (T)NETHER_SKYBOX;
		} else if (dimension.equals(BuiltinDimensionTypes.END.identifier())) {
			return (T)END_SKYBOX;
		} else if (dimension.equals(META_DIMENSION)) {
			return getCurrentMetaSkybox();
		} else if (dimension.equals(OPERA_DIMENSION)) {
			return (T)OPERA_SKYBOX;
		} else if (dimension.equals(CONVO_DIMENSION)) {
			return (T)CONVO_SKYBOX;
		} else if (dimension.equals(ORANGE_DIMENSION)) {
			return (T)ORANGE_SKYBOX;
		} else if (dimension.equals(HEAVEN_DIMENSION)) {
			return (T)HEAVEN_SKYBOX;
		}
        return (T)TEST_SKYBOX;
    }

    private static SkyboxState skyboxState;
    private static final ByteBufferBuilder ALLOCATOR = new ByteBufferBuilder(RenderType.SMALL_BUFFER_SIZE);
    private static final Vector3f MODEL_OFFSET = new Vector3f();
    private static final Matrix4f TEXTURE_MATRIX = new Matrix4f();

    private static BufferBuilder buffer;
    private static MappableRingBuffer vertexBuffer;

    public record SkyboxState(
        double aX, double aY, double aZ,
        double bX, double bY, double bZ
    ) {}

    public static void extractSkyboxState(LevelExtractionContext context) {
		skyboxState = getCurrentSkybox().extractSkyboxState(context);
    }

    public static void renderAndDrawSkybox(LevelRenderContext context) {
        renderSkybox(context);
        drawFilledThroughWalls(Minecraft.getInstance(), Pipelines.SKYBOX_DEFAULT_PIPELINE);

		getCurrentSkybox().additionalDrawing(context);
    }

    public static void renderSkybox(LevelRenderContext context) {
        if (skyboxState == null) return;
        getCurrentSkybox().tick();

        PoseStack matrices = context.poseStack();
        Vec3 cam = context.levelState().cameraRenderState.pos;

        matrices.pushPose();
        matrices.translate(-cam.x, -cam.y, -cam.z);

        if (buffer == null) {
            buffer = new BufferBuilder(ALLOCATOR, Pipelines.SKYBOX_DEFAULT_PIPELINE.getVertexFormatMode(), Pipelines.SKYBOX_DEFAULT_PIPELINE.getVertexFormat());
        }

        renderFilledBox(matrices.last().pose(), buffer, 
            (float)skyboxState.aX, (float)skyboxState.aY, (float)skyboxState.aZ, 
            (float)skyboxState.bX, (float)skyboxState.bY, (float)skyboxState.bZ, 
            1.0f, 1.0f, 1.0f, 0.5f);
        
        matrices.popPose();
    }

    private static void renderFilledBox(Matrix4fc positionMatrix, BufferBuilder buffer, float minX, float minY, float minZ, float maxX, float maxY, float maxZ, float red, float green, float blue, float alpha) {
        // Front Face
		buffer.addVertex(positionMatrix, minX, minY, maxZ).setColor(red, green, blue, alpha).setUv(0f, 0f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, maxX, minY, maxZ).setColor(red, green, blue, alpha).setUv(1f, 0f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, maxX, maxY, maxZ).setColor(red, green, blue, alpha).setUv(1f, 1f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, minX, maxY, maxZ).setColor(red, green, blue, alpha).setUv(0f, 1f).setUv2(0, 0);

		// Back face
		buffer.addVertex(positionMatrix, maxX, minY, minZ).setColor(red, green, blue, alpha).setUv(0f, 0f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, minX, minY, minZ).setColor(red, green, blue, alpha).setUv(1f, 0f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, minX, maxY, minZ).setColor(red, green, blue, alpha).setUv(1f, 1f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, maxX, maxY, minZ).setColor(red, green, blue, alpha).setUv(0f, 1f).setUv2(0, 0);

		// Left face
		buffer.addVertex(positionMatrix, minX, minY, minZ).setColor(red, green, blue, alpha).setUv(0f, 0f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, minX, minY, maxZ).setColor(red, green, blue, alpha).setUv(1f, 0f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, minX, maxY, maxZ).setColor(red, green, blue, alpha).setUv(1f, 1f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, minX, maxY, minZ).setColor(red, green, blue, alpha).setUv(0f, 1f).setUv2(0, 0);

		// Right face
		buffer.addVertex(positionMatrix, maxX, minY, maxZ).setColor(red, green, blue, alpha).setUv(0f, 0f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, maxX, minY, minZ).setColor(red, green, blue, alpha).setUv(1f, 0f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, maxX, maxY, minZ).setColor(red, green, blue, alpha).setUv(1f, 1f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, maxX, maxY, maxZ).setColor(red, green, blue, alpha).setUv(0f, 1f).setUv2(0, 0);

		// Top face
		buffer.addVertex(positionMatrix, minX, maxY, maxZ).setColor(red, green, blue, alpha).setUv(0f, 0f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, maxX, maxY, maxZ).setColor(red, green, blue, alpha).setUv(1f, 0f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, maxX, maxY, minZ).setColor(red, green, blue, alpha).setUv(1f, 1f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, minX, maxY, minZ).setColor(red, green, blue, alpha).setUv(0f, 1f).setUv2(0, 0);

		// Bottom face
		buffer.addVertex(positionMatrix, minX, minY, minZ).setColor(red, green, blue, alpha).setUv(0f, 0f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, maxX, minY, minZ).setColor(red, green, blue, alpha).setUv(1f, 0f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, maxX, minY, maxZ).setColor(red, green, blue, alpha).setUv(1f, 1f).setUv2(0, 0);
		buffer.addVertex(positionMatrix, minX, minY, maxZ).setColor(red, green, blue, alpha).setUv(0f, 1f).setUv2(0, 0);
    }

    private static void drawFilledThroughWalls(Minecraft client, @SuppressWarnings("SameParameterValue") RenderPipeline pipeline) {
		// Build the buffer
		MeshData builtBuffer = buffer.buildOrThrow();
		MeshData.DrawState drawParameters = builtBuffer.drawState();
		VertexFormat format = drawParameters.format();

		GpuBuffer vertices = upload(drawParameters, format, builtBuffer);

		draw(client, pipeline, builtBuffer, drawParameters, vertices, format);

		// Rotate the vertex buffer so we are less likely to use buffers that the GPU is using
		vertexBuffer.rotate();
		buffer = null;
	}
    private static GpuBuffer upload(MeshData.DrawState drawParameters, VertexFormat format, MeshData builtBuffer) {
		// Calculate the size needed for the vertex buffer
		int vertexBufferSize = drawParameters.vertexCount() * format.getVertexSize();

		// Initialize or resize the vertex buffer as needed
		if (vertexBuffer == null || vertexBuffer.size() < vertexBufferSize) {
			if (vertexBuffer != null) {
				vertexBuffer.close();
			}

			vertexBuffer = new MappableRingBuffer(() -> "miencrap 3 minerat example render pipeline", GpuBuffer.USAGE_VERTEX | GpuBuffer.USAGE_MAP_WRITE, vertexBufferSize);
		}

		// Copy vertex data into the vertex buffer
		CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();

		try (GpuBuffer.MappedView mappedView = commandEncoder.mapBuffer(vertexBuffer.currentBuffer().slice(0, builtBuffer.vertexBuffer().remaining()), false, true)) {
			MemoryUtil.memCopy(builtBuffer.vertexBuffer(), mappedView.data());
		}

		return vertexBuffer.currentBuffer();
	}

    private static void draw(Minecraft client, RenderPipeline pipeline, MeshData builtBuffer, MeshData.DrawState drawParameters, GpuBuffer vertices, VertexFormat format) {
		GpuBuffer indices;
		VertexFormat.IndexType indexType;
        getCurrentSkybox().preRenderPass();

		if (pipeline.getVertexFormatMode() == VertexFormat.Mode.QUADS) {
			// Sort the quads if there is translucency
			builtBuffer.sortQuads(ALLOCATOR, RenderSystem.getProjectionType().vertexSorting());
			// Upload the index buffer
			indices = pipeline.getVertexFormat().uploadImmediateIndexBuffer(builtBuffer.indexBuffer());
			indexType = builtBuffer.drawState().indexType();
		} else {
			// Use the general shape index buffer for non-quad draw modes
			RenderSystem.AutoStorageIndexBuffer shapeIndexBuffer = RenderSystem.getSequentialBuffer(pipeline.getVertexFormatMode());
			indices = shapeIndexBuffer.getBuffer(drawParameters.indexCount());
			indexType = shapeIndexBuffer.type();
		}

		// Actually execute the draw
		GpuBufferSlice dynamicTransforms = RenderSystem.getDynamicUniforms()
				.writeTransform(RenderSystem.getModelViewMatrix(), getCurrentSkybox().getColorModulator(), MODEL_OFFSET, TEXTURE_MATRIX);
		try (RenderPass renderPass = RenderSystem.getDevice()
				.createCommandEncoder()
				.createRenderPass(() -> "miencrap3minerat example render pipeline rendering", client.getMainRenderTarget().getColorTextureView(), OptionalInt.empty(), client.getMainRenderTarget().getDepthTextureView(), OptionalDouble.empty())) {
			renderPass.setPipeline(getCurrentSkybox().getPipeline());

			RenderSystem.bindDefaultUniforms(renderPass);
			renderPass.setUniform("DynamicTransforms", dynamicTransforms);

			// Bind texture if applicable:
			// Sampler0 is used for texture inputs in vertices
			// renderPass.bindTexture("Sampler0", textureSetup.texure0(), textureSetup.sampler0());

			renderPass.setIndexBuffer(indices, indexType);
            renderPass.bindTexture("Sampler0", getCurrentSkybox().getTexture().getTextureView(), getCurrentSkybox().getTexture().getSampler());
			renderPass.setVertexBuffer(0, vertices);

            getCurrentSkybox().renderPasses(renderPass);

			// The base vertex is the starting index when we copied the data into the vertex buffer divided by vertex size
			//noinspection ConstantValue
			renderPass.drawIndexed(0 / format.getVertexSize(), 0, drawParameters.indexCount(), 1);
		}

		builtBuffer.close();
	}
}

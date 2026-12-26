package gro.weirdshit.miencrap3minerat.block;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import gro.weirdshit.miencrap3minerat.block.classes.SpecificBlissPcBlockEntity;
import gro.weirdshit.miencrap3minerat.block.classes.SpecificCTable2BlockEntity;
import gro.weirdshit.miencrap3minerat.block.classes.SpecificGeometryPcBlockEntity;
import gro.weirdshit.miencrap3minerat.block.classes.SpecificPanGhastBlockEntity;
import gro.weirdshit.miencrap3minerat.block.classes.SpecificPipeBombBlock;
import gro.weirdshit.miencrap3minerat.block.classes.SpecificStaticBlockEntity;
import gro.weirdshit.miencrap3minerat.block.classes.SpecificWatercoolerBlockEntity;
import gro.weirdshit.miencrap3minerat.block.classes.SpecificXpGlassBlockEntity;
import gro.weirdshit.miencrap3minerat.block.classes.TheBackroomsPortalBlock;
import gro.weirdshit.miencrap3minerat.block.classes.TheBasketBlock;
import gro.weirdshit.miencrap3minerat.block.classes.TheConnectedXpGlassBlock;
import gro.weirdshit.miencrap3minerat.block.classes.TheLavaWaveBlock;
import gro.weirdshit.miencrap3minerat.block.classes.TheLiquidMatrix;
import gro.weirdshit.miencrap3minerat.block.classes.TheMatrixBlock;
import gro.weirdshit.miencrap3minerat.block.classes.TheMicrowaveBlock;
import gro.weirdshit.miencrap3minerat.block.classes.TheNotSky;
import gro.weirdshit.miencrap3minerat.block.classes.ThePlateBlock;
import gro.weirdshit.miencrap3minerat.block.classes.ThePoolroomsWindow;
import gro.weirdshit.miencrap3minerat.block.classes.TheWaveBlock;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {
  public static final BlockEntityType<SpecificWatercoolerBlockEntity> WATERCOOLER_BLOCK_ENTITY_TYPE =
  register("counter", SpecificWatercoolerBlockEntity::new, ModBlocks.WATERCOOLER.block);

  public static final BlockEntityType<SpecificPanGhastBlockEntity> PAN_GHAST_ENTITY_TYPE =
  register("pan_ghast", SpecificPanGhastBlockEntity::new, ModBlocks.PAN_GHAST.block);

  public static final BlockEntityType<SpecificStaticBlockEntity> STATIC_ENTITY_TYPE =
  register("static", SpecificStaticBlockEntity::new, ModBlocks.STATIC.block);

  public static final BlockEntityType<SpecificBlissPcBlockEntity> BLISS_PC_ENTITY_TYPE =
  register("bliss_pc", SpecificBlissPcBlockEntity::new, ModBlocks.BLISS_PC.block);

  public static final BlockEntityType<SpecificGeometryPcBlockEntity> GEOMETRY_PC_ENTITY_TYPE =
  register("geometry_pc", SpecificGeometryPcBlockEntity::new, ModBlocks.GEOMETRY_PC.block);

  public static final BlockEntityType<SpecificCTable2BlockEntity> CRAFTING_TABLE_2_ENTITY =
  register("crafting_table_2", SpecificCTable2BlockEntity::new, ModBlocks.CRAFTING_TABLE_2.block);

  public static final BlockEntityType<TheBasketBlock.BlockEnt> BASKET_ENTITY_TYPE =
  register("basket", TheBasketBlock.BlockEnt::new, ModBlocks.BASKET.block);

  public static final BlockEntityType<ThePlateBlock.BlockEnt> PLATE_ENTITY_TYPE =
  register("plate", ThePlateBlock.BlockEnt::new, ModBlocks.DINNER_PLATE.block);

  public static final BlockEntityType<ThePlateBlock.BlockEnt> TAPE_PLAYER_ENTITY_TYPE =
  register("tape_player", ThePlateBlock.BlockEnt::new, ModBlocks.TAPE_PLAYER.block);

  public static final BlockEntityType<TheMicrowaveBlock.BlockEnt> MICROWAVE_ENTITY_TYPE =
  register("microwave", TheMicrowaveBlock.BlockEnt::new, ModBlocks.MICROWAVE.block);

  public static final BlockEntityType<SpecificPipeBombBlock.BlockEnt> PIPE_BOMB_ENTITY_TYPE =
  register("pipe_bomb", SpecificPipeBombBlock.BlockEnt::new, ModBlocks.PIPE_BOMB.block);


  public static final BlockEntityType<SpecificXpGlassBlockEntity> XP_GLASS_ENTITY_TYPE =
  register("xp_glass", SpecificXpGlassBlockEntity::new, ModBlocks.XP_GLASS.block);

  public static final BlockEntityType<TheConnectedXpGlassBlock.BlockEntity> CONNECTED_XP_GLASS_ENTITY_TYPE =
  register("connected_xp_glass", TheConnectedXpGlassBlock.BlockEntity::new, ModBlocks.CONNECTED_XP_GLASS.block);

  public static final BlockEntityType<TheMatrixBlock.BlockEntity> MATRIX_ENTITY_TYPE =
  register("matrix_block", TheMatrixBlock.BlockEntity::new, ModBlocks.MATRIX_BLOCK.block);

  public static final BlockEntityType<TheWaveBlock.BlockEntity> WAVE_BLOCK_ENTITY_TYPE =
  register("wave_block", TheWaveBlock.BlockEntity::new, ModBlocks.WAVE_BLOCK.block);

  public static final BlockEntityType<TheLiquidMatrix.BlockEntity> LIQUID_MATRIX_BLOCK_ENTITY_TYPE =
  register("liquid_matrix", TheLiquidMatrix.BlockEntity::new, ModBlocks.LIQUID_MATRIX.block);

  public static final BlockEntityType<TheLavaWaveBlock.BlockEntity> LAVA_WAVE_BLOCK_ENTITY_TYPE =
  register("lava_wave_block", TheLavaWaveBlock.BlockEntity::new, ModBlocks.LAVA_WAVES.block);

  public static final BlockEntityType<TheBackroomsPortalBlock.BlockEntity> BACKROOMS_PORTAL_ENTITY_TYPE =
  register("backrooms_portal", TheBackroomsPortalBlock.BlockEntity::new, ModBlocks.BACKROOMS_PORTAL.block);

  public static final BlockEntityType<ThePoolroomsWindow.BlockEntity> POOLROOMS_WINDOW_ENTITY_TYPE =
  register("poolrooms_window", ThePoolroomsWindow.BlockEntity::new, ModBlocks.POOLROOMS_WINDOW.block);

  public static final BlockEntityType<TheNotSky.BlockEntity> NOT_SKY_ENTITY_TYPE =
  register("not_sky", TheNotSky.BlockEntity::new, ModBlocks.NOT_SKY.block);
  

  private static <T extends BlockEntity> BlockEntityType<T> register(
    String name,
    FabricBlockEntityTypeBuilder.Factory<? extends T> entityFactory,
    Block... blocks
  ) {
    Identifier id = Identifier.fromNamespaceAndPath(MIENCRAP3MINERAT.MOD_ID, name);
    return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id, FabricBlockEntityTypeBuilder.<T>create(entityFactory, blocks).build());
  }


  public static void generate() {}
}

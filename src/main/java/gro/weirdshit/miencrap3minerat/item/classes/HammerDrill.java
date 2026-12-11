package gro.weirdshit.miencrap3minerat.item.classes;

import java.util.Collection;
import java.util.Optional;

import gro.weirdshit.miencrap3minerat.ModRegistry;
import gro.weirdshit.miencrap3minerat.block.classes.MiniBlocksBlock;
import gro.weirdshit.miencrap3minerat.etc.Helpers;
import gro.weirdshit.miencrap3minerat.net.classes.HammerDrillPayload;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class HammerDrill extends Item {

    public HammerDrill(Properties properties) {
        super(properties);
    }
    
    @Override
    public InteractionResult use(final Level level, final Player player_user, final InteractionHand hand) {

        Vec3 clickloc = player_user.position();
        BlockPos pos = BlockPos.containing(clickloc);

        if (level instanceof ServerLevel serverlevel) {
            Collection<ServerPlayer> players = PlayerLookup.around(serverlevel, player_user.getPosition(0.0f), 24.0);
            //"DRRRRRRRRRRRRDRRDRRDRDRRDR"
            for (ServerPlayer player : players) {
                float pwer = Math.max(0.0f, 2.0f - player.distanceTo(player_user) / 10.0f);
                HammerDrillPayload payload = new HammerDrillPayload( pwer/11f, pwer, pos, clickloc );
                ServerPlayNetworking.send(player, payload);
            }
        }

        return InteractionResult.PASS;
    }

    @Override
    public InteractionResult useOn(final UseOnContext context) {
        // this.use(context.getLevel(), context.getPlayer(), context.getHand());

        Level level = context.getLevel();
        Player player_user = context.getPlayer();
        BlockPos pos = context.getClickedPos();
        Vec3 clickloc = context.getClickLocation();
        //new Vec3(Helpers.getParticlePosB(),Helpers.getParticlePosB(),Helpers.getParticlePosB())

        BlockState bstate = level.getBlockState(pos);
        Block clickedBlock = bstate.getBlock();

        //special eeffects
        if (level instanceof ServerLevel serverlevel) {
            Collection<ServerPlayer> players = PlayerLookup.around(serverlevel, clickloc, 27.0);
            //"DRRRRRRRRRRRRDRRDRRDRDRRDR"
            for (ServerPlayer player : players) {
                float pwer = (float) Math.max(0.0f, 2.0f - player.position().distanceTo(clickloc) / 10.0f);
                HammerDrillPayload payload = new HammerDrillPayload( pwer/1.1f, pwer, pos, clickloc );
                ServerPlayNetworking.send(player, payload);
            }
        }
        /////

        if (!(clickedBlock instanceof MiniBlocksBlock)) {
            Optional<Block> miniblocks = ModRegistry.MINIBLOCKS.get(clickedBlock);
            if (miniblocks.isPresent()) {
                level.setBlock(pos, miniblocks.get().defaultBlockState(), MiniBlocksBlock.UPDATE_ALL);
                bstate = level.getBlockState(pos); //update the blockstate
                //
            } else {
                return InteractionResult.SUCCESS;
            }
        }

        Vec3 offset = new Vec3(0f,0f,0f);
        GameType gamemode = context.getPlayer().gameMode();
        ItemStack drop = new ItemStack(bstate.getBlock().asItem(), 1);
        //5 times
        for (int i = 0; i < 5; i++) {
            Vec3 clickloc_2 = clickloc.add(offset);

            Vec3i minipos = MiniBlocksBlock.getMiniXYZ(pos, clickloc_2, context.getClickedFace().getOpposite());
            boolean success = MiniBlocksBlock.removeOneMiniblock(level, bstate, pos, minipos);
            //
            if (!level.isClientSide() && success) {
                if ( gamemode == GameType.SURVIVAL) { //tsssssssss
                    ItemEntity itemEntity = new ItemEntity(level, clickloc_2.x, clickloc_2.y, clickloc_2.z, drop);
                    level.addFreshEntity(itemEntity);
                }
            }

            offset = new Vec3(Helpers.getParticlePosB(),Helpers.getParticlePosB(),Helpers.getParticlePosB()); //
        }


        return InteractionResult.SUCCESS;
    }
}

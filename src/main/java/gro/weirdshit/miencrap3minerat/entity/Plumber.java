package gro.weirdshit.miencrap3minerat.entity;

import java.util.OptionalInt;

import org.jetbrains.annotations.Nullable;

import gro.weirdshit.miencrap3minerat.ModSounds;
import gro.weirdshit.miencrap3minerat.block.ModBlocks;
import gro.weirdshit.miencrap3minerat.item.ModItems;
import gro.weirdshit.miencrap3minerat.menu.classes.PlumberMenu;
import gro.weirdshit.miencrap3minerat.net.classes.PlumberOffersPayload;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.Merchant;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;

public class Plumber extends PathfinderMob implements Merchant {
	
	private @Nullable Player tradingPlayer;
	public Plumber(Level world) {
		this(ModEntityTypes.PLUMBER, world);
	}

	public static MerchantOffers offers = null;

	public static MerchantOffers generateOffers() {
		MerchantOffers merchantOffers = new MerchantOffers();
		merchantOffers.add(new MerchantOffer(new ItemCost(ModItems.WRENCH.item), new ItemStack(ModItems.PLOMBIR.item, 12), 99999, 10, 1.0f));
		merchantOffers.add(new MerchantOffer(new ItemCost(ModItems.BLUE_TAPE.item, 32), new ItemStack(ModItems.PLUNGER.item), 99999, 10, 1.0f));
		merchantOffers.add(new MerchantOffer(new ItemCost(ModBlocks.METAL_PIPE.item, 12), new ItemStack(ModBlocks.LUMBER.item, 64), 99999, 10, 1.0f));
		merchantOffers.add(new MerchantOffer(new ItemCost(ModBlocks.PIPE_BOMB.item, 1), new ItemStack(ModBlocks.LUMBER.item, 64), 99999, 10, 1.0f));
		
		merchantOffers.add(new MerchantOffer(new ItemCost(ModItems.MONITORING.item, 64), new ItemStack(ModItems.RICKROLL_CHECKER.item), 99999, 10, 1.0f));
		merchantOffers.add(new MerchantOffer(new ItemCost(ModItems.PURPLE_BANANA.item, 5), new ItemStack(ModItems.MONITORING.item), 99999, 10, 1.0f));

		return merchantOffers;
	}

	public Plumber(EntityType<? extends Plumber> entityType, Level world) {
		super(entityType, world);
	}
	
	public boolean isPersistenceRequired() {
		return true;
	}

	public static AttributeSupplier.Builder createCubeAttributes() {
		return PathfinderMob.createMobAttributes()
				.add(Attributes.MAX_HEALTH, 10)
				.add(Attributes.TEMPT_RANGE, 10)
				.add(Attributes.MOVEMENT_SPEED, 0.4)
				.add(Attributes.ATTACK_DAMAGE, 4.0);
	}

    @Override
    protected void registerGoals() {
      this.goalSelector.addGoal(0, new FloatGoal(this));
      this.goalSelector.addGoal(1, new PanicGoal(this, 1.25));
      this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0));
      this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F));
      this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
    }

	@Override
	public InteractionResult mobInteract(final Player player, final InteractionHand hand) {
		//ItemStack itemStack = player.getItemInHand(hand);

		if (!this.level().isClientSide()) {
			this.startTrading(player);
		}

		return InteractionResult.SUCCESS;
	}
	
	private void startTrading(final Player player) {
		this.setTradingPlayer(player);
		this.tradingScreen(player, this.getDisplayName(), 777777);
	}

	public void tradingScreen(final Player player, final Component title, final int level) {
		OptionalInt containerId = player.openMenu(new SimpleMenuProvider((id, inventory, p) -> new PlumberMenu(id, inventory, this), title));
		if (containerId.isPresent()) {
			MerchantOffers offers = this.getOffers();
			if (!offers.isEmpty() && player instanceof ServerPlayer serverPlayer) {
				ServerPlayNetworking.send(serverPlayer, new PlumberOffersPayload(containerId.getAsInt(), offers));
				
			}
		}
	}


	protected @Nullable SoundEvent getAmbientSound() {
		return ModSounds.IAMPLUMBER;
	}


	@Override
	public void setTradingPlayer(final @Nullable Player player) {
		boolean shouldStop = this.getTradingPlayer() != null && player == null;
		this.tradingPlayer = player;
		if (shouldStop) {
			this.stopTrading();
		}
	}

	protected void stopTrading() {
		this.setTradingPlayer(null);
	}


	public @Nullable Player getTradingPlayer() {
		return this.tradingPlayer;
	}

	public MerchantOffers getOffers() {
		if (offers == null) offers = generateOffers();
		return offers;
	}

	public void overrideOffers(MerchantOffers offers) {

	}

	public void notifyTrade(MerchantOffer offer) {

	}

	public void notifyTradeUpdated(ItemStack itemStack) {
		this.playSound(ModSounds.S);
	}

	public int getVillagerXp() {
		return 9999;
	}

	public void overrideXp(final int xp) {

	}

	public boolean showProgressBar() {
		return false;
	}

	public SoundEvent getNotifyTradeSound() {
		return ModSounds.S;
	}


	public boolean isClientSide() {
		return false;
	}

	public boolean stillValid(Player player) {
		return this.getTradingPlayer() == player && this.isAlive() && player.isWithinEntityInteractionRange(this, 4.0);
	}

}
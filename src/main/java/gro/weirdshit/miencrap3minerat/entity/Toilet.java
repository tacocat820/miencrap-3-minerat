package gro.weirdshit.miencrap3minerat.entity;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import gro.weirdshit.miencrap3minerat.ModSounds;
import gro.weirdshit.miencrap3minerat.etc.GrantAdvancement;
import gro.weirdshit.miencrap3minerat.item.ModItems;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.PlayerRideable;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.Level.ExplosionInteraction;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;


public class Toilet extends PathfinderMob implements PlayerRideable {

	private static final EntityDataAccessor<Long> LAST_PREGNANCY = SynchedEntityData.defineId(Toilet.class, EntityDataSerializers.LONG);
	private boolean castrated = false;

	public Toilet(Level world) {
		this(ModEntityTypes.TOILET, world);
	}

	public Toilet(EntityType<? extends Toilet> entityType, Level world) {
		super(entityType, world);
	}
	
	public boolean isPersistenceRequired() {
		return true;
	}

	@Override
	public InteractionResult mobInteract(final Player player, final InteractionHand hand) {


		ItemStack itemStack = player.getItemInHand(hand);
		if (itemStack.is(ModItems.WRENCH.item) && !castrated) {
			castrated = true;
			if (player instanceof ServerPlayer serverPlayer) {
				playSound(ModSounds.SCREAM);
				playSound(ModSounds.WRENCH);
				GrantAdvancement.grant(serverPlayer, Identifier.fromNamespaceAndPath(MIENCRAP3MINERAT.MOD_ID, "cast"));
			}
			return InteractionResult.SUCCESS;
		}


		this.doPlayerRide(player);

		return super.mobInteract(player, hand);
	}

	@Override
	protected Vec3 getPassengerAttachmentPoint(final Entity passenger, final EntityDimensions dimensions, final float scale) {
		float offset = 0.0f;
		if (this.getPassengers().size() > 1) {
			int index = this.getPassengers().indexOf(passenger);
			if (index == 0) {
			offset = 0.2F;
			} else {
			offset = -0.6F;
			}

			if (passenger instanceof Animal) {
			offset += 0.2F;
			}
		}

		return new Vec3(0.0, this.rideHeight(dimensions), offset).yRot(-this.getYRot() * (float) (Math.PI / 180.0));
	}
	protected double rideHeight(final EntityDimensions dimensions) {
		return dimensions.height() / 3.0F;
	}

	public long getLastPregnancy() {
		return entityData.get(LAST_PREGNANCY);
	}

	public void setLastPregnancy(long dancing) {
		entityData.set(LAST_PREGNANCY, dancing);
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(LAST_PREGNANCY, 0l);
	}



	protected void doPlayerRide(final Player player) {
		if (!this.level().isClientSide()) {
			player.setYRot(this.getYRot());
			player.setXRot(this.getXRot());
			player.startRiding(this);
		}
	}


	public void tick() {
		super.tick();

		if (this.getLastPregnancy() == 0) this.setLastPregnancy( level().getGameTime());
		if (level().getGameTime() - this.getLastPregnancy() > 700 && !castrated) this.setLastPregnancy( level().getGameTime());


		if (level().getGameTime() - this.getLastPregnancy() == 200 && !castrated) {
			
			Sssdfg baby = ModEntityTypes.SSSDFG.create(level(), EntitySpawnReason.BREEDING);
			baby.setPos(this.position().add(0, 0.3, 0));
			baby.setBirthTime(level().getGameTime());

			float s = Mth.sin(this.getYHeadRot() * (float) (Math.PI / 180.0)) * 1.0f;
			float c = Mth.cos(this.getYHeadRot() * (float) (Math.PI / 180.0)) * 1.0f;

			MIENCRAP3MINERAT.LOGGER.info(String.valueOf(this.getYHeadRot() * (float) (Math.PI / 180.0)));
			MIENCRAP3MINERAT.LOGGER.info(String.valueOf(s));
			MIENCRAP3MINERAT.LOGGER.info(String.valueOf(c));
			MIENCRAP3MINERAT.LOGGER.info("-----");

			baby.setDeltaMovement(s, 0.5, -c);
			
			this.playSound(ModSounds.S);
			baby.setNoAi(true);

			level().addFreshEntity(baby);
			
		}
	}

	@Override
	public boolean isPushable() {
		return false;
	}
	

	public static AttributeSupplier.Builder createCubeAttributes() {
		return PathfinderMob.createMobAttributes()
				.add(Attributes.MAX_HEALTH, 713)
				.add(Attributes.TEMPT_RANGE, 10)
				.add(Attributes.MOVEMENT_SPEED, 0.0)
				.add(Attributes.GRAVITY, 0.0)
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
	protected void addAdditionalSaveData(final ValueOutput output) {
		super.addAdditionalSaveData(output);
		output.putLong("last_pregnancy", this.getLastPregnancy());
		output.putBoolean("castrated", this.castrated);
	}

	@Override
	protected void readAdditionalSaveData(final ValueInput input) {
		super.readAdditionalSaveData(input);
		this.setLastPregnancy(input.getLongOr("last_pregnancy", 0));
		this.castrated = (input.getBooleanOr("castrated", false));
	}

}
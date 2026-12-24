package gro.weirdshit.miencrap3minerat.entity;

import org.jetbrains.annotations.Nullable;

import gro.weirdshit.miencrap3minerat.MIENCRAP3MINERAT;
import gro.weirdshit.miencrap3minerat.ModSounds;
import gro.weirdshit.miencrap3minerat.block.ModBlocks;
import gro.weirdshit.miencrap3minerat.item.ModItems;
import gro.weirdshit.miencrap3minerat.saved_data.WtfLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.entity.player.Player;


public class Sssdfg extends Animal {

	private static final EntityDataAccessor<Long> BORN = SynchedEntityData.defineId(Sssdfg.class, EntityDataSerializers.LONG);
	public long lastThrow = 0;
	private long theUltimateTrick = 0;

	public Sssdfg(Level world) {
		this(ModEntityTypes.SSSDFG, world);
	}

	public Sssdfg(EntityType<? extends Sssdfg> entityType, Level world) {
		super(entityType, world);
	}

	public static AttributeSupplier.Builder createCubeAttributes() {
		return PathfinderMob.createMobAttributes()
				.add(Attributes.MAX_HEALTH, 100)
				.add(Attributes.TEMPT_RANGE, 10)
				.add(Attributes.MOVEMENT_SPEED, 0.4)
				.add(Attributes.ATTACK_DAMAGE, 4.0);
	}
	@Override 
    public boolean hurtServer(final ServerLevel level, final DamageSource source, float damage) {
		if (source.isDirect()) this.theUltimateTrick = 100;

		return super.hurtServer(level, source, damage);
    }


	public void tick() {
		super.tick();

		if (this.level().getGameTime() - lastThrow > 100 && level() instanceof ServerLevel) {
			FallingBlockEntity entity = FallingBlockEntity.fall(
				this.level(), 
				BlockPos.containing(this.getX(), this.getY() + 1.3, this.getZ()), 
				ModBlocks.METAL_PIPE.block.defaultBlockState()
			);

			float s = Mth.sin(this.getYHeadRot() * (float) (Math.PI / 180.0)) * 1.0f;
			float c = Mth.cos(this.getYHeadRot() * (float) (Math.PI / 180.0)) * 1.0f;

			entity.setDeltaMovement(-s, 0.5, c);

			if (
			
				WtfLevel.getWtfForLevel(level()) < 800 
				&& (theUltimateTrick <= 0)
			
			) lastThrow = this.level().getGameTime();
		
			if (theUltimateTrick > 0) --theUltimateTrick;

		}

		if (this.getBirthTime() == 0) this.setBirthTime( level().getGameTime());
		if (level().getGameTime() - this.getBirthTime() > 40) {
			this.setNoAi(false);
		} else {
			this.setNoAi(true);
		}
	}

	public long getBirthTime() {
		return entityData.get(BORN);
	}

	public void setBirthTime(long dancing) {
		entityData.set(BORN, dancing);
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(BORN, 0l);
	}


	public @Nullable Sssdfg getBreedOffspring(final ServerLevel level, final AgeableMob partner) {
		Sssdfg baby = ModEntityTypes.SSSDFG.create(level, EntitySpawnReason.BREEDING);
		
		return baby;
	}

	public boolean isPersistenceRequired() {
		return true;
	}

	@Override
	public boolean isFood(final ItemStack itemStack) {
		return itemStack.is(ModItems.ORANGE.item);
	}

	protected @Nullable SoundEvent getAmbientSound() {
		return ModSounds.PLUMBER;
	}

    @Override
    protected void registerGoals() {
      this.goalSelector.addGoal(0, new FloatGoal(this));
      this.goalSelector.addGoal(1, new PanicGoal(this, 1.25));
      this.goalSelector.addGoal(3, new BreedGoal(this, 1.0));
      this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.1));
      this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0));
      this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F));
      this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
    }

	@Override
	protected void addAdditionalSaveData(final ValueOutput output) {
		super.addAdditionalSaveData(output);
		output.putLong("born", this.getBirthTime());
	}

	@Override
	protected void readAdditionalSaveData(final ValueInput input) {
		super.readAdditionalSaveData(input);
		this.setBirthTime(input.getLongOr("born", 0));
	}

}
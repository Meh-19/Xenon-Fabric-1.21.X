package net.meh.xenon.entity.custom;

import net.meh.xenon.entity.ModEntities;
import net.meh.xenon.item.ModItems;
import net.meh.xenon.sound.ModSounds;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.context.LootContextParameterSet;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;

public class TurkeyEntity extends AnimalEntity implements GeoEntity {

    // ── Animation keys ────────────────────────────────────────────────────────
    private static final RawAnimation IDLE  = RawAnimation.begin().thenLoop("animation.turkey.idle");
    private static final RawAnimation WALK  = RawAnimation.begin().thenLoop("animation.turkey.walk");
    private static final RawAnimation PECK  = RawAnimation.begin().thenPlayAndHold("animation.turkey.peck");
    private static final RawAnimation FLAP  = RawAnimation.begin().thenLoop("animation.turkey.flap");
    private static final RawAnimation PANIC = RawAnimation.begin().thenLoop("animation.turkey.panic");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    // ── DataTracker ───────────────────────────────────────────────────────────
    private static final TrackedData<Boolean> IS_PECKING =
            DataTracker.registerData(TurkeyEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private static final TrackedData<Boolean> IS_PANICKING =
            DataTracker.registerData(TurkeyEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private static final TrackedData<Boolean> IS_CHARGING =
            DataTracker.registerData(TurkeyEntity.class, TrackedDataHandlerRegistry.BOOLEAN);

    private int peckTimer  = 0;
    private int panicTimer = 0;
    private static final int PECK_DURATION  = 40;
    private static final int PANIC_DURATION = 60;

    private static final int GROWTH_BOOST = 200;

    // ── Constructor ───────────────────────────────────────────────────────────

    public TurkeyEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
    }

    // ── DataTracker ───────────────────────────────────────────────────────────

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(IS_PECKING,   false);
        builder.add(IS_PANICKING, false);
        builder.add(IS_CHARGING, false);
    }

    public boolean isCharging() { return dataTracker.get(IS_CHARGING); }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 8.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.22)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 16.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 2.0);
    }

    // ── Goals ─────────────────────────────────────────────────────────────────

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new EscapeDangerGoal(this, 1.4));  // flee when alone
        this.goalSelector.add(2, new AnimalMateGoal(this, 1.0));
        this.goalSelector.add(3, new TemptGoal(this, 1.0,
                Ingredient.ofItems(Items.WHEAT_SEEDS, Items.MELON_SEEDS), false));
        this.goalSelector.add(4, new FollowParentGoal(this, 1.1));
        this.goalSelector.add(5, new MeleeAttackGoal(this, 1.2, true));
        this.goalSelector.add(5, new ChargeAttackGoal(this));
        this.goalSelector.add(6, new CropHarvestGoal(this));
        this.goalSelector.add(7, new PeckGoal(this));
        this.goalSelector.add(8, new WanderAroundFarGoal(this, 1.0));
        this.goalSelector.add(9, new LookAtEntityGoal(this, PlayerEntity.class, 6.0F));
        this.goalSelector.add(10, new LookAroundGoal(this));

        // Attack target — only retaliates
        this.targetSelector.add(1, new RevengeGoal(this));
    }

    // ── Damage — group defense + panic ───────────────────────────────────────
    static class ChargeAttackGoal extends MeleeAttackGoal {
        private final TurkeyEntity turkey;

        ChargeAttackGoal(TurkeyEntity turkey) {
            super(turkey, 1.8, true); // 1.8x speed during charge
            this.turkey = turkey;
        }

        @Override
        public boolean canStart() {
            // Only charge when in a group — solo turkeys flee
            return turkey.isCharging() && turkey.getTarget() != null;
        }

        @Override
        public boolean shouldContinue() {
            return turkey.isCharging() && turkey.getTarget() != null;
        }
    }
    @Override
    public boolean damage(DamageSource source, float amount) {
        boolean result = super.damage(source, amount);
        if (result && isAlive()) {
            dataTracker.set(IS_PECKING,   false);
            dataTracker.set(IS_PANICKING, true);
            panicTimer = PANIC_DURATION;

            Entity attacker = source.getAttacker();
            if (attacker != null) {
                boolean inGroup = isInGroup();
                if (inGroup) {
                    // Group attack — charge aggressively
                    dataTracker.set(IS_CHARGING, true);
                    alertNearbyTurkeys(attacker);
                }
            }
        }
        return result;
    }

    /** Returns true if there is at least one other adult turkey within 10 blocks. */
    private boolean isInGroup() {
        Box box = getBoundingBox().expand(10.0);
        List<TurkeyEntity> nearby = getWorld().getEntitiesByClass(
                TurkeyEntity.class, box,
                e -> e != this && !e.isBaby());
        return !nearby.isEmpty();
    }

    /** Alerts all turkeys within 16 blocks to target the attacker. */
    private void alertNearbyTurkeys(Entity attacker) {
        Box box = getBoundingBox().expand(16.0);
        List<TurkeyEntity> nearby = getWorld().getEntitiesByClass(
                TurkeyEntity.class, box, e -> e != this);
        for (TurkeyEntity turkey : nearby) {
            if (turkey.getTarget() == null) {
                turkey.setTarget(attacker instanceof LivingEntity le ? le : null);
            }
        }
    }

    // ── Tick ─────────────────────────────────────────────────────────────────

    @Override
    public void tick() {
        super.tick();

        if (!isOnGround() && getVelocity().y < 0.0) {
            setVelocity(getVelocity().multiply(1.0, 0.6, 1.0));
        }

        if (!getWorld().isClient()) {
            if (isPanicking()) {
                panicTimer--;
                if (panicTimer <= 0) dataTracker.set(IS_PANICKING, false);
            }
            if (isPecking()) {
                peckTimer--;
                if (peckTimer <= 0) dataTracker.set(IS_PECKING, false);
            }
            // Clear charging once we no longer have a target
            if (isCharging() && getTarget() == null) {
                dataTracker.set(IS_CHARGING, false);
            }
        }
    }

    // ── Fall damage ───────────────────────────────────────────────────────────

    @Override
    public boolean handleFallDamage(float fallDistance, float damageMultiplier, DamageSource source) {
        return false;
    }

    // ── State helpers ─────────────────────────────────────────────────────────

    public void startPecking() {
        dataTracker.set(IS_PECKING, true);
        peckTimer = PECK_DURATION;
    }

    public boolean isPecking()   { return dataTracker.get(IS_PECKING);   }
    public boolean isPanicking() { return dataTracker.get(IS_PANICKING); }

    public boolean isFlapping() {
        return !isOnGround() && !isTouchingWater();
    }

    // ── Drops — raw turkey + feather, or cooked if on fire ───────────────────

    @Override
    protected void dropLoot(DamageSource damageSource, boolean causedByPlayer) {
        int count = 1 + getRandom().nextInt(2); // 1-2 drops base

        for (int i = 0; i < count; i++) {
            dropItem(isOnFire() ? ModItems.COOKED_TURKEY : ModItems.RAW_TURKEY);
        }

        int feathers = 1 + getRandom().nextInt(2);
        for (int i = 0; i < feathers; i++) {
            dropItem(Items.FEATHER);
        }

    }

    // ── Sounds ────────────────────────────────────────────────────────────────

    @Override
    protected SoundEvent getAmbientSound() {
        return getRandom().nextBoolean() ? ModSounds.TURKEY_IDLE_1 : ModSounds.TURKEY_IDLE_2;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return ModSounds.TURKEY_HURT; }

    @Override
    protected SoundEvent getDeathSound()  { return ModSounds.TURKEY_HURT; }

    @Override
    protected float getSoundVolume() { return 0.6F; }

    // ── Breeding ──────────────────────────────────────────────────────────────

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return stack.isOf(Items.WHEAT_SEEDS) || stack.isOf(Items.MELON_SEEDS);
    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
        if (isBaby() && isBreedingItem(stack)) {
            if (!getWorld().isClient()) {
                growUp(GROWTH_BOOST, true);
                if (!player.getAbilities().creativeMode) stack.decrement(1);
            }
            return ActionResult.success(getWorld().isClient());
        }
        return super.interactMob(player, hand);
    }

    @Nullable
    @Override
    public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return ModEntities.TURKEY.create(world);
    }

    // ── GeckoLib ─────────────────────────────────────────────────────────────

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar registrar) {
        registrar.add(new AnimationController<>(this, "body", 2, state -> {
            TurkeyEntity turkey = state.getAnimatable();
            // Charging (group attack) uses panic animation at run speed
            if (turkey.isCharging())   return state.setAndContinue(PANIC);
            if (turkey.isPanicking())  return state.setAndContinue(PANIC);
            if (turkey.isFlapping())   return state.setAndContinue(FLAP);
            if (turkey.isPecking())    return state.setAndContinue(PECK);
            if (state.isMoving())      return state.setAndContinue(WALK);
            return state.setAndContinue(IDLE);
        }));

        registrar.add(new AnimationController<>(this, "head", 5, state -> {
            TurkeyEntity turkey = state.getAnimatable();
            if (turkey.isPanicking() || turkey.isPecking() || turkey.isCharging()) {
                return PlayState.STOP;
            }
            return PlayState.CONTINUE;
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }

    // ── Inner goal: Peck ──────────────────────────────────────────────────────

    static class PeckGoal extends Goal {
        private final TurkeyEntity turkey;
        private int cooldown;

        PeckGoal(TurkeyEntity turkey) {
            this.turkey   = turkey;
            this.cooldown = nextCooldown(turkey.getRandom());
        }

        @Override
        public boolean canStart() {
            if (turkey.isBaby() || turkey.isPecking() || turkey.isPanicking()) return false;
            if (turkey.getTarget() != null) return false;
            if (cooldown-- > 0) return false;
            if (turkey.isTouchingWater()) return false;
            return !turkey.getNavigation().isFollowingPath();
        }

        @Override
        public boolean shouldContinue() { return turkey.isPecking(); }

        @Override
        public void start() {
            turkey.getNavigation().stop();
            turkey.startPecking();
        }

        @Override
        public void stop() { cooldown = nextCooldown(turkey.getRandom()); }

        private static int nextCooldown(Random random) {
            return 100 + random.nextInt(140);
        }
    }

    // ── Inner goal: Crop Harvest ──────────────────────────────────────────────

    /**
     * Periodically scans nearby blocks for fully grown crops (except golden blocks),
     * walks to them, and harvests them — dropping the produce on the ground.
     */
    static class CropHarvestGoal extends Goal {
        private final TurkeyEntity turkey;
        private BlockPos targetCrop = null;
        private int cooldown;

        CropHarvestGoal(TurkeyEntity turkey) {
            this.turkey   = turkey;
            this.cooldown = 200 + turkey.getRandom().nextInt(200);
        }

        @Override
        public boolean canStart() {
            if (turkey.isBaby()) return false;
            if (turkey.getTarget() != null) return false;
            if (cooldown-- > 0) return false;
            targetCrop = findNearestCrop();
            return targetCrop != null;
        }

        @Override
        public boolean shouldContinue() {
            if (targetCrop == null) return false;
            if (!turkey.getNavigation().isFollowingPath()) return false;
            // Stop once close enough
            return turkey.squaredDistanceTo(
                    targetCrop.getX() + 0.5,
                    targetCrop.getY(),
                    targetCrop.getZ() + 0.5) > 2.0;
        }

        @Override
        public void start() {
            if (targetCrop != null) {
                turkey.getNavigation().startMovingTo(
                        targetCrop.getX() + 0.5,
                        targetCrop.getY(),
                        targetCrop.getZ() + 0.5,
                        1.0);
            }
        }

        @Override
        public void tick() {
            if (targetCrop == null) return;
            // Close enough — harvest
            if (turkey.squaredDistanceTo(
                    targetCrop.getX() + 0.5,
                    targetCrop.getY(),
                    targetCrop.getZ() + 0.5) <= 2.5) {
                harvest();
                cooldown = 200 + turkey.getRandom().nextInt(200);
                targetCrop = null;
            }
        }

        @Override
        public void stop() {
            targetCrop = null;
            turkey.getNavigation().stop();
        }

        private void harvest() {
            if (targetCrop == null) return;
            World world = turkey.getWorld();
            BlockState state = world.getBlockState(targetCrop);
            if (!(state.getBlock() instanceof CropBlock crop)) return;
            if (!crop.isMature(state)) return;
            // Drop items and reset to stage 0
            Block.dropStacks(state, world, targetCrop);
            world.setBlockState(targetCrop,
                    crop.withAge(0),
                    Block.NOTIFY_ALL);
        }

        @Nullable
        private BlockPos findNearestCrop() {
            BlockPos origin = turkey.getBlockPos();
            int range = 12;
            BlockPos best = null;
            double bestDist = Double.MAX_VALUE;

            for (int dx = -range; dx <= range; dx++) {
                for (int dy = -2; dy <= 2; dy++) {
                    for (int dz = -range; dz <= range; dz++) {
                        BlockPos candidate = origin.add(dx, dy, dz);
                        BlockState state = turkey.getWorld().getBlockState(candidate);

                        // Must be a fully grown crop
                        if (!(state.getBlock() instanceof CropBlock crop)) continue;
                        if (!crop.isMature(state)) continue;

                        double dist = turkey.squaredDistanceTo(
                                candidate.getX() + 0.5,
                                candidate.getY(),
                                candidate.getZ() + 0.5);
                        if (dist < bestDist) {
                            bestDist = dist;
                            best = candidate;
                        }
                    }
                }
            }
            return best;
        }
    }
}
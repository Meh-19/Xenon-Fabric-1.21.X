package net.meh.xenon.entity.custom;

import net.meh.xenon.entity.ModEntities;
import net.meh.xenon.sound.ModSounds;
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
import net.minecraft.recipe.Ingredient;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.util.GeckoLibUtil;

public class TurkeyEntity extends AnimalEntity implements GeoEntity {

    // ── Animation keys ────────────────────────────────────────────────────────
    private static final RawAnimation IDLE  = RawAnimation.begin().thenLoop("animation.turkey.idle");
    private static final RawAnimation WALK  = RawAnimation.begin().thenLoop("animation.turkey.walk");
    private static final RawAnimation PECK  = RawAnimation.begin().thenPlayAndHold("animation.turkey.peck");
    private static final RawAnimation FLAP  = RawAnimation.begin().thenLoop("animation.turkey.flap");
    private static final RawAnimation PANIC = RawAnimation.begin().thenLoop("animation.turkey.panic");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    // ── DataTracker keys ──────────────────────────────────────────────────────
    private static final TrackedData<Boolean> IS_PECKING =
            DataTracker.registerData(TurkeyEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private static final TrackedData<Boolean> IS_PANICKING =
            DataTracker.registerData(TurkeyEntity.class, TrackedDataHandlerRegistry.BOOLEAN);

    // Server-side timers
    private int peckTimer  = 0;
    private int panicTimer = 0;
    private static final int PECK_DURATION  = 40;
    private static final int PANIC_DURATION = 60;

    // How many ticks of age feeding adds — 10 seconds per feed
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
    }

    // ── Attributes ────────────────────────────────────────────────────────────

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 8.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.22)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 16.0);
    }

    // ── Goals ─────────────────────────────────────────────────────────────────

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new EscapeDangerGoal(this, 1.4));
        this.goalSelector.add(2, new AnimalMateGoal(this, 1.0));
        this.goalSelector.add(3, new TemptGoal(this, 1.0,
                Ingredient.ofItems(Items.WHEAT_SEEDS, Items.MELON_SEEDS), false));
        this.goalSelector.add(4, new FollowParentGoal(this, 1.1));
        this.goalSelector.add(5, new PeckGoal(this));
        this.goalSelector.add(6, new WanderAroundFarGoal(this, 1.0));
        this.goalSelector.add(7, new LookAtEntityGoal(this, PlayerEntity.class, 6.0F));
        this.goalSelector.add(8, new LookAroundGoal(this));
    }

    // ── Interaction — feed to grow / breed ────────────────────────────────────

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);

        // Feed baby to grow faster
        if (isBaby() && isBreedingItem(stack)) {
            if (!getWorld().isClient()) {
                growUp(GROWTH_BOOST, true);
                if (!player.getAbilities().creativeMode) stack.decrement(1);
                // Play eat sound
                playSound(SoundEvents.ENTITY_GENERIC_EAT, 0.5F, 1.0F);
            }
            return ActionResult.success(getWorld().isClient());
        }

        // Default breeding behaviour for adults
        return super.interactMob(player, hand);
    }

    // ── Breeding ──────────────────────────────────────────────────────────────

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return stack.isOf(Items.WHEAT_SEEDS) || stack.isOf(Items.MELON_SEEDS);
    }

    @Nullable
    @Override
    public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return ModEntities.TURKEY.create(world);
    }

    // ── Damage — trigger panic ────────────────────────────────────────────────

    @Override
    public boolean damage(DamageSource source, float amount) {
        boolean result = super.damage(source, amount);
        if (result && isAlive()) {
            dataTracker.set(IS_PECKING,   false);
            dataTracker.set(IS_PANICKING, true);
            panicTimer = PANIC_DURATION;
        }
        return result;
    }

    // ── Tick ─────────────────────────────────────────────────────────────────

    @Override
    public boolean handleFallDamage(float fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false; // turkeys never take fall damage
    }

    // Slow falling — add this to the existing tick() method
    @Override
    public void tick() {
        super.tick();

        // Slow fall — cap downward velocity like vanilla chickens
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
        }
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

    // ── Sounds ────────────────────────────────────────────────────────────────

    @Override
    protected SoundEvent getAmbientSound() {
        return getRandom().nextBoolean() ? ModSounds.TURKEY_IDLE_1 : ModSounds.TURKEY_IDLE_2;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return ModSounds.TURKEY_HURT; }

    @Override
    protected SoundEvent getDeathSound() { return ModSounds.TURKEY_HURT; }

    @Override
    protected float getSoundVolume() { return 0.6F; }

    // ── GeckoLib ─────────────────────────────────────────────────────────────

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar registrar) {
        registrar.add(new AnimationController<>(this, "body", 2, state -> {
            TurkeyEntity turkey = state.getAnimatable();
            if (turkey.isPanicking())  return state.setAndContinue(PANIC);
            if (turkey.isFlapping())   return state.setAndContinue(FLAP);
            if (turkey.isPecking())    return state.setAndContinue(PECK);
            if (state.isMoving())      return state.setAndContinue(WALK);
            return state.setAndContinue(IDLE);
        }));

        registrar.add(new AnimationController<>(this, "head", 5, state -> {
            TurkeyEntity turkey = state.getAnimatable();
            if (turkey.isPanicking() || turkey.isPecking()) return PlayState.STOP;
            return PlayState.CONTINUE;
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }

    // ── Peck goal ─────────────────────────────────────────────────────────────

    static class PeckGoal extends Goal {
        private final TurkeyEntity turkey;
        private int cooldown;

        PeckGoal(TurkeyEntity turkey) {
            this.turkey   = turkey;
            this.cooldown = nextCooldown(turkey.getRandom());
        }

        @Override
        public boolean canStart() {
            // Babies don't peck
            if (turkey.isBaby()) return false;
            if (turkey.isPecking() || turkey.isPanicking()) return false;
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
}
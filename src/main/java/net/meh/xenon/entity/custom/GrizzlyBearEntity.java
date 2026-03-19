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
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.recipe.Ingredient;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.EnumSet;
import java.util.UUID;

public class GrizzlyBearEntity extends AnimalEntity implements GeoEntity {

    // ── Animation keys ─────────────────────────────────────────────────────────
    private static final RawAnimation IDLE       = RawAnimation.begin().thenLoop("animation.grizzly.idle");
    private static final RawAnimation WALK       = RawAnimation.begin().thenLoop("animation.grizzly.walk");
    private static final RawAnimation ATTACK     = RawAnimation.begin().thenPlay("animation.grizzly.attack");
    private static final RawAnimation ROAR       = RawAnimation.begin().thenPlayAndHold("animation.grizzly.roar");

    private static final RawAnimation SIT_SEQUENCE = RawAnimation.begin()
            .thenPlay("animation.grizzly.idle_to_sit")
            .thenLoop("animation.grizzly.sitting");
    private static final RawAnimation SIT_EXIT     = RawAnimation.begin()
            .thenPlay("animation.grizzly.sit_to_idle");
    private static final RawAnimation SLEEP_SEQUENCE = RawAnimation.begin()
            .thenPlay("animation.grizzly.idle_to_sleep")
            .thenLoop("animation.grizzly.sleeping");
    private static final RawAnimation SLEEP_EXIT     = RawAnimation.begin()
            .thenPlay("animation.grizzly.sleep_to_idle");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    // ── Roar sound ─────────────────────────────────────────────────────────────
    // This plays ONLY mob/ravager/roar1.ogg.
    // In your sounds.json, add:
    //   "entity.xenon.grizzly_bear.roar": { "sounds": [ "mob/ravager/roar1" ] }
    // In ModSounds.java, register:
    //   public static final SoundEvent BEAR_ROAR = register("entity.xenon.grizzly_bear.roar");
    // Then replace the field below with ModSounds.BEAR_ROAR
    private static final SoundEvent ROAR_SOUND = ModSounds.GRIZZLY_BEAR_ROAR;

    // ── Constants ──────────────────────────────────────────────────────────────
    public static final int REST_NONE        = 0;
    public static final int REST_SITTING     = 1;
    public static final int REST_SIT_EXIT    = 2;
    public static final int REST_SLEEPING    = 3;
    public static final int REST_SLEEP_EXIT  = 4;

    public static final int MOUTH_NONE      = 0;
    public static final int MOUTH_HONEYCOMB = 1;
    public static final int MOUTH_SALMON    = 2;

    public static final int FACE_ANGRY    = 0;
    public static final int FACE_PASSIVE  = 1;
    public static final int FACE_SLEEPING = 2;

    // ── Durations (ticks) ──────────────────────────────────────────────────────
    private static final int HONEY_DURATION         = 1200;
    private static final int ROAR_DURATION          = 70;    // 3.5s
    private static final int ROAR_SOUND_DELAY       = 10;    // 0.5s delay
    private static final int ROAR_COOLDOWN          = 300;   // 15s
    private static final int EAT_DURATION           = 160;   // 8 seconds of sitting + eating
    private static final int EAT_SOUND_INTERVAL     = 12;    // play munch sound every 0.6s
    private static final int ATTACK_DURATION        = 32;    // 1.6s
    private static final int REST_DURATION_MIN      = 1000;
    private static final int REST_DURATION_MAX      = 1400;
    private static final int SIT_EXIT_DURATION      = 24;    // 1.2s
    private static final int SLEEP_EXIT_DURATION    = 60;    // 3.0s
    private static final int POST_EAT_REST_MIN      = 300;
    private static final int POST_EAT_REST_MAX      = 400;
    private static final int GROWTH_BOOST           = 200;

    // ── DataTracker ────────────────────────────────────────────────────────────
    private static final TrackedData<Boolean> IS_HONEY_DISTRACTED =
            DataTracker.registerData(GrizzlyBearEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private static final TrackedData<Boolean> IS_PASSIVE =
            DataTracker.registerData(GrizzlyBearEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private static final TrackedData<Boolean> IS_ROARING =
            DataTracker.registerData(GrizzlyBearEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private static final TrackedData<Boolean> IS_EATING =
            DataTracker.registerData(GrizzlyBearEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private static final TrackedData<Boolean> IS_ATTACKING =
            DataTracker.registerData(GrizzlyBearEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private static final TrackedData<Boolean> IS_FISHING =
            DataTracker.registerData(GrizzlyBearEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private static final TrackedData<Integer> REST_PHASE =
            DataTracker.registerData(GrizzlyBearEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Integer> MOUTH_ITEM =
            DataTracker.registerData(GrizzlyBearEntity.class, TrackedDataHandlerRegistry.INTEGER);

    // ── Server-side timers ─────────────────────────────────────────────────────
    private int honeyTimer        = 0;
    private int roarTimer         = 0;
    private int roarSoundDelay    = -1;
    private int roarCooldown      = 0;
    private int eatTimer          = 0;
    private int attackTimer       = 0;
    private int restTimer         = 0;
    private int transitionTimer   = 0;
    private int postEatRestTimer  = -1;

    @Nullable private UUID ownerUuid = null;

    // ── Constructor ────────────────────────────────────────────────────────────

    public GrizzlyBearEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(IS_HONEY_DISTRACTED, false);
        builder.add(IS_PASSIVE,          false);
        builder.add(IS_ROARING,          false);
        builder.add(IS_EATING,           false);
        builder.add(IS_ATTACKING,        false);
        builder.add(IS_FISHING,          false);
        builder.add(REST_PHASE,          REST_NONE);
        builder.add(MOUTH_ITEM,          MOUTH_NONE);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 30.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 20.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 6.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.5)
                .add(EntityAttributes.GENERIC_ATTACK_KNOCKBACK, 1.5);
    }

    // ── Goals ──────────────────────────────────────────────────────────────────

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new RoarGoal(this));

        this.goalSelector.add(2, new MeleeAttackGoal(this, 1.3, true) {
            @Override public boolean canStart() {
                GrizzlyBearEntity bear = GrizzlyBearEntity.this;
                if (bear.isHoneyDistracted() || bear.getRestPhase() != REST_NONE) return false;
                return super.canStart();
            }
            @Override public boolean shouldContinue() {
                if (GrizzlyBearEntity.this.isHoneyDistracted()) return false;
                return super.shouldContinue();
            }
        });

        this.goalSelector.add(3, new AnimalMateGoal(this, 1.0));
        this.goalSelector.add(4, new TemptGoal(this, 1.0, Ingredient.ofItems(Items.SALMON), false) {
            @Override public boolean canStart() {
                return GrizzlyBearEntity.this.isPassive() && super.canStart();
            }
        });
        this.goalSelector.add(5, new FollowParentGoal(this, 1.1));
        this.goalSelector.add(6, new RestGoal(this));
        this.goalSelector.add(7, new FishGoal(this));
        this.goalSelector.add(8, new WanderAroundFarGoal(this, 1.0));
        this.goalSelector.add(9, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(10, new LookAroundGoal(this));

        this.targetSelector.add(1, new RevengeGoal(this));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, 10, true, false,
                player -> !isPassive() && !isHoneyDistracted()
                        && player instanceof PlayerEntity p && !p.isCreative() && !p.isSpectator()) {
            @Override public boolean canStart() {
                GrizzlyBearEntity bear = GrizzlyBearEntity.this;
                if (bear.isPassive() || bear.isHoneyDistracted() || bear.getRestPhase() != REST_NONE)
                    return false;
                return super.canStart();
            }
        });
    }

    // ── Tick ───────────────────────────────────────────────────────────────────

    @Override
    public void tick() {
        super.tick();

        if (!getWorld().isClient()) {
            if (isHoneyDistracted()) {
                honeyTimer--;
                if (honeyTimer <= 0) {
                    dataTracker.set(IS_HONEY_DISTRACTED, false);
                    setTarget(null);
                }
            }

            if (isRoaring()) {
                roarTimer--;
                if (roarTimer <= 0) dataTracker.set(IS_ROARING, false);
            }
            if (roarSoundDelay > 0) {
                roarSoundDelay--;
                if (roarSoundDelay == 0) {
                    playSound(ROAR_SOUND, 1.5F, 0.9F);
                    roarSoundDelay = -1;
                }
            }
            if (roarCooldown > 0) roarCooldown--;

            if (isAttacking()) {
                attackTimer--;
                if (attackTimer <= 0) dataTracker.set(IS_ATTACKING, false);
            }

            if (isEating()) {
                eatTimer--;

                // Loop the panda eating sound like bamboo munching
                if (eatTimer > 0 && eatTimer % EAT_SOUND_INTERVAL == 0) {
                    playSound(SoundEvents.ENTITY_PANDA_EAT, 0.8F, 0.85F + getRandom().nextFloat() * 0.2F);
                }

                // When eat timer finishes: clear item from mouth, THEN start standing up
                if (eatTimer <= 0 && getRestPhase() == REST_SITTING) {
                    dataTracker.set(MOUTH_ITEM, MOUTH_NONE);
                    dataTracker.set(IS_EATING, false);
                    dataTracker.set(REST_PHASE, REST_SIT_EXIT);
                    transitionTimer = SIT_EXIT_DURATION;
                }
            }

            int phase = getRestPhase();
            if (phase == REST_SIT_EXIT || phase == REST_SLEEP_EXIT) {
                transitionTimer--;
                if (transitionTimer <= 0) {
                    dataTracker.set(REST_PHASE, REST_NONE);
                }
            }
            // Sleep timer (rest sitting is controlled by eatTimer above)
            if (phase == REST_SLEEPING) {
                restTimer--;
                if (restTimer <= 0) {
                    dataTracker.set(REST_PHASE, REST_SLEEP_EXIT);
                    transitionTimer = SLEEP_EXIT_DURATION;
                }
            }

            if (postEatRestTimer > 0) {
                postEatRestTimer--;
                if (postEatRestTimer == 0) {
                    if (getRandom().nextFloat() < 0.6F && getRestPhase() == REST_NONE
                            && !isRoaring() && getTarget() == null) {
                        startResting();
                    }
                    postEatRestTimer = -1;
                }
            }

            if (isHoneyDistracted() && getTarget() != null) setTarget(null);
            if (isPassive() && getTarget() instanceof PlayerEntity tp) {
                if (tp.getUuid().equals(ownerUuid)) setTarget(null);
            }
        }

        // Freeze body during stationary states — head is free (handled in model)
        if (isRoaring() || getRestPhase() != REST_NONE || isEating()) {
            this.bodyYaw = this.prevBodyYaw;
            this.setYaw(this.prevYaw);
            this.setPitch(this.prevPitch);
        }
    }

    @Override
    public void travel(Vec3d movementInput) {
        if (isRoaring() || getRestPhase() != REST_NONE || isEating()) {
            this.setVelocity(this.getVelocity().multiply(0, 1, 0));
            super.travel(Vec3d.ZERO);
            return;
        }
        super.travel(movementInput);
    }

    // ── Attack — animation on every hit ────────────────────────────────────────

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && !getWorld().isClient()) {
            dataTracker.set(IS_ATTACKING, true);
            attackTimer = ATTACK_DURATION;
        }
        return hit;
    }

    // ── Damage — wake from rest ────────────────────────────────────────────────

    @Override
    public boolean damage(DamageSource source, float amount) {
        boolean result = super.damage(source, amount);
        if (result && isAlive() && !getWorld().isClient()) {
            if (isResting()) interruptRest();
        }
        return result;
    }

    // ── State helpers ──────────────────────────────────────────────────────────

    public boolean isHoneyDistracted() { return dataTracker.get(IS_HONEY_DISTRACTED); }
    public boolean isPassive()         { return dataTracker.get(IS_PASSIVE); }
    public boolean isRoaring()         { return dataTracker.get(IS_ROARING); }
    public boolean isEating()          { return dataTracker.get(IS_EATING); }
    public boolean isAttacking()       { return dataTracker.get(IS_ATTACKING); }
    public boolean isFishing()         { return dataTracker.get(IS_FISHING); }
    public int     getRestPhase()      { return dataTracker.get(REST_PHASE); }
    public int     getMouthItemType()  { return dataTracker.get(MOUTH_ITEM); }

    public boolean isResting() { return getRestPhase() != REST_NONE; }
    public boolean isSleepPhase() {
        int p = getRestPhase();
        return p == REST_SLEEPING || p == REST_SLEEP_EXIT;
    }
    public boolean isCarrying() {
        return getMouthItemType() != MOUTH_NONE && !isEating();
    }

    public int getFaceState() {
        if (isSleepPhase()) return FACE_SLEEPING;
        if (isHoneyDistracted() || isPassive()) return FACE_PASSIVE;
        return FACE_ANGRY;
    }

    @Nullable public UUID getOwnerUuid() { return ownerUuid; }

    public boolean canRoar() {
        return !isHoneyDistracted() && !isRoaring() && !isEating()
                && !isAttacking() && roarCooldown <= 0
                && getRestPhase() == REST_NONE && !isCarrying();
    }

    public void startRoar() {
        dataTracker.set(IS_ROARING, true);
        roarTimer = ROAR_DURATION;
        roarCooldown = ROAR_COOLDOWN;
        roarSoundDelay = ROAR_SOUND_DELAY;
        getNavigation().stop();
    }

    public void startEating() {
        dataTracker.set(IS_EATING, true);
        eatTimer = EAT_DURATION;
        // Bear sits down to eat — the sit animation IS the eating visual
        dataTracker.set(REST_PHASE, REST_SITTING);
        getNavigation().stop();
        // Eat sound plays in tick() on a loop, not once here
    }

    public void setMouthItem(int itemType) {
        dataTracker.set(MOUTH_ITEM, itemType);
    }

    public void setFishing(boolean fishing) {
        dataTracker.set(IS_FISHING, fishing);
    }

    /** Random rest — bears only sleep, never sit randomly. Sitting is for eating only. */
    public void startResting() {
        if (getRestPhase() != REST_NONE) return;
        dataTracker.set(REST_PHASE, REST_SLEEPING);
        restTimer = REST_DURATION_MIN + getRandom().nextInt(REST_DURATION_MAX - REST_DURATION_MIN);
        getNavigation().stop();
    }

    public void interruptRest() {
        int phase = getRestPhase();
        if (phase == REST_SITTING) {
            dataTracker.set(REST_PHASE, REST_SIT_EXIT);
            transitionTimer = SIT_EXIT_DURATION;
        } else if (phase == REST_SLEEPING) {
            dataTracker.set(REST_PHASE, REST_SLEEP_EXIT);
            transitionTimer = SLEEP_EXIT_DURATION;
        }
    }

    // ── Interaction ────────────────────────────────────────────────────────────

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
        if (stack.isOf(Items.HONEYCOMB)) {
            if (!getWorld().isClient()) {
                honeyTimer = HONEY_DURATION;
                dataTracker.set(IS_HONEY_DISTRACTED, true);

                // Interrupt any current rest BEFORE starting eat
                // (startEating sets REST_SITTING, which interruptRest would break)
                if (isResting()) interruptRest();

                // Clear any stale transition timer
                transitionTimer = 0;
                dataTracker.set(REST_PHASE, REST_NONE);

                // Now start eating cleanly
                setMouthItem(MOUTH_HONEYCOMB);
                startEating();

                if (isBaby()) {
                    ownerUuid = player.getUuid();
                    dataTracker.set(IS_PASSIVE, true);
                    growUp(GROWTH_BOOST, true);
                }
                postEatRestTimer = POST_EAT_REST_MIN
                        + getRandom().nextInt(POST_EAT_REST_MAX - POST_EAT_REST_MIN);
                setTarget(null);
                if (!player.getAbilities().creativeMode) stack.decrement(1);
            }
            return ActionResult.success(getWorld().isClient());
        }
        return super.interactMob(player, hand);
    }

    // ── Breeding ───────────────────────────────────────────────────────────────

    @Override
    public boolean isBreedingItem(ItemStack stack) { return stack.isOf(Items.SALMON); }

    @Nullable @Override
    public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return ModEntities.GRIZZLY_BEAR.create(world);
    }

    // ── NBT ────────────────────────────────────────────────────────────────────

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putBoolean("IsPassive", isPassive());
        nbt.putInt("HoneyTimer", honeyTimer);
        nbt.putInt("RoarCooldown", roarCooldown);
        nbt.putInt("RestPhase", getRestPhase());
        nbt.putInt("RestTimer", restTimer);
        if (ownerUuid != null) nbt.putUuid("OwnerUUID", ownerUuid);
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        dataTracker.set(IS_PASSIVE, nbt.getBoolean("IsPassive"));
        honeyTimer = nbt.getInt("HoneyTimer");
        if (honeyTimer > 0) dataTracker.set(IS_HONEY_DISTRACTED, true);
        roarCooldown = nbt.getInt("RoarCooldown");
        dataTracker.set(REST_PHASE, nbt.getInt("RestPhase"));
        restTimer = nbt.getInt("RestTimer");
        if (nbt.containsUuid("OwnerUUID")) ownerUuid = nbt.getUuid("OwnerUUID");
    }

    // ── Sounds — all at 0.9 pitch ──────────────────────────────────────────────

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_POLAR_BEAR_AMBIENT;
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.ENTITY_POLAR_BEAR_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.ENTITY_POLAR_BEAR_DEATH; }
    @Override protected float getSoundVolume() { return 0.8F; }
    @Override public float getSoundPitch() { return 0.9F; }

    // ── GeckoLib ───────────────────────────────────────────────────────────────

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar registrar) {
        registrar.add(new AnimationController<>(this, "main", 3, state -> {
            GrizzlyBearEntity bear = state.getAnimatable();

            int restPhase = bear.getRestPhase();
            if (restPhase == REST_SITTING)      return state.setAndContinue(SIT_SEQUENCE);
            if (restPhase == REST_SIT_EXIT)     return state.setAndContinue(SIT_EXIT);
            if (restPhase == REST_SLEEPING)     return state.setAndContinue(SLEEP_SEQUENCE);
            if (restPhase == REST_SLEEP_EXIT)   return state.setAndContinue(SLEEP_EXIT);

            if (bear.isRoaring())   return state.setAndContinue(ROAR);
            if (bear.isAttacking()) return state.setAndContinue(ATTACK);

            if (state.isMoving()) return state.setAndContinue(WALK);
            return state.setAndContinue(IDLE);
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }

    // ═══════════════════════════════════════════════════════════════════════════
    //  INNER GOALS
    // ═══════════════════════════════════════════════════════════════════════════

    // ── Roar ───────────────────────────────────────────────────────────────────
    static class RoarGoal extends Goal {
        private final GrizzlyBearEntity bear;
        private LivingEntity roarTarget;

        RoarGoal(GrizzlyBearEntity bear) {
            this.bear = bear;
            this.setControls(EnumSet.of(Control.MOVE, Control.LOOK));
        }

        @Override public boolean canStart() {
            if (!bear.canRoar()) return false;
            double range = 10.0;
            Box box = bear.getBoundingBox().expand(range);

            if (!bear.isPassive()) {
                PlayerEntity nearest = bear.getWorld().getClosestPlayer(
                        bear.getX(), bear.getY(), bear.getZ(), range, false);
                if (nearest != null && !nearest.isCreative() && !nearest.isSpectator()
                        && bear.canSee(nearest)) {
                    roarTarget = nearest;
                    return true;
                }
            }

            var mobs = bear.getWorld().getEntitiesByClass(HostileEntity.class, box,
                    e -> isHumanoidHostile(e) && bear.canSee(e));
            if (!mobs.isEmpty()) { roarTarget = mobs.get(0); return true; }
            return false;
        }

        @Override public boolean shouldContinue() { return bear.isRoaring(); }
        @Override public void start() {
            bear.startRoar();
            if (roarTarget != null) bear.getLookControl().lookAt(roarTarget, 30F, 30F);
        }
        @Override public void stop() { roarTarget = null; }

        static boolean isHumanoidHostile(HostileEntity entity) {
            return entity instanceof ZombieEntity
                    || entity instanceof AbstractSkeletonEntity
                    || entity instanceof PillagerEntity
                    || entity instanceof VindicatorEntity
                    || entity instanceof EvokerEntity;
        }
    }

    // ── Rest ───────────────────────────────────────────────────────────────────
    static class RestGoal extends Goal {
        private final GrizzlyBearEntity bear;
        private int idleTicks = 0;

        RestGoal(GrizzlyBearEntity bear) {
            this.bear = bear;
            this.setControls(EnumSet.of(Control.MOVE, Control.JUMP));
        }

        @Override public boolean canStart() {
            if (bear.isResting()) return true;
            if (bear.isBaby() || bear.isRoaring() || bear.isEating()
                    || bear.isCarrying() || bear.isAttacking()) return false;
            if (bear.getTarget() != null || bear.getNavigation().isFollowingPath()) return false;

            long dayTime = bear.getWorld().getTimeOfDay() % 24000;
            if (dayTime >= 13000 && dayTime <= 23000) {
                idleTicks++;
                if (idleTicks > 100 && bear.getRandom().nextInt(200) == 0) {
                    bear.startResting();
                    return true;
                }
            } else { idleTicks = 0; }
            return bear.isResting();
        }

        @Override public boolean shouldContinue() {
            if (!bear.isResting()) return false;
            if (!bear.isHoneyDistracted() && bear.getTarget() != null) {
                bear.interruptRest(); return true;
            }
            return true;
        }
        @Override public void start() { bear.getNavigation().stop(); }
        @Override public void stop() { idleTicks = 0; }
    }

    // ── Fish ───────────────────────────────────────────────────────────────────
    /**
     * Bear swims INTO water, paddles around looking for fish.
     * When a fish approaches (with vanilla-style zigzag wake particles),
     * the bear catches it. Salmon → mouth → swim to shore → walk to dry
     * spot → sit down and eat (item visible until bear stands up).
     * Treasure → dropped in water.
     */
    static class FishGoal extends Goal {
        private final GrizzlyBearEntity bear;

        private enum Phase { SWIM_TO_WATER, FISHING, RETURN_TO_SHORE, WALK_TO_EAT, SIT_AND_EAT }

        private Phase phase;
        private BlockPos deepWaterPos;
        private BlockPos shorePos;
        private BlockPos eatPos;
        private int fishBiteTimer;
        private int cooldown;

        // Vanilla-style fish approach tracking
        private double fishX, fishZ;       // current fish particle position
        private double fishAngle;          // spiral angle
        private double fishDistance;        // current distance from bear

        private static final int FISH_WAIT_MIN = 80;
        private static final int FISH_WAIT_MAX = 200;
        private static final int APPROACH_TICKS = 40;  // fish takes 2 seconds to reach bear
        private static final double FISH_START_DISTANCE = 5.0;

        FishGoal(GrizzlyBearEntity bear) {
            this.bear = bear;
            this.cooldown = 200 + bear.getRandom().nextInt(400);
            this.setControls(EnumSet.of(Control.MOVE, Control.LOOK));
        }

        @Override public boolean canStart() {
            if (bear.isBaby() || bear.isResting() || bear.isRoaring()
                    || bear.isEating() || bear.isCarrying() || bear.isAttacking()) return false;
            if (bear.getTarget() != null) return false;
            if (cooldown-- > 0) return false;
            deepWaterPos = findDeepWater();
            if (deepWaterPos == null) return false;
            shorePos = findShoreNear(deepWaterPos);
            return shorePos != null;
        }

        @Override public boolean shouldContinue() {
            if (bear.getTarget() != null && !bear.isHoneyDistracted()) return false;
            if (bear.isRoaring()) return false;
            return phase != null;
        }

        @Override public void start() {
            phase = Phase.SWIM_TO_WATER;
            bear.setFishing(true);
            bear.getNavigation().startMovingTo(
                    deepWaterPos.getX() + 0.5, deepWaterPos.getY() + 0.5,
                    deepWaterPos.getZ() + 0.5, 1.0);
        }

        @Override public void tick() {
            switch (phase) {
                case SWIM_TO_WATER    -> tickSwimToWater();
                case FISHING          -> tickFishing();
                case RETURN_TO_SHORE  -> tickReturnToShore();
                case WALK_TO_EAT     -> tickWalkToEat();
                case SIT_AND_EAT     -> tickSitAndEat();
            }
        }

        private void tickSwimToWater() {
            if (bear.isTouchingWater()) {
                bear.getNavigation().stop();
                fishBiteTimer = FISH_WAIT_MIN
                        + bear.getRandom().nextInt(FISH_WAIT_MAX - FISH_WAIT_MIN);
                phase = Phase.FISHING;
                return;
            }
            if (!bear.getNavigation().isFollowingPath()) {
                bear.getNavigation().startMovingTo(
                        deepWaterPos.getX() + 0.5, deepWaterPos.getY() + 0.5,
                        deepWaterPos.getZ() + 0.5, 1.0);
            }
        }

        private void tickFishing() {
            bear.getLookControl().lookAt(
                    bear.getX(), bear.getY() - 2.0, bear.getZ());

            fishBiteTimer--;

            // ── Vanilla-style fish approach particles ──
            // During the last APPROACH_TICKS, a "fish" spirals toward the bear
            if (fishBiteTimer == APPROACH_TICKS) {
                // Initialize fish start position: random angle, FISH_START_DISTANCE away
                fishAngle = bear.getRandom().nextDouble() * Math.PI * 2.0;
                fishDistance = FISH_START_DISTANCE;
                fishX = bear.getX() + Math.cos(fishAngle) * fishDistance;
                fishZ = bear.getZ() + Math.sin(fishAngle) * fishDistance;
            }

            if (fishBiteTimer <= APPROACH_TICKS && fishBiteTimer > 0
                    && !bear.getWorld().isClient()) {
                ServerWorld sw = (ServerWorld) bear.getWorld();

                // Move fish closer in a zigzag/spiral pattern
                double progress = 1.0 - ((double) fishBiteTimer / APPROACH_TICKS);
                fishDistance = FISH_START_DISTANCE * (1.0 - progress);
                // Spiral: angle rotates faster as fish gets closer
                fishAngle += 0.4 + progress * 0.8;

                fishX = bear.getX() + Math.cos(fishAngle) * fishDistance;
                fishZ = bear.getZ() + Math.sin(fishAngle) * fishDistance;

                double py = bear.getY() + 0.1;

                // Wake trail — same particle as vanilla fishing
                sw.spawnParticles(ParticleTypes.FISHING,
                        fishX, py, fishZ, 0,
                        0.0, 0.0, 0.0, 0.0);

                // Water splash near the wake
                if (bear.getRandom().nextInt(3) == 0) {
                    sw.spawnParticles(ParticleTypes.SPLASH,
                            fishX, py, fishZ, 2,
                            0.1, 0.05, 0.1, 0.0);
                }

                // Final bite — big splash at the bear
                if (fishBiteTimer <= 3) {
                    sw.spawnParticles(ParticleTypes.SPLASH,
                            bear.getX(), py, bear.getZ(),
                            6, 0.3, 0.1, 0.3, 0.1);
                }
            }

            if (fishBiteTimer <= 0) {
                catchSomething();
            }
        }

        private void tickReturnToShore() {
            // Bear is swimming back with salmon in mouth — wait until it reaches shore
            double distToShore = bear.squaredDistanceTo(
                    shorePos.getX() + 0.5, shorePos.getY(), shorePos.getZ() + 0.5);

            if (distToShore <= 4.0 && !bear.isTouchingWater()) {
                // Reached shore — now find a dry spot further inland
                eatPos = findDryLandPosition();
                if (eatPos != null) {
                    bear.getNavigation().startMovingTo(
                            eatPos.getX() + 0.5, eatPos.getY(),
                            eatPos.getZ() + 0.5, 1.0);
                    phase = Phase.WALK_TO_EAT;
                } else {
                    // Can't find inland spot — walk at least 5 blocks from water edge
                    Vec3d away = new Vec3d(
                            shorePos.getX() - deepWaterPos.getX(), 0,
                            shorePos.getZ() - deepWaterPos.getZ()).normalize();
                    eatPos = new BlockPos(
                            shorePos.getX() + (int)(away.x * 5),
                            shorePos.getY(),
                            shorePos.getZ() + (int)(away.z * 5));
                    bear.getNavigation().startMovingTo(
                            eatPos.getX() + 0.5, eatPos.getY(),
                            eatPos.getZ() + 0.5, 1.0);
                    phase = Phase.WALK_TO_EAT;
                }
                return;
            }

            // Re-navigate to shore if stuck
            if (!bear.getNavigation().isFollowingPath()) {
                bear.getNavigation().startMovingTo(
                        shorePos.getX() + 0.5, shorePos.getY(),
                        shorePos.getZ() + 0.5, 1.0);
            }
        }

        private void tickWalkToEat() {
            // Walking inland with salmon visible in mouth
            double dist = bear.squaredDistanceTo(
                    eatPos.getX() + 0.5, eatPos.getY(), eatPos.getZ() + 0.5);
            if (dist <= 4.0 || !bear.getNavigation().isFollowingPath()) {
                bear.getNavigation().stop();
                bear.setFishing(false);
                bear.startEating();
                bear.postEatRestTimer = POST_EAT_REST_MIN
                        + bear.getRandom().nextInt(POST_EAT_REST_MAX - POST_EAT_REST_MIN);
                phase = Phase.SIT_AND_EAT;
            }
        }

        private void tickSitAndEat() {
            // Wait for the full eat cycle (sit → eat timer → sit_to_idle → done)
            if (!bear.isEating() && bear.getRestPhase() == REST_NONE) {
                phase = null;
            }
        }

        private void catchSomething() {
            if (bear.getWorld().isClient()) return;

            ServerWorld sw = (ServerWorld) bear.getWorld();
            sw.spawnParticles(ParticleTypes.SPLASH,
                    bear.getX(), bear.getY() + 0.3, bear.getZ(),
                    12, 0.4, 0.2, 0.4, 0.15);

            float roll = bear.getRandom().nextFloat();

            if (roll < 0.55F) {
                bear.setMouthItem(MOUTH_SALMON);
                bear.getNavigation().startMovingTo(
                        shorePos.getX() + 0.5, shorePos.getY(),
                        shorePos.getZ() + 0.5, 1.0);
                phase = Phase.RETURN_TO_SHORE;
            } else {
                ItemStack treasure = getTreasureItem();
                ItemEntity item = new ItemEntity(bear.getWorld(),
                        bear.getX(), bear.getY() + 0.5, bear.getZ(), treasure);
                item.setVelocity(0, 0.15, 0);
                bear.getWorld().spawnEntity(item);
                phase = null;
            }
        }

        @Override public void stop() {
            deepWaterPos = null; shorePos = null; eatPos = null; phase = null;
            cooldown = 200 + bear.getRandom().nextInt(400);
            bear.setFishing(false);
            if (bear.isCarrying()) bear.setMouthItem(MOUTH_NONE);
        }

        private ItemStack getTreasureItem() {
            float r = bear.getRandom().nextFloat();
            if (r < 0.30F) return new ItemStack(Items.COD);
            if (r < 0.50F) return new ItemStack(Items.STRING);
            if (r < 0.65F) return new ItemStack(Items.PUFFERFISH);
            if (r < 0.75F) return new ItemStack(Items.LEATHER);
            if (r < 0.97F) return new ItemStack(Items.NAME_TAG);
            return new ItemStack(Items.GOLD_INGOT);
        }

        @Nullable private BlockPos findDeepWater() {
            BlockPos origin = bear.getBlockPos();
            int range = 16;
            BlockPos best = null;
            double bestDist = Double.MAX_VALUE;
            for (int dx = -range; dx <= range; dx++) {
                for (int dy = -3; dy <= 3; dy++) {
                    for (int dz = -range; dz <= range; dz++) {
                        BlockPos pos = origin.add(dx, dy, dz);
                        if (!bear.getWorld().getBlockState(pos).getFluidState().isStill()) continue;
                        if (!bear.getWorld().getBlockState(pos.up()).getFluidState().isStill()) continue;
                        double dist = bear.squaredDistanceTo(
                                pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
                        if (dist < bestDist) { bestDist = dist; best = pos; }
                    }
                }
            }
            return best;
        }

        @Nullable private BlockPos findShoreNear(BlockPos water) {
            int sr = 5;
            BlockPos best = null;
            double bestDist = Double.MAX_VALUE;
            for (int dx = -sr; dx <= sr; dx++) {
                for (int dy = -2; dy <= 2; dy++) {
                    for (int dz = -sr; dz <= sr; dz++) {
                        BlockPos pos = water.add(dx, dy, dz);
                        if (!bear.getWorld().getBlockState(pos).isAir()) continue;
                        if (!bear.getWorld().getBlockState(pos.down()).isSolidBlock(bear.getWorld(), pos.down())) continue;
                        if (!bear.getWorld().getBlockState(pos).getFluidState().isEmpty()) continue;
                        double dist = pos.getSquaredDistance(water);
                        if (dist < bestDist) { bestDist = dist; best = pos; }
                    }
                }
            }
            return best;
        }

        @Nullable private BlockPos findDryLandPosition() {
            BlockPos origin = bear.getBlockPos();
            if (deepWaterPos == null) return null;
            Vec3d away = new Vec3d(
                    origin.getX() - deepWaterPos.getX(), 0,
                    origin.getZ() - deepWaterPos.getZ()).normalize();
            for (int dist = 6; dist >= 3; dist--) {
                int tx = origin.getX() + (int)(away.x * dist);
                int tz = origin.getZ() + (int)(away.z * dist);
                BlockPos candidate = new BlockPos(tx, origin.getY(), tz);
                for (int dy = -3; dy <= 3; dy++) {
                    BlockPos check = candidate.add(0, dy, 0);
                    if (bear.getWorld().getBlockState(check.down()).isSolidBlock(bear.getWorld(), check.down())
                            && bear.getWorld().getBlockState(check).isAir()
                            && bear.getWorld().getBlockState(check.up()).isAir()
                            && bear.getWorld().getBlockState(check).getFluidState().isEmpty()) {
                        return check;
                    }
                }
            }
            return null;
        }
    }
}
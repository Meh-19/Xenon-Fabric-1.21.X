package net.meh.xenon.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.*;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.meh.xenon.block.ModBlocks;
import net.meh.xenon.item.ModItems;

/**
 * Placed turkey meat — 3 bite stages (0, 1, 2) then converts to turkey_skeleton.
 * Raw variant has 30% chance of food poisoning per bite.
 */
public class TurkeyMeatBlock extends Block {

    public static final MapCodec<TurkeyMeatBlock> CODEC = createCodec(TurkeyMeatBlock::new);

    public static final IntProperty BITES = IntProperty.of("bites", 0, 2);

    private static final VoxelShape SHAPE_0 = Block.createCuboidShape(3, 0, 3, 13, 8, 13);
    private static final VoxelShape SHAPE_1 = Block.createCuboidShape(3, 0, 3, 13, 7, 13);
    private static final VoxelShape SHAPE_2 = Block.createCuboidShape(3, 0, 3, 13, 6, 13);

    private static final float POISON_CHANCE = 0.30f;

    private final boolean isCooked;

    public TurkeyMeatBlock(Settings settings) {
        this(settings, false);
    }

    protected TurkeyMeatBlock(Settings settings, boolean isCooked) {
        super(settings);
        this.isCooked = isCooked;
        setDefaultState(getStateManager().getDefaultState().with(BITES, 0));
    }

    @Override
    protected MapCodec<? extends Block> getCodec() { return CODEC; }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(BITES);
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        return switch (state.get(BITES)) {
            case 1  -> SHAPE_1;
            case 2  -> SHAPE_2;
            default -> SHAPE_0;
        };
    }

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        return world.getBlockState(pos.down()).isSolid();
    }

    @Override
    protected void neighborUpdate(BlockState state, World world, BlockPos pos,
                                  Block sourceBlock, BlockPos sourcePos, boolean notify) {
        if (!state.canPlaceAt(world, pos)) {
            world.breakBlock(pos, false);
        }
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos,
                                 PlayerEntity player, BlockHitResult hit) {
        if (!player.canConsume(false)) return ActionResult.PASS;

        if (!world.isClient()) {
            player.getHungerManager().add(
                    isCooked ? 6 : 3,
                    isCooked ? 0.6f : 0.3f
            );

            // Raw turkey: 30% food poisoning
            if (!isCooked && world.getRandom().nextFloat() < 0.30f) {
                player.addStatusEffect(new StatusEffectInstance(
                        StatusEffects.HUNGER, 600, 0));
            }

            // Eating sound
            world.playSound(null, pos,
                    SoundEvents.ENTITY_GENERIC_EAT,
                    SoundCategory.PLAYERS,
                    1.0f,
                    0.9f + world.getRandom().nextFloat() * 0.2f);

            int bites = state.get(BITES);
            if (bites >= 2) {
                world.setBlockState(pos,
                        ModBlocks.TURKEY_SKELETON.getDefaultState(),
                        Block.NOTIFY_ALL);
            } else {
                world.setBlockState(pos, state.with(BITES, bites + 1));
            }
        }

        return ActionResult.success(world.isClient());
    }

    @Override
    public ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state) {
        return isCooked
                ? new ItemStack(ModItems.COOKED_TURKEY)
                : new ItemStack(ModItems.RAW_TURKEY);
    }
}
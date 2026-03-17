package net.meh.xenon.block.custom.vines;

import net.minecraft.block.*;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import org.jetbrains.annotations.Nullable;

/**
 * Base for all downward-hanging vine end (tip) blocks.
 * This is always the bottommost segment of a vine.
 * Concrete subclasses only need to declare their CODEC and return their
 * paired stem block from getStemBlock().
 */
public abstract class AbstractModVineEnd extends AbstractPlantBlock implements Fertilizable {

    protected static final VoxelShape SHAPE =
            Block.createCuboidShape(1, 0, 1, 15, 16, 15);

    protected AbstractModVineEnd(Settings settings) {
        super(settings, Direction.DOWN, SHAPE, false);
    }

    /** Returns the paired stem block for this vine type. */
    protected abstract Block getStemBlock();

    // ── Plant end wiring ──────────────────────────────────────────────────────

    @Override
    protected AbstractPlantStemBlock getStem() {
        return (AbstractPlantStemBlock) getStemBlock();
    }

    // ── Placement ─────────────────────────────────────────────────────────────

    @Override
    public boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        BlockState above = world.getBlockState(pos.up());
        return above.isOf(getStemBlock())
                || above.isOf(this)
                || above.isSideSolidFullSquare(world, pos.up(), Direction.DOWN);
    }

    @Nullable
    @Override
    public BlockState getPlacementState(ItemPlacementContext context) {
        BlockPos pos = context.getBlockPos();
        World world = context.getWorld();

        // If placed where there's already an end block above, convert that to stem.
        if (world.getBlockState(pos.up()).isOf(this)) {
            world.setBlockState(pos.up(), getStemBlock().getDefaultState());
        }

        return this.getDefaultState();
    }

    // ── Growth ────────────────────────────────────────────────────────────────

    @Override
    public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (random.nextInt(25) != 0) return;
        tryGrow(world, pos);
    }

    private void tryGrow(ServerWorld world, BlockPos pos) {
        BlockPos below = pos.down();
        if (world.isAir(below)) {
            // Extend: current tip becomes stem, new tip goes below.
            world.setBlockState(below, this.getDefaultState());
            world.setBlockState(pos, getStemBlock().getDefaultState());
        }
    }

    // ── Bonemeal ──────────────────────────────────────────────────────────────

    @Override
    public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
        return world.isAir(pos.down());
    }

    @Override
    public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
        return world.isAir(pos.down());
    }

    @Override
    public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
        tryGrow(world, pos);
    }

    // ── Cascade destruction when tip is removed ───────────────────────────────

    @Override
    public void onStateReplaced(
            BlockState state,
            World world,
            BlockPos pos,
            BlockState newState,
            boolean moved
    ) {
        if (newState.isOf(getStemBlock()) || newState.isOf(this)) {
            return;
        }

        // Destroy any stray vine blocks below (shouldn't exist, but defensive).
        BlockPos.Mutable scan = pos.mutableCopy().move(Direction.DOWN);
        while (true) {
            BlockState s = world.getBlockState(scan);
            if (s.isOf(getStemBlock()) || s.isOf(this)) {
                world.breakBlock(scan, false);
                scan.move(Direction.DOWN);
            } else {
                break;
            }
        }

        // Promote the stem above into a new end block.
        BlockPos above = pos.up();
        if (world.getBlockState(above).isOf(getStemBlock())) {
            world.setBlockState(above, this.getDefaultState(), Block.NOTIFY_ALL);
        }

        super.onStateReplaced(state, world, pos, newState, moved);
    }
}
package net.meh.xenon.block.custom.vines;

import net.minecraft.block.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

/**
 * Base for all downward-hanging vine stem blocks (the upper, non-tip portion).
 * Concrete subclasses only need to declare their CODEC and return their paired
 * end block from getEndBlock().
 *
 * Structure in world (top → bottom):
 *   [solid ceiling]
 *   [stem] ← this class
 *   [stem] ← repeated N times
 *   [end]  ← AbstractModVineEnd subclass (the tip)
 */
public abstract class AbstractModVineStem extends AbstractPlantStemBlock implements Fertilizable {

    protected static final VoxelShape SHAPE =
            Block.createCuboidShape(1, 0, 1, 15, 16, 15);

    protected AbstractModVineStem(Settings settings) {
        super(settings, Direction.DOWN, SHAPE, false, 0.11F);
    }

    /** Returns the paired end (tip) block for this vine type. */
    protected abstract Block getEndBlock();

    // ── Placement ────────────────────────────────────────────────────────────

    @Override
    public boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        BlockState above = world.getBlockState(pos.up());
        return above.isOf(this)
                || above.isOf(getEndBlock())
                || above.isSideSolidFullSquare(world, pos.up(), Direction.DOWN);
    }

    // ── Plant stem wiring ─────────────────────────────────────────────────────

    @Override
    protected AbstractPlantBlock getPlant() {
        return (AbstractPlantBlock) getEndBlock();
    }

    // Disable vanilla AbstractPlantStemBlock growth — we drive growth ourselves
    // in scheduledTick so that growth rate and direction are fully controlled.
    @Override
    protected int getGrowthLength(Random random) { return 0; }

    @Override
    protected boolean chooseStemState(BlockState state) { return false; }

    // ── Growth ────────────────────────────────────────────────────────────────

    @Override
    public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (random.nextInt(25) != 0) return;
        tryGrow(world, pos);
    }

    private void tryGrow(ServerWorld world, BlockPos pos) {
        BlockPos below = pos.down();
        if (world.isAir(below)) {
            world.setBlockState(below, getEndBlock().getDefaultState());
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

    // ── Cascade destruction when stem is removed ──────────────────────────────

    @Override
    public void onStateReplaced(
            BlockState state,
            World world,
            BlockPos pos,
            BlockState newState,
            boolean moved
    ) {
        // Being replaced by a vine block of the same type — no cascade needed.
        if (newState.isOf(this) || newState.isOf(getEndBlock())) {
            return;
        }

        // Destroy every vine segment hanging below this one.
        BlockPos.Mutable scan = pos.mutableCopy().move(Direction.DOWN);
        while (true) {
            BlockState s = world.getBlockState(scan);
            if (s.isOf(this) || s.isOf(getEndBlock())) {
                world.breakBlock(scan, false);
                scan.move(Direction.DOWN);
            } else {
                break;
            }
        }

        // If the block above was another stem segment, promote it to an end block
        // so the vine has a proper tip again.
        BlockPos above = pos.up();
        if (world.getBlockState(above).isOf(this)) {
            world.setBlockState(above, getEndBlock().getDefaultState(), Block.NOTIFY_ALL);
        }

        super.onStateReplaced(state, world, pos, newState, moved);
    }
}
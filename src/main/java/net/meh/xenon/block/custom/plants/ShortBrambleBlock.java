package net.meh.xenon.block.custom.plants;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

import java.util.function.Supplier;

public class ShortBrambleBlock extends BrambleBlockBase implements Fertilizable {

    public static final MapCodec<ShortBrambleBlock> CODEC = createCodec(ShortBrambleBlock::new);

    protected static final VoxelShape SHAPE =
            Block.createCuboidShape(2.0, 0.0, 2.0, 14.0, 13.0, 14.0);

    private final Supplier<TallPlantBlock> tallVariant;

    public ShortBrambleBlock(
            AbstractBlock.Settings settings,
            Supplier<TallPlantBlock> tallVariant
    ) {
        super(settings);
        this.tallVariant = tallVariant;
    }

    // Required by codec path — no tall variant available, but the codec
    // constructor is only used by the data-loading path so tallVariant is
    // unused in that context.
    public ShortBrambleBlock(AbstractBlock.Settings settings) {
        this(settings, null);
    }

    @Override
    protected MapCodec<? extends PlantBlock> getCodec() { return CODEC; }

    @Override
    protected VoxelShape getOutlineShape(
            BlockState state, BlockView world, BlockPos pos, ShapeContext context
    ) {
        return SHAPE;
    }

    // ── Fertilizable ──────────────────────────────────────────────────────────

    @Override
    public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
        return tallVariant != null && world.isAir(pos.up());
    }

    @Override
    public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
        return world.isAir(pos.up());
    }

    @Override
    public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
        if (tallVariant == null) return;
        TallPlantBlock tall = tallVariant.get();
        if (world.isAir(pos.up()) && tall.getDefaultState().canPlaceAt(world, pos)) {
            TallPlantBlock.placeAt(world, tall.getDefaultState(), pos, Block.NOTIFY_ALL);
        }
    }
}
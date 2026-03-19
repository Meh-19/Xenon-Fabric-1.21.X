package net.meh.xenon.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldView;

public class TurkeySkeletonBlock extends Block {

    public static final MapCodec<TurkeySkeletonBlock> CODEC = createCodec(TurkeySkeletonBlock::new);

    private static final VoxelShape SHAPE = Block.createCuboidShape(2, 0, 2, 14, 3, 14);

    public TurkeySkeletonBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends Block> getCodec() { return CODEC; }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        return SHAPE;
    }

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        return world.getBlockState(pos.down()).isSolid();
    }

    @Override
    protected void neighborUpdate(BlockState state, net.minecraft.world.World world, BlockPos pos,
                                  Block sourceBlock, BlockPos sourcePos, boolean notify) {
        if (!state.canPlaceAt(world, pos)) {
            world.breakBlock(pos, true); // drops itself when support removed
        }
    }
}
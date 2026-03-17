package net.meh.xenon.block.custom.plants;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;

public class ModTallPlantBlock extends PlantBlock {

    public static final MapCodec<ModTallPlantBlock> CODEC = createCodec(ModTallPlantBlock::new);

    protected static final VoxelShape SHAPE =
            Block.createCuboidShape(2, 0, 2, 14, 32, 14);

    public ModTallPlantBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends PlantBlock> getCodec() { return CODEC; }

    @Override
    protected VoxelShape getOutlineShape(
            BlockState state, BlockView world, BlockPos pos, ShapeContext context
    ) {
        return SHAPE;
    }
}
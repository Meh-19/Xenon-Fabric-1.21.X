package net.meh.xenon.block.custom.plants;

import com.mojang.serialization.MapCodec;
import net.meh.xenon.world.feature.MapleTreeFeatureConfig;
import net.meh.xenon.world.feature.ModFeatures;
import net.meh.xenon.world.feature.OrangeMycenaFeature;
import net.minecraft.block.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.gen.feature.util.FeatureContext;

/**
 * Tall orange mycena — single-block taller mushroom decoration.
 * Extends PlantBlock (NOT TallPlantBlock) — it is a single block,
 * not a two-block double plant. Using TallPlantBlock caused it to
 * render the DOUBLE_BLOCK_HALF ghost above itself.
 *
 * Bonemeal triggers the full OrangeMycenaFeature.
 */
public class TallOrangeMycenaBlock extends PlantBlock implements Fertilizable {

    public static final MapCodec<TallOrangeMycenaBlock> CODEC = createCodec(TallOrangeMycenaBlock::new);

    public TallOrangeMycenaBlock(Settings settings) {
        super(settings);
    }

    @Override
    public MapCodec<? extends PlantBlock> getCodec() { return CODEC; }

    @Override
    protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
        return floor.isIn(net.minecraft.registry.tag.BlockTags.DIRT)
                || floor.isOf(net.minecraft.block.Blocks.GRASS_BLOCK)
                || floor.isOf(net.minecraft.block.Blocks.MYCELIUM)
                || floor.isOf(net.minecraft.block.Blocks.PODZOL);
    }

    // ── Fertilizable ─────────────────────────────────────────────────────────

    @Override
    public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
        OrangeMycenaFeature.generateAt(world, pos, random);
    }
}
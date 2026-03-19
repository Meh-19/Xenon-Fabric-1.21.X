package net.meh.xenon.block.custom.plants;

import com.mojang.serialization.MapCodec;
import net.meh.xenon.block.ModBlocks;
import net.minecraft.block.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

/**
 * Short orange mycena — single-block mushroom decoration.
 * Bonemeal grows it into tall_orange_mycena.
 * Does NOT grow on its own without bonemeal.
 */
public class OrangeMycenaBlock extends PlantBlock implements Fertilizable {

    public static final MapCodec<OrangeMycenaBlock> CODEC = createCodec(OrangeMycenaBlock::new);

    public OrangeMycenaBlock(Settings settings) {
        super(settings);
    }

    @Override
    public MapCodec<? extends PlantBlock> getCodec() { return CODEC; }
    // ── Fertilizable ─────────────────────────────────────────────────────────

    @Override
    public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
        // Only bonemealable if there is air above
        return world.getBlockState(pos.up()).isAir();
    }

    @Override
    public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
        if (world.getBlockState(pos.up()).isAir()) {
            world.setBlockState(pos,
                    ModBlocks.TALL_ORANGE_MYCENA.getDefaultState(),
                    Block.NOTIFY_ALL);
        }
    }
}
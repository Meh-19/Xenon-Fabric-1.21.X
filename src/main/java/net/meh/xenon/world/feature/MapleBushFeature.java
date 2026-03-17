package net.meh.xenon.world.feature;

import net.meh.xenon.block.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeavesBlock;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/**
 * Maple bush — mirrors vanilla jungle bush exactly.
 * One log block at origin, leaves surrounding it at the same level
 * and one layer above. Max 2 blocks tall, always compact.
 * Never generates if a log exists within the footprint.
 */
public class MapleBushFeature extends Feature<MapleTreeFeatureConfig> {

    public MapleBushFeature() {
        super(MapleTreeFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<MapleTreeFeatureConfig> ctx) {
        StructureWorldAccess world  = ctx.getWorld();
        BlockPos             origin = ctx.getOrigin();
        Random               random = ctx.getRandom();

        // Must be on dirt/grass
        BlockState ground = world.getBlockState(origin.down());
        if (!ground.isIn(BlockTags.DIRT) && !ground.isOf(Blocks.GRASS_BLOCK)) return false;

        // Abort if any existing log is within the 3x2x3 footprint
        for (int dy = 0; dy <= 1; dy++) {
            for (int dx = -1; dx <= 1; dx++) {
                for (int dz = -1; dz <= 1; dz++) {
                    if (world.getBlockState(origin.add(dx, dy, dz)).isIn(BlockTags.LOGS)) {
                        return false;
                    }
                }
            }
        }

        Block leaves = random.nextBoolean()
                ? ModBlocks.ORANGE_MAPLE_LEAVES
                : ModBlocks.RED_MAPLE_LEAVES;

        // Centre log — always exactly 1 log, same as vanilla jungle bush
        world.setBlockState(origin,
                ModBlocks.MAPLE_LOG.getDefaultState(),
                Block.NOTIFY_ALL);

        // Bottom leaf layer — 3x3 around the log, drop random corners
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                boolean corner = Math.abs(dx) == 1 && Math.abs(dz) == 1;
                if (corner && random.nextFloat() < 0.5f) continue;
                placeLeaf(world, origin.add(dx, 0, dz), leaves);
            }
        }

        // Top leaf layer — cross + optional corners, never larger than bottom
        placeLeaf(world, origin.add(0, 1, 0), leaves);
        for (int[] o : new int[][]{{1,0},{-1,0},{0,1},{0,-1}}) {
            if (random.nextFloat() < 0.7f)
                placeLeaf(world, origin.add(o[0], 1, o[1]), leaves);
        }
        // Corners on top are rare to keep it rounded
        for (int[] o : new int[][]{{1,1},{1,-1},{-1,1},{-1,-1}}) {
            if (random.nextFloat() < 0.2f)
                placeLeaf(world, origin.add(o[0], 1, o[1]), leaves);
        }

        return true;
    }

    private static void placeLeaf(StructureWorldAccess world, BlockPos pos, Block leaves) {
        if (world.getBlockState(pos).isAir()) {
            world.setBlockState(pos,
                    leaves.getDefaultState().with(LeavesBlock.PERSISTENT, true),
                    Block.NOTIFY_ALL);
        }
    }
}
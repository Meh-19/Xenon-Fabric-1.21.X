package net.meh.xenon.world.feature;

import net.meh.xenon.block.ModBlocks;
import net.meh.xenon.block.custom.plants.RandomRotationBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/**
 * Places a small cluster of 1-3 shelf fungus on the ground near each other.
 * Each piece gets a random rotation.
 */
public class ShelfFungusClusterFeature extends Feature<MapleTreeFeatureConfig> {

    public ShelfFungusClusterFeature() {
        super(MapleTreeFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<MapleTreeFeatureConfig> ctx) {
        StructureWorldAccess world  = ctx.getWorld();
        BlockPos             origin = ctx.getOrigin();
        Random               random = ctx.getRandom();

        int count    = 1 + random.nextInt(3); // 1-3 pieces
        int placed   = 0;
        int maxTries = count * 6;

        for (int attempt = 0; attempt < maxTries && placed < count; attempt++) {
            int dx = random.nextInt(5) - 2; // spread of ±2
            int dz = random.nextInt(5) - 2;

            BlockPos candidate = findSurface(world, origin.add(dx, 0, dz));
            if (candidate == null) continue;

            BlockState below = world.getBlockState(candidate.down());
            if (!below.isIn(BlockTags.DIRT)
                    && !below.isOf(Blocks.GRASS_BLOCK)
                    && !below.isOf(Blocks.MOSS_BLOCK)
                    && !below.isIn(BlockTags.LOGS)) continue;

            if (!world.getBlockState(candidate).isAir()) continue;

            world.setBlockState(candidate,
                    ModBlocks.SHELF_FUNGUS.getDefaultState()
                            .with(RandomRotationBlock.ROTATION, random.nextInt(4)),
                    Block.NOTIFY_ALL);
            placed++;
        }

        return placed > 0;
    }

    private static BlockPos findSurface(StructureWorldAccess world, BlockPos target) {
        for (int dy = 3; dy >= -3; dy--) {
            BlockPos candidate = target.add(0, dy, 0);
            BlockState below   = world.getBlockState(candidate.down());
            BlockState at      = world.getBlockState(candidate);
            if (!below.isAir() && !below.isOf(Blocks.WATER) && at.isAir()) {
                return candidate;
            }
        }
        return null;
    }
}
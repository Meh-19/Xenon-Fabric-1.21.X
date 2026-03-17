package net.meh.xenon.world.feature;

import net.meh.xenon.block.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/**
 * Scatters cattails on ground that is directly adjacent to water.
 * Handles the two-block tall plant placement manually (lower + upper half)
 * since SimpleBlockFeature only places the lower half without the upper.
 *
 * Targets 1-block-deep water edges — shallow water margins and river banks.
 */
public class WaterEdgeCattailFeature extends Feature<MapleTreeFeatureConfig> {

    public WaterEdgeCattailFeature() {
        super(MapleTreeFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<MapleTreeFeatureConfig> ctx) {
        StructureWorldAccess world  = ctx.getWorld();
        BlockPos             origin = ctx.getOrigin();
        Random               random = ctx.getRandom();

        int placed   = 0;
        int goal     = 3 + random.nextInt(6);   // 3-8 cattails per patch
        int maxTries = goal * 5;

        for (int attempt = 0; attempt < maxTries && placed < goal; attempt++) {
            int dx = random.nextInt(11) - 5;
            int dz = random.nextInt(11) - 5;

            // Find the real surface at this XZ
            BlockPos groundPos = findSurface(world, origin.add(dx, 0, dz));
            if (groundPos == null) continue;

            // Must be on plantable ground
            BlockState groundState = world.getBlockState(groundPos.down());
            if (!groundState.isIn(BlockTags.DIRT)
                    && !groundState.isOf(Blocks.GRAVEL)
                    && !groundState.isOf(Blocks.SAND)) continue;

            // Both blocks above must be free
            if (!world.getBlockState(groundPos).isAir()) continue;
            if (!world.getBlockState(groundPos.up()).isAir()) continue;

            // Must have water horizontally adjacent (at least one direction)
            boolean nearWater = false;
            for (Direction dir : Direction.Type.HORIZONTAL) {
                BlockPos neighbor = groundPos.offset(dir);
                if (world.getBlockState(neighbor).isOf(Blocks.WATER)
                        || world.getBlockState(neighbor.down()).isOf(Blocks.WATER)) {
                    nearWater = true;
                    break;
                }
            }
            if (!nearWater) continue;

            // Place lower then upper half of the cattail
            // Replace the two setBlockState calls with just one:
            world.setBlockState(groundPos,
                    ModBlocks.CATTAIL.getDefaultState(),
                    Block.NOTIFY_ALL);
            placed++;
        }

        return placed > 0;
    }

    /** Scans ±4 blocks in Y to find first air above solid non-water ground. */
    private static BlockPos findSurface(StructureWorldAccess world, BlockPos target) {
        for (int dy = 4; dy >= -4; dy--) {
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
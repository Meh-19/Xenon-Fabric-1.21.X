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
 * Places small irregular silt patches only on ground that is directly adjacent
 * to water — rivers, ponds, lake shores.  Silt never spawns inland.
 *
 * Uses MapleTreeFeatureConfig (empty) as its config type for simplicity.
 */
public class WaterEdgeDiskFeature extends Feature<MapleTreeFeatureConfig> {

    public WaterEdgeDiskFeature() {
        super(MapleTreeFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<MapleTreeFeatureConfig> ctx) {
        StructureWorldAccess world  = ctx.getWorld();
        BlockPos             origin = ctx.getOrigin();
        Random               random = ctx.getRandom();

        // Only proceed if the origin itself is near water
        if (!isNearWater(world, origin)) return false;

        int radius  = 2 + random.nextInt(3);   // patch radius 2-4
        int placed  = 0;

        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                if (dx * dx + dz * dz > radius * radius) continue; // circular

                BlockPos surface = findSurface(world, origin.add(dx, 0, dz));
                if (surface == null) continue;

                // The block below the air must be replaceable dirt/grass/gravel/sand
                BlockState below = world.getBlockState(surface.down());
                if (!isReplaceable(below)) continue;

                // Must be near water (at surface level or one below)
                if (!isNearWater(world, surface)) continue;

                // Replace the surface block with silt (below the air position)
                world.setBlockState(surface.down(),
                        ModBlocks.SILT.getDefaultState(),
                        Block.NOTIFY_ALL);
                placed++;
            }
        }

        return placed > 0;
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    /** Scans ±4 Y to find the first air block above solid non-water ground. */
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

    /** Returns true if any horizontally adjacent block (at pos or pos.down) is water. */
    private static boolean isNearWater(StructureWorldAccess world, BlockPos pos) {
        for (Direction dir : Direction.Type.HORIZONTAL) {
            BlockPos neighbor = pos.offset(dir);
            if (world.getBlockState(neighbor).isOf(Blocks.WATER)
                    || world.getBlockState(neighbor.down()).isOf(Blocks.WATER)) {
                return true;
            }
        }
        return false;
    }

    /** Returns true for blocks that silt can replace at the surface. */
    private static boolean isReplaceable(BlockState state) {
        return state.isIn(BlockTags.DIRT)
                || state.isOf(Blocks.GRASS_BLOCK)
                || state.isOf(Blocks.GRAVEL)
                || state.isOf(Blocks.SAND)
                || state.isOf(Blocks.COARSE_DIRT);
    }
}
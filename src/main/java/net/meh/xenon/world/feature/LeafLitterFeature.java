package net.meh.xenon.world.feature;

import net.meh.xenon.block.ModBlocks;
import net.meh.xenon.block.custom.plants.RandomRotationBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/**
 * Scatters dried leaf litter on the ground.
 * Only places on top of grass blocks — never floats above plants or leaves.
 * Produces a natural irregular patch shape.
 */
public class LeafLitterFeature extends Feature<MapleTreeFeatureConfig> {

    public LeafLitterFeature() {
        super(MapleTreeFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<MapleTreeFeatureConfig> ctx) {
        StructureWorldAccess world  = ctx.getWorld();
        BlockPos             origin = ctx.getOrigin();
        Random               random = ctx.getRandom();

        int radius  = 2 + random.nextInt(3); // patch radius 2-4
        int tries   = 4 + random.nextInt(6); // 4-9 pieces per patch
        int placed  = 0;

        for (int attempt = 0; attempt < tries * 3 && placed < tries; attempt++) {
            int dx = random.nextInt(radius * 2 + 1) - radius;
            int dz = random.nextInt(radius * 2 + 1) - radius;

            // Circular shape
            if (dx * dx + dz * dz > radius * radius) continue;

            BlockPos check = origin.add(dx, 0, dz);

            // Scan a small range to find the surface
            BlockPos surface = findGrassSurface(world, check);
            if (surface == null) continue;

            // Place leaf litter on top of the grass block
            BlockPos placePos = surface.up();
            if (!world.getBlockState(placePos).isAir()) continue;

            world.setBlockState(placePos,
                    ModBlocks.DRIED_LEAF_LITTER.getDefaultState()
                            .with(RandomRotationBlock.ROTATION, random.nextInt(4)),
                    Block.NOTIFY_ALL);
            placed++;
        }

        return placed > 0;
    }

    /**
     * Scans ±3 Y to find a grass block with air above it.
     * Returns the grass block position (not the air above it).
     */
    private static BlockPos findGrassSurface(StructureWorldAccess world, BlockPos target) {
        for (int dy = 3; dy >= -3; dy--) {
            BlockPos candidate = target.add(0, dy, 0);
            BlockState state   = world.getBlockState(candidate);
            BlockState above   = world.getBlockState(candidate.up());
            if (state.isOf(Blocks.GRASS_BLOCK) && above.isAir()) {
                return candidate;
            }
        }
        return null;
    }
}
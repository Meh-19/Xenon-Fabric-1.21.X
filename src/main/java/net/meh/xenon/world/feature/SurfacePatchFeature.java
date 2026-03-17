package net.meh.xenon.world.feature;

import net.meh.xenon.block.ModBlocks;
import net.meh.xenon.block.custom.DecorationBlock;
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
 * Places an irregular disk of dried silt and packed dirt by directly
 * replacing grass/dirt surface blocks.
 * After placing each block, has a small chance to place decorations
 * on top: brown mushroom, shelf fungus, or rocks/pebbles.
 */
public class SurfacePatchFeature extends Feature<MapleTreeFeatureConfig> {

    public SurfacePatchFeature() {
        super(MapleTreeFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<MapleTreeFeatureConfig> ctx) {
        StructureWorldAccess world  = ctx.getWorld();
        BlockPos             origin = ctx.getOrigin();
        Random               random = ctx.getRandom();

        int radius  = 4 + random.nextInt(3); // radius 4-6, up from 2-4
        int placed  = 0;

        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                float dist = dx * dx + dz * dz;
                if (dist > radius * radius + random.nextFloat()) continue;

                BlockPos surface = findReplaceableSurface(world, origin.add(dx, 0, dz));
                if (surface == null) continue;

                // 60% dried silt, 40% packed dirt
                BlockState replacement = random.nextFloat() < 0.6f
                        ? ModBlocks.DRIED_SILT.getDefaultState()
                        : ModBlocks.PACKED_DIRT.getDefaultState();

                world.setBlockState(surface, replacement, Block.NOTIFY_ALL);
                placed++;

                // Decorations on top — ~15% chance per block
                if (random.nextFloat() < 0.15f) {
                    BlockPos above = surface.up();
                    if (world.getBlockState(above).isAir()) {
                        world.setBlockState(above, pickDecoration(random), Block.NOTIFY_ALL);
                    }
                }
            }
        }

        return placed > 0;
    }

    /**
     * Randomly picks one of: brown mushroom, shelf fungus (random rotation),
     * rock (random count), or pebbles (random count).
     */
    private BlockState pickDecoration(Random random) {
        int roll = random.nextInt(4);
        return switch (roll) {
            case 0 -> Blocks.BROWN_MUSHROOM.getDefaultState();
            case 1 -> ModBlocks.SHELF_FUNGUS.getDefaultState()
                    .with(RandomRotationBlock.ROTATION, random.nextInt(4));
            case 2 -> ModBlocks.ROCK.getDefaultState()
                    .with(DecorationBlock.COUNT, 1 + random.nextInt(3));
            default -> ModBlocks.PEBBLES.getDefaultState()
                    .with(DecorationBlock.COUNT, 1 + random.nextInt(3));
        };
    }

    private static BlockPos findReplaceableSurface(StructureWorldAccess world, BlockPos target) {
        for (int dy = 3; dy >= -3; dy--) {
            BlockPos candidate = target.add(0, dy, 0);
            BlockState state   = world.getBlockState(candidate);
            BlockState above   = world.getBlockState(candidate.up());
            if ((state.isOf(Blocks.GRASS_BLOCK)
                    || state.isIn(BlockTags.DIRT)
                    || state.isOf(Blocks.COARSE_DIRT)
                    || state.isOf(ModBlocks.LOAM))
                    && above.isAir()) {
                return candidate;
            }
        }
        return null;
    }
}
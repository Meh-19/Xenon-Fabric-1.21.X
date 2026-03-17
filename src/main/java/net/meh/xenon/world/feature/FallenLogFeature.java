package net.meh.xenon.world.feature;

import net.meh.xenon.block.ModBlocks;
import net.meh.xenon.block.custom.plants.RandomRotationBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PillarBlock;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/**
 * Places a horizontal oak log (3-5 blocks long) on flat ground.
 * Shelf fungus spawns on top of log segments (~25% chance per segment).
 */
public class FallenLogFeature extends Feature<MapleTreeFeatureConfig> {

    public FallenLogFeature() {
        super(MapleTreeFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<MapleTreeFeatureConfig> ctx) {
        StructureWorldAccess world  = ctx.getWorld();
        BlockPos             origin = ctx.getOrigin();
        Random               random = ctx.getRandom();

        BlockState ground = world.getBlockState(origin.down());
        if (!ground.isIn(BlockTags.DIRT)
                && !ground.isOf(Blocks.GRASS_BLOCK)
                && !ground.isOf(Blocks.MOSS_BLOCK)
                && !ground.isOf(Blocks.GRAVEL)) {
            return false;
        }

        int logY = origin.getY();

        Direction.Axis axis = random.nextBoolean() ? Direction.Axis.X : Direction.Axis.Z;
        BlockState logState = Blocks.OAK_LOG.getDefaultState().with(PillarBlock.AXIS, axis);

        int length      = 3 + random.nextInt(3);
        int startOffset = -(length / 2) + random.nextInt(2);

        // Flat-ground pre-check — all segments must be at same Y with solid ground below
        for (int i = 0; i < length; i++) {
            int offset = startOffset + i;
            BlockPos segPos = axis == Direction.Axis.X
                    ? new BlockPos(origin.getX() + offset, logY, origin.getZ())
                    : new BlockPos(origin.getX(), logY, origin.getZ() + offset);

            BlockState below = world.getBlockState(segPos.down());
            BlockState at    = world.getBlockState(segPos);

            if (below.isAir() || below.isOf(Blocks.WATER) || below.isReplaceable()) return false;
            if (!at.isAir() && !at.isIn(BlockTags.REPLACEABLE)) return false;
        }

        int placed = 0;
        for (int i = 0; i < length; i++) {
            int offset = startOffset + i;
            BlockPos segPos = axis == Direction.Axis.X
                    ? new BlockPos(origin.getX() + offset, logY, origin.getZ())
                    : new BlockPos(origin.getX(), logY, origin.getZ() + offset);

            world.setBlockState(segPos, logState, Block.NOTIFY_ALL);
            placed++;

            // Shelf fungus on top of log — ~25% chance per segment
            if (random.nextFloat() < 0.25f) {
                BlockPos above = segPos.up();
                if (world.getBlockState(above).isAir()) {
                    world.setBlockState(above,
                            ModBlocks.SHELF_FUNGUS.getDefaultState()
                                    .with(RandomRotationBlock.ROTATION, random.nextInt(4)),
                            Block.NOTIFY_ALL);
                }
            }
        }

        return placed > 0;
    }
}
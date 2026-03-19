package net.meh.xenon.world.feature;

import net.meh.xenon.block.ModBlocks;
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
 * Combined mycena patch — scatters orange_mycena and tall_orange_mycena,
 * with a ~20% chance of also spawning a full OrangeMycenaFeature mushroom
 * in the same patch. Replaces both MYCENA_PATCH and ORANGE_MYCENA_FEATURE
 * placed features in world gen.
 */
public class MycenaPatchFeature extends Feature<MapleTreeFeatureConfig> {

    public MycenaPatchFeature() {
        super(MapleTreeFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<MapleTreeFeatureConfig> ctx) {
        StructureWorldAccess world  = ctx.getWorld();
        BlockPos             origin = ctx.getOrigin();
        Random               random = ctx.getRandom();

        int placed  = 0;
        int tries   = 12 + random.nextInt(12); // 12-24 attempts per patch

        for (int i = 0; i < tries; i++) {
            int dx = random.nextInt(9) - 4;
            int dz = random.nextInt(9) - 4;

            BlockPos surface = findSurface(world, origin.add(dx, 0, dz));
            if (surface == null) continue;

            BlockState below = world.getBlockState(surface.down());
            if (!below.isIn(BlockTags.DIRT) && !below.isOf(Blocks.GRASS_BLOCK)) continue;
            if (!world.getBlockState(surface).isAir()) continue;

            // 35% tall, 65% short
            BlockState decor = random.nextFloat() < 0.35f
                    ? ModBlocks.TALL_ORANGE_MYCENA.getDefaultState()
                    : ModBlocks.ORANGE_MYCENA.getDefaultState();

            world.setBlockState(surface, decor, Block.NOTIFY_ALL);
            placed++;
        }

        // ~20% chance to also spawn a full mushroom nearby
        if (random.nextFloat() < 0.20f) {
            int dx = random.nextInt(7) - 3;
            int dz = random.nextInt(7) - 3;
            BlockPos mushroomPos = findSurface(world, origin.add(dx, 0, dz));
            if (mushroomPos != null) {
                OrangeMycenaFeature.generateAt(world, mushroomPos, random);

            }
        }

        return placed > 0;
    }

    private static BlockPos findSurface(StructureWorldAccess world, BlockPos target) {
        for (int dy = 3; dy >= -3; dy--) {
            BlockPos c = target.add(0, dy, 0);
            BlockState below = world.getBlockState(c.down());
            BlockState at    = world.getBlockState(c);
            if (!below.isAir() && !below.isOf(Blocks.WATER) && at.isAir()) {
                return c;
            }
        }
        return null;
    }
}
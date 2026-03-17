package net.meh.xenon.world.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.meh.xenon.block.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.FeatureConfig;
import net.minecraft.world.gen.feature.util.FeatureContext;

/**
 * Places one of five hardcoded stone mound variants.
 * When config.decorations() is false (used for slate water mound),
 * only the main stone type is placed — no rocks or pebbles.
 */
public class StoneMoundFeature extends Feature<StoneMoundFeature.Config> {

    private static final IntProperty COUNT = IntProperty.of("count", 1, 3);

    private static final int STONE  = 0;
    private static final int ROCK   = 1;
    private static final int PEBBLE = 2;

    private static final int[][] V0 = {
            {0,0,0,STONE},{0,0,1,STONE},{0,0,2,STONE},{0,0,3,STONE},
            {1,0,0,STONE},{1,0,1,STONE},{1,0,2,STONE},{1,0,3,STONE},
            {2,0,0,ROCK}, {2,0,1,STONE},{2,0,2,STONE},{2,0,3,STONE},
            {3,0,1,STONE},{3,0,2,STONE},{3,0,3,STONE},
            {0,1,0,STONE},{0,1,1,STONE},
            {1,1,0,STONE},{1,1,1,STONE},{1,1,2,STONE},
            {2,1,1,STONE},{2,1,2,STONE},{2,1,3,STONE},
            {3,1,2,STONE},{3,1,3,STONE},
            {1,2,1,STONE},{1,2,2,STONE},{2,2,1,STONE},{2,2,2,STONE},
            {3,2,3,ROCK},
            {1,3,1,ROCK},
    };
    private static final int[] SZ0 = {4, 4};

    private static final int[][] V1 = {
            {0,0,0,STONE},{0,0,1,STONE},
            {1,0,0,STONE},{1,0,1,STONE},{1,0,2,STONE},{1,0,3,STONE},{1,0,4,ROCK},
            {2,0,0,PEBBLE},{2,0,1,STONE},{2,0,2,STONE},{2,0,3,STONE},
            {3,0,1,STONE},{3,0,2,STONE},{3,0,3,STONE},
            {1,1,0,ROCK},{1,1,1,STONE},{1,1,2,STONE},
            {2,1,1,STONE},{2,1,2,STONE},{2,1,3,STONE},
            {3,1,1,PEBBLE},{3,1,2,STONE},{3,1,3,STONE},
            {1,2,1,STONE},{1,2,2,STONE},{2,2,1,STONE},{2,2,2,STONE},
            {2,3,2,ROCK},
    };
    private static final int[] SZ1 = {4, 5};

    private static final int[][] V2 = {
            {0,0,1,STONE},{0,0,2,STONE},{0,0,3,STONE},
            {1,0,0,STONE},{1,0,1,STONE},{1,0,2,STONE},{1,0,3,ROCK},
            {2,0,0,STONE},{2,0,1,STONE},
            {0,1,1,STONE},{0,1,2,STONE},{1,1,1,STONE},{1,1,2,STONE},
            {0,2,1,PEBBLE},
    };
    private static final int[] SZ2 = {3, 4};

    private static final int[][] V3 = {
            {0,0,0,STONE},{0,0,1,STONE},
            {1,0,0,STONE},{1,0,1,STONE},{1,0,2,STONE},
            {2,0,0,PEBBLE},{2,0,1,STONE},{2,0,2,STONE},
            {0,1,0,STONE},{0,1,1,STONE},
            {1,1,0,STONE},{1,1,1,STONE},{1,1,2,ROCK},
            {2,1,1,PEBBLE},
            {0,2,0,PEBBLE},{1,2,1,PEBBLE},
    };
    private static final int[] SZ3 = {3, 3};

    private static final int[][] V4 = {
            {0,0,1,ROCK},
            {1,0,0,STONE},{1,0,1,STONE},
            {2,0,0,STONE},{2,0,1,STONE},
            {2,1,0,PEBBLE},
    };
    private static final int[] SZ4 = {3, 2};

    private static final int[][][] VARIANTS = {V0, V1, V2, V3, V4};
    private static final int[][]   SIZES    = {SZ0, SZ1, SZ2, SZ3, SZ4};

    public StoneMoundFeature() {
        super(Config.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<Config> ctx) {
        StructureWorldAccess world  = ctx.getWorld();
        BlockPos             origin = ctx.getOrigin();
        Random               random = ctx.getRandom();
        Config               config = ctx.getConfig();

        // origin = first solid block (OCEAN_FLOOR_WG for water mound,
        // WORLD_SURFACE_WG for land mounds). Abort if it's air.
        BlockState surfaceBlock = world.getBlockState(origin);
        if (surfaceBlock.isAir() || surfaceBlock.isReplaceable()) return false;

        int vi      = random.nextInt(VARIANTS.length);
        int[][] var = VARIANTS[vi];
        int sizeX   = SIZES[vi][0];
        int sizeZ   = SIZES[vi][1];

        boolean mirrorX = random.nextBoolean();
        boolean mirrorZ = random.nextBoolean();

        int offX = sizeX / 2;
        int offZ = sizeZ / 2;

        boolean anyPlaced = false;

        for (int[] blk : var) {
            int bx = blk[0], by = blk[1], bz = blk[2], type = blk[3];

            // Skip decorations when disabled (water mound)
            if (!config.decorations() && type != STONE) continue;

            int rx = mirrorX ? (sizeX - 1 - bx) : bx;
            int rz = mirrorZ ? (sizeZ - 1 - bz) : bz;

            // y=0 → origin (the surface/floor block itself gets replaced)
            // y=1 → origin.up() (first block above surface)
            BlockPos pos = origin.add(rx - offX, by - 1, rz - offZ);

            BlockState state = buildState(type, config, random);
            if (state == null) continue;

            BlockState current = world.getBlockState(pos);

            boolean canPlace = (by == 0)
                    ? (!current.isAir())
                    : (current.isAir() || current.isOf(Blocks.WATER));

            if (canPlace) {
                world.setBlockState(pos, state, Block.NOTIFY_ALL);
                anyPlaced = true;
            }
        }

        return anyPlaced;
    }

    private BlockState buildState(int type, Config config, Random random) {
        return switch (type) {
            case STONE  -> config.stoneState();
            case ROCK   -> decorState(ModBlocks.ROCK.getDefaultState(),    random, config.waterlogged());
            case PEBBLE -> decorState(ModBlocks.PEBBLES.getDefaultState(), random, config.waterlogged());
            default     -> null;
        };
    }

    private static BlockState decorState(BlockState base, Random random, boolean waterlogged) {
        if (base.contains(COUNT)) {
            base = base.with(COUNT, 1 + random.nextInt(3));
        }
        if (waterlogged && base.contains(Properties.WATERLOGGED)) {
            base = base.with(Properties.WATERLOGGED, true);
        }
        return base;
    }

    public record Config(BlockState stoneState, boolean waterlogged, boolean decorations) implements FeatureConfig {
        public static final Codec<Config> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        BlockState.CODEC.fieldOf("stone_state").forGetter(Config::stoneState),
                        Codec.BOOL.fieldOf("waterlogged").forGetter(Config::waterlogged),
                        Codec.BOOL.fieldOf("decorations").forGetter(Config::decorations)
                ).apply(instance, Config::new));
    }
}
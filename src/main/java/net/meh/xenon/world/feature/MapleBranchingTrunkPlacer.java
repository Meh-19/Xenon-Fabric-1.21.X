package net.meh.xenon.world.feature;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import net.minecraft.world.gen.trunk.TrunkPlacer;
import net.minecraft.world.gen.trunk.TrunkPlacerType;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

/**
 * Tall straight trunk with 3 single-block horizontal branch arms, modelled on
 * the orange/red_maple_4 NBT (19-block trunk, arms at Y≈6, 10, 13).
 *
 * Pair with: BlobFoliagePlacer(radius=1, offset=0, height=3)
 */
public class MapleBranchingTrunkPlacer extends TrunkPlacer {

    public static final MapCodec<MapleBranchingTrunkPlacer> CODEC =
            RecordCodecBuilder.mapCodec(instance ->
                    fillTrunkPlacerFields(instance).apply(instance, MapleBranchingTrunkPlacer::new));

    private static final Direction[] HORIZONTALS = {
            Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST
    };

    public MapleBranchingTrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight) {
        super(baseHeight, firstRandomHeight, secondRandomHeight);
    }

    @Override
    protected TrunkPlacerType<?> getType() {
        return ModTrunkPlacers.MAPLE_BRANCHING_TRUNK;
    }

    @Override
    public List<FoliagePlacer.TreeNode> generate(
            TestableWorld world,
            BiConsumer<BlockPos, BlockState> replacer,
            Random random,
            int height,
            BlockPos startPos,
            TreeFeatureConfig config) {

        setToDirt(world, replacer, random, startPos.down(), config);

        List<FoliagePlacer.TreeNode> nodes = new ArrayList<>();
        BlockPos.Mutable mutable = new BlockPos.Mutable();

        // Straight trunk
        for (int dy = 0; dy < height; dy++) {
            getAndSetState(world, replacer, random,
                    mutable.set(startPos.getX(), startPos.getY() + dy, startPos.getZ()), config);
        }

        // Three branch arms at ~1/3, 1/2, 2/3 of trunk height
        int[] branchYs = { height / 3, height / 2, (height * 2) / 3 };

        Direction[] dirs = HORIZONTALS.clone();
        shuffleDirections(dirs, random);

        for (int i = 0; i < 3; i++) {
            Direction dir = dirs[i];
            mutable.set(
                    startPos.getX() + dir.getOffsetX(),
                    startPos.getY() + branchYs[i],
                    startPos.getZ() + dir.getOffsetZ()
            );
            getAndSetState(world, replacer, random, mutable, config);

            // Small foliage cluster at the tip (radius 0 → uses placer's base radius)
            nodes.add(new FoliagePlacer.TreeNode(
                    new BlockPos(mutable.getX(), mutable.getY() + 1, mutable.getZ()),
                    0, false));
        }

        // Top canopy — foliageRadius 1 makes it one step larger than branch tips
        nodes.add(new FoliagePlacer.TreeNode(startPos.up(height), 1, false));

        return nodes;
    }

    private static void shuffleDirections(Direction[] dirs, Random random) {
        for (int i = 3; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Direction tmp = dirs[i]; dirs[i] = dirs[j]; dirs[j] = tmp;
        }
    }
}
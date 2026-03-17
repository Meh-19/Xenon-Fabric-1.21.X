package net.meh.xenon.world.feature;

import net.meh.xenon.Xenon;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.trunk.TrunkPlacerType;

public final class ModTrunkPlacers {

    /**
     * Custom trunk placer for the tall maple variant (tree_4 shape).
     * Must be registered before ModFeatures.register() in Xenon.onInitialize().
     */
    public static final TrunkPlacerType<MapleBranchingTrunkPlacer> MAPLE_BRANCHING_TRUNK =
            Registry.register(
                    Registries.TRUNK_PLACER_TYPE,
                    Identifier.of(Xenon.MOD_ID, "maple_branching_trunk"),
                    new TrunkPlacerType<>(MapleBranchingTrunkPlacer.CODEC)
            );

    /** Call in Xenon.onInitialize() BEFORE ModFeatures.register(). */
    public static void register() {}

    private ModTrunkPlacers() {}
}
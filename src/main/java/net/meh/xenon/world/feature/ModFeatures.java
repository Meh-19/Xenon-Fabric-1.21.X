package net.meh.xenon.world.feature;

import net.meh.xenon.Xenon;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.Feature;

public final class ModFeatures {

    public static final Feature<MapleTreeFeatureConfig> ORANGE_MYCENA_FEATURE =
            Registry.register(Registries.FEATURE,
                    Identifier.of(Xenon.MOD_ID, "orange_mycena_feature"),
                    new OrangeMycenaFeature());

    public static final Feature<MapleTreeFeatureConfig> MYCENA_PATCH =
            Registry.register(Registries.FEATURE,
                    Identifier.of(Xenon.MOD_ID, "mycena_patch"),
                    new MycenaPatchFeature());

    public static final Feature<MapleTreeFeatureConfig> MAPLE_TREE =
            Registry.register(Registries.FEATURE,
                    Identifier.of(Xenon.MOD_ID, "maple_tree"),
                    new MapleTreeFeature());

    public static final Feature<FirTreeFeatureConfig> FIR_TREE =
            Registry.register(Registries.FEATURE,
                    Identifier.of(Xenon.MOD_ID, "fir_tree"),
                    new FirTreeFeature());

    public static final Feature<MapleTreeFeatureConfig> MAPLE_BUSH =
            Registry.register(Registries.FEATURE,
                    Identifier.of(Xenon.MOD_ID, "maple_bush"),
                    new MapleBushFeature());

    public static final Feature<StoneMoundFeature.Config> STONE_MOUND =
            Registry.register(Registries.FEATURE,
                    Identifier.of(Xenon.MOD_ID, "stone_mound"),
                    new StoneMoundFeature());

    public static final Feature<MapleTreeFeatureConfig> FALLEN_OAK_LOG =
            Registry.register(Registries.FEATURE,
                    Identifier.of(Xenon.MOD_ID, "fallen_oak_log"),
                    new FallenLogFeature());

    public static final Feature<MapleTreeFeatureConfig> WATER_EDGE_CATTAIL =
            Registry.register(Registries.FEATURE,
                    Identifier.of(Xenon.MOD_ID, "water_edge_cattail"),
                    new WaterEdgeCattailFeature());

    public static final Feature<MapleTreeFeatureConfig> WATER_EDGE_SILT =
            Registry.register(Registries.FEATURE, Identifier.of(Xenon.MOD_ID, "water_edge_silt"),
                    new WaterEdgeDiskFeature());

    public static final Feature<MapleTreeFeatureConfig> LEAF_LITTER =
            Registry.register(Registries.FEATURE,
                    Identifier.of(Xenon.MOD_ID, "leaf_litter"),
                    new LeafLitterFeature());

    public static final Feature<MapleTreeFeatureConfig> SURFACE_PATCH =
            Registry.register(Registries.FEATURE,
                    Identifier.of(Xenon.MOD_ID, "surface_patch"),
                    new SurfacePatchFeature());

    public static final Feature<MapleTreeFeatureConfig> SHELF_FUNGUS_CLUSTER =
            Registry.register(Registries.FEATURE,
                    Identifier.of(Xenon.MOD_ID, "shelf_fungus_cluster"),
                    new ShelfFungusClusterFeature());

    public static void register() {}

    private ModFeatures() {}
}
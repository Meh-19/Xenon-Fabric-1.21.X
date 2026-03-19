package net.meh.xenon.world;

import net.meh.xenon.Xenon;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.placementmodifier.*;

import java.util.List;

public class ModPlacedFeatures {

    public static final RegistryKey<PlacedFeature> ORANGE_MYCENA_FEATURE = key("orange_mycena_feature");
    public static final RegistryKey<PlacedFeature> LEAF_LITTER_PATCH    = key("leaf_litter_patch");
    public static final RegistryKey<PlacedFeature> SHELF_FUNGUS_CLUSTER = key("shelf_fungus_cluster");
    public static final RegistryKey<PlacedFeature> WATER_SILT_DISK      = key("water_silt_disk");
    public static final RegistryKey<PlacedFeature> DRY_GRASS_PATCH      = key("dry_grass_patch");
    public static final RegistryKey<PlacedFeature> PLATINUM_ORE_PLACED     = key("platinum_ore_placed");
    public static final RegistryKey<PlacedFeature> RUBY_ORE_PLACED         = key("ruby_ore_placed");
    public static final RegistryKey<PlacedFeature> SLATE_SHEET             = key("slate_sheet");
    public static final RegistryKey<PlacedFeature> SURFACE_PATCH   = key("surface_patch");

    // Backward-compat aliases for ModOreGeneration
    public static final RegistryKey<PlacedFeature> PLATINUM_ORE_PLACED_KEY = PLATINUM_ORE_PLACED;
    public static final RegistryKey<PlacedFeature> RUBY_ORE_PLACED_KEY     = RUBY_ORE_PLACED;

    public static final RegistryKey<PlacedFeature> RARE_BIRCH   = key("rare_birch");
    public static final RegistryKey<PlacedFeature> MAPLE_OAK    = key("maple_oak");

    public static final RegistryKey<PlacedFeature> MAPLE_TREES             = key("maple_trees");
    public static final RegistryKey<PlacedFeature> MAPLE_BUSHES            = key("maple_bushes");


    public static final RegistryKey<PlacedFeature> CLOVER_PATCH            = key("clover_patch");
    public static final RegistryKey<PlacedFeature> SHORT_GRASS_PATCH       = key("short_grass_patch");
    public static final RegistryKey<PlacedFeature> FLOWER_PATCH            = key("flower_patch");
    public static final RegistryKey<PlacedFeature> MYCENA_PATCH            = key("mycena_patch");
    public static final RegistryKey<PlacedFeature> MUSHROOM_PATCH          = key("mushroom_patch");
    public static final RegistryKey<PlacedFeature> PUMPKIN_PATCH           = key("pumpkin_patch");
    public static final RegistryKey<PlacedFeature> LILY_PAD_PATCH          = key("lily_pad_patch");
    public static final RegistryKey<PlacedFeature> SMALL_LILY_PATCH        = key("small_lily_patch");

    // ── Stone mounds ──────────────────────────────────────────────────────────

    public static final RegistryKey<PlacedFeature> DIORITE_MOUND           = key("diorite_mound");
    public static final RegistryKey<PlacedFeature> ANDESITE_MOUND          = key("andesite_mound");
    public static final RegistryKey<PlacedFeature> GRANITE_MOUND           = key("granite_mound");
    public static final RegistryKey<PlacedFeature> SLATE_WATER_MOUND       = key("slate_water_mound");

    // ── Structures ────────────────────────────────────────────────────────────

    public static final RegistryKey<PlacedFeature> FALLEN_OAK_LOG          = key("fallen_oak_log");
    public static final RegistryKey<PlacedFeature> CATTAILS                 = key("cattails");

    // ── Bootstrap ─────────────────────────────────────────────────────────────

    public static void bootstrap(Registerable<PlacedFeature> context) {
        var cf = context.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);

        // ── Ores ─────────────────────────────────────────────────────────────

        register(context, RUBY_ORE_PLACED,
                cf.getOrThrow(ModConfiguredFeatures.RUBY_ORE_KEY),
                ModOrePlacement.modifiersWithCount(8,
                        HeightRangePlacementModifier.trapezoid(YOffset.fixed(-80), YOffset.fixed(80))));

        register(context, PLATINUM_ORE_PLACED,
                cf.getOrThrow(ModConfiguredFeatures.PLATINUM_ORE_KEY),
                ModOrePlacement.modifiersWithCount(4,
                        HeightRangePlacementModifier.trapezoid(YOffset.fixed(-80), YOffset.fixed(30))));

        context.register(SLATE_SHEET, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.SLATE_SHEET),
                List.of(
                        CountPlacementModifier.of(4),
                        HeightRangePlacementModifier.trapezoid(YOffset.fixed(-48), YOffset.fixed(32)),
                        SquarePlacementModifier.of(),
                        BiomePlacementModifier.of()
                )));

        // ── Trees ─────────────────────────────────────────────────────────────

        context.register(MAPLE_TREES, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.MAPLE_TREE),
                List.of(
                        PlacedFeatures.createCountExtraModifier(8, 0.1F, 1),
                        SquarePlacementModifier.of(),
                        SurfaceWaterDepthFilterPlacementModifier.of(0),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        context.register(MAPLE_BUSHES, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.MAPLE_BUSH),
                List.of(
                        PlacedFeatures.createCountExtraModifier(1, 0.1F, 1),
                        SquarePlacementModifier.of(),
                        SurfaceWaterDepthFilterPlacementModifier.of(0),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        // ── Surface patches ───────────────────────────────────────────────────

        // ── Plant patches ─────────────────────────────────────────────────────

        context.register(CLOVER_PATCH, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.CLOVER_PATCH),
                List.of(
                        RarityFilterPlacementModifier.of(4),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        context.register(SHORT_GRASS_PATCH, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.SHORT_GRASS_PATCH),
                List.of(
                        CountPlacementModifier.of(6),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        context.register(FLOWER_PATCH, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.FLOWER_PATCH),
                List.of(
                        RarityFilterPlacementModifier.of(3),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        context.register(MYCENA_PATCH, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.MYCENA_PATCH),
                List.of(
                        RarityFilterPlacementModifier.of(6),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));


        context.register(MUSHROOM_PATCH, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.MUSHROOM_PATCH),
                List.of(
                        RarityFilterPlacementModifier.of(5),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        context.register(PUMPKIN_PATCH, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.PUMPKIN_PATCH),
                List.of(
                        RarityFilterPlacementModifier.of(4),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.OCEAN_FLOOR_WG),
                        BiomePlacementModifier.of()
                )));

        context.register(LILY_PAD_PATCH, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.LILY_PAD_PATCH),
                List.of(
                        RarityFilterPlacementModifier.of(3),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        context.register(SMALL_LILY_PATCH, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.SMALL_LILY_PATCH),
                List.of(
                        RarityFilterPlacementModifier.of(4),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        // ── Stone mounds ──────────────────────────────────────────────────────

        context.register(DIORITE_MOUND, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.DIORITE_MOUND),
                List.of(
                        RarityFilterPlacementModifier.of(8),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        context.register(ANDESITE_MOUND, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.ANDESITE_MOUND),
                List.of(
                        RarityFilterPlacementModifier.of(8),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        context.register(GRANITE_MOUND, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.GRANITE_MOUND),
                List.of(
                        RarityFilterPlacementModifier.of(8),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        context.register(SLATE_WATER_MOUND, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.SLATE_WATER_MOUND),
                List.of(
                        RarityFilterPlacementModifier.of(10),
                        SquarePlacementModifier.of(),
                        SurfaceWaterDepthFilterPlacementModifier.of(1), // exactly 1 block deep
                        HeightmapPlacementModifier.of(Heightmap.Type.OCEAN_FLOOR_WG),
                        BiomePlacementModifier.of()
                )));

        // ── Structures ────────────────────────────────────────────────────────

        context.register(FALLEN_OAK_LOG, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.FALLEN_OAK_LOG),
                List.of(
                        RarityFilterPlacementModifier.of(6),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        context.register(CATTAILS, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.CATTAILS),
                List.of(
                        RarityFilterPlacementModifier.of(2),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        // ADD in bootstrap():
        context.register(WATER_SILT_DISK, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.WATER_SILT_DISK),
                List.of(
                        RarityFilterPlacementModifier.of(3),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.OCEAN_FLOOR_WG),
                        BiomePlacementModifier.of()
                )));

        context.register(DRY_GRASS_PATCH, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.DRY_GRASS_PATCH),
                List.of(
                        RarityFilterPlacementModifier.of(3),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        context.register(SURFACE_PATCH, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.SURFACE_PATCH),
                List.of(
                        RarityFilterPlacementModifier.of(3),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.OCEAN_FLOOR_WG), // ← solid block level
                        BiomePlacementModifier.of()
                )));

        context.register(SHELF_FUNGUS_CLUSTER, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.SHELF_FUNGUS_CLUSTER),
                List.of(
                        RarityFilterPlacementModifier.of(5),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        context.register(LEAF_LITTER_PATCH, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.LEAF_LITTER_PATCH),
                List.of(
                        CountPlacementModifier.of(3),
                        SquarePlacementModifier.of(),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));
        context.register(RARE_BIRCH, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.MAPLE_BIRCH_TREE),  // ← your key
                List.of(
                        RarityFilterPlacementModifier.of(32),
                        SquarePlacementModifier.of(),
                        SurfaceWaterDepthFilterPlacementModifier.of(0),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));

        context.register(MAPLE_OAK, new PlacedFeature(
                cf.getOrThrow(ModConfiguredFeatures.MAPLE_OAK_TREE),    // ← your key
                List.of(
                        RarityFilterPlacementModifier.of(8),
                        SquarePlacementModifier.of(),
                        SurfaceWaterDepthFilterPlacementModifier.of(0),
                        HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG),
                        BiomePlacementModifier.of()
                )));
    }

    public static RegistryKey<PlacedFeature> key(String name) {
        return RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(Xenon.MOD_ID, name));
    }

    private static void register(Registerable<PlacedFeature> context,
                                 RegistryKey<PlacedFeature> key,
                                 RegistryEntry<ConfiguredFeature<?, ?>> config,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(config, List.copyOf(modifiers)));
    }
}
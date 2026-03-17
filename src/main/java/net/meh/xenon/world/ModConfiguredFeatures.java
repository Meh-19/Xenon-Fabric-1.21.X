package net.meh.xenon.world;

import net.meh.xenon.Xenon;
import net.meh.xenon.block.ModBlocks;
import net.meh.xenon.world.feature.MapleTreeFeatureConfig;
import net.meh.xenon.world.feature.ModFeatures;
import net.meh.xenon.world.feature.StoneMoundFeature;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.structure.rule.RuleTest;
import net.minecraft.structure.rule.TagMatchRuleTest;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DataPool;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.stateprovider.WeightedBlockStateProvider;

import java.util.List;

public class ModConfiguredFeatures {

    // ── Ore keys (unchanged) ──────────────────────────────────────────────────

    public static final RegistryKey<ConfiguredFeature<?, ?>> PLATINUM_ORE_KEY = key("platinum_ore");
    public static final RegistryKey<ConfiguredFeature<?, ?>> RUBY_ORE_KEY     = key("ruby_ore");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SLATE_SHEET      = key("slate_sheet");

    // ── Maple trees ───────────────────────────────────────────────────────────

    public static final RegistryKey<ConfiguredFeature<?, ?>> MAPLE_TREE       = key("maple_tree");
    public static final RegistryKey<ConfiguredFeature<?, ?>> MAPLE_BUSH       = key("maple_bush");

    // ── Plant patches (Feature.RANDOM_PATCH) ─────────────────────────────────
    public static final RegistryKey<ConfiguredFeature<?, ?>> LEAF_LITTER_PATCH    = key("leaf_litter_patch");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SHELF_FUNGUS_CLUSTER = key("shelf_fungus_cluster");

    public static final RegistryKey<ConfiguredFeature<?, ?>> CLOVER_PATCH     = key("clover_patch");
    public static final RegistryKey<ConfiguredFeature<?, ?>> MYCENA_PATCH     = key("mycena_patch");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SHORT_GRASS_PATCH= key("short_grass_patch");
    public static final RegistryKey<ConfiguredFeature<?, ?>> FLOWER_PATCH     = key("flower_patch");
    public static final RegistryKey<ConfiguredFeature<?, ?>> PUMPKIN_PATCH    = key("pumpkin_patch");
    public static final RegistryKey<ConfiguredFeature<?, ?>> MUSHROOM_PATCH   = key("mushroom_patch");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LILY_PAD_PATCH   = key("lily_pad_patch");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_LILY_PATCH = key("small_lily_patch");

    // ── Stone mounds ──────────────────────────────────────────────────────────

    public static final RegistryKey<ConfiguredFeature<?, ?>> DIORITE_MOUND    = key("diorite_mound");
    public static final RegistryKey<ConfiguredFeature<?, ?>> ANDESITE_MOUND   = key("andesite_mound");
    public static final RegistryKey<ConfiguredFeature<?, ?>> GRANITE_MOUND    = key("granite_mound");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SLATE_WATER_MOUND= key("slate_water_mound");
    public static final RegistryKey<ConfiguredFeature<?, ?>> MAPLE_OAK_TREE  = key("maple_oak_tree");
    public static final RegistryKey<ConfiguredFeature<?, ?>> MAPLE_BIRCH_TREE = key("maple_birch_tree");

    // ── Structures ────────────────────────────────────────────────────────────

    public static final RegistryKey<ConfiguredFeature<?, ?>> FALLEN_OAK_LOG   = key("fallen_oak_log");
    public static final RegistryKey<ConfiguredFeature<?, ?>> CATTAILS          = key("cattails");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SURFACE_PATCH = key("surface_patch");
    public static final RegistryKey<ConfiguredFeature<?, ?>> DRY_GRASS_PATCH       = key("dry_grass_patch");
    public static final RegistryKey<ConfiguredFeature<?, ?>> WATER_SILT_DISK       = key("water_silt_disk");
    // ── Placeholder features (add blocks first, then uncomment) ──────────────
    // public static final RegistryKey<ConfiguredFeature<?, ?>> SHELF_FUNGUS_PATCH = key("shelf_fungus_patch");
    // public static final RegistryKey<ConfiguredFeature<?, ?>> DRY_LEAF_LITTER    = key("dry_leaf_litter");

    // ── Bootstrap ─────────────────────────────────────────────────────────────

    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {
        RuleTest stone     = new TagMatchRuleTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslate = new TagMatchRuleTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        // ── Ores ─────────────────────────────────────────────────────────────
// Replace both register() calls at the top of bootstrap()
        context.register(PLATINUM_ORE_KEY, new ConfiguredFeature<>(Feature.ORE, new OreFeatureConfig(List.of(
                OreFeatureConfig.createTarget(stone,     ModBlocks.PLATINUM_ORE.getDefaultState()),
                OreFeatureConfig.createTarget(deepslate, ModBlocks.DEEPSLATE_PLATINUM_ORE.getDefaultState())), 4, 0.0F)));

        context.register(RUBY_ORE_KEY, new ConfiguredFeature<>(Feature.ORE, new OreFeatureConfig(List.of(
                OreFeatureConfig.createTarget(stone,     ModBlocks.RUBY_ORE.getDefaultState()),
                OreFeatureConfig.createTarget(deepslate, ModBlocks.DEEPSLATE_RUBY_ORE.getDefaultState())), 8, 0.0F)));

        context.register(SLATE_SHEET, new ConfiguredFeature<>(Feature.ORE, new OreFeatureConfig(
                List.of(OreFeatureConfig.createTarget(stone, ModBlocks.SLATE.getDefaultState())), 48, 0.2F)));

        // ── Maple trees ───────────────────────────────────────────────────────
        context.register(MAPLE_TREE, new ConfiguredFeature<>(ModFeatures.MAPLE_TREE, new MapleTreeFeatureConfig()));
        context.register(MAPLE_BUSH, new ConfiguredFeature<>(ModFeatures.MAPLE_BUSH, new MapleTreeFeatureConfig()));


        // Clover — dense ground cover
        context.register(CLOVER_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchFeatureConfig(64, 9, 0,
                        PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK,
                                new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.CLOVER))))));

        context.register(MYCENA_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchFeatureConfig(24, 4, 0,
                        PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK,
                                new SimpleBlockFeatureConfig(
                                        new WeightedBlockStateProvider(
                                                DataPool.<BlockState>builder()
                                                        .add(ModBlocks.ORANGE_MYCENA.getDefaultState(),      2)
                                                        .add(ModBlocks.TALL_ORANGE_MYCENA.getDefaultState(), 1)
                                                        .build()))))));

        // Short grass — scattered across the forest floor
        context.register(SHORT_GRASS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchFeatureConfig(64, 5, 0,
                        PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK,
                                new SimpleBlockFeatureConfig(
                                        new WeightedBlockStateProvider(
                                                DataPool.<BlockState>builder()
                                                        .add(Blocks.SHORT_GRASS.getDefaultState(), 3)
                                                        .add(Blocks.TALL_GRASS.getDefaultState(),  1)
                                                        .build()))))));

        // Flowers — weighted mix matching autumn maple forest character
        context.register(FLOWER_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchFeatureConfig(32, 6, 2,
                        PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK,
                                new SimpleBlockFeatureConfig(
                                        new WeightedBlockStateProvider(
                                                DataPool.<BlockState>builder()
                                                        .add(Blocks.ROSE_BUSH.getDefaultState(),        3)
                                                        .add(Blocks.POPPY.getDefaultState(),     3)
                                                        .add(Blocks.AZURE_BLUET.getDefaultState(),   2)
                                                        .add(Blocks.OXEYE_DAISY.getDefaultState(),   2)
                                                        .add(Blocks.SUNFLOWER.getDefaultState(),   4)
                                                        .build()))))));

        // Pumpkins — scattered, rare
// CHANGE PUMPKIN_PATCH — add wouldSurvive predicate to fix floating:
// ModConfiguredFeatures.java — keep it simple, no modifier here
        context.register(PUMPKIN_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchFeatureConfig(20, 6, 0,
                        PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK,
                                new SimpleBlockFeatureConfig(BlockStateProvider.of(Blocks.PUMPKIN))))));
        // Brown mushroom — sparse, under tree cover
        context.register(MUSHROOM_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchFeatureConfig(16, 4, 2,
                        PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK,
                                new SimpleBlockFeatureConfig(BlockStateProvider.of(Blocks.BROWN_MUSHROOM))))));

        // Lily pads — float on water (canPlaceAt requires water below, so only lands on water)
        context.register(LILY_PAD_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchFeatureConfig(10, 7, 2,
                        PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK,
                                new SimpleBlockFeatureConfig(BlockStateProvider.of(Blocks.LILY_PAD))))));

        // Small lily — mod lily pad variant
        context.register(SMALL_LILY_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchFeatureConfig(8, 5, 2,
                        PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK,
                                new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.SMALL_LILY))))));

// UPDATE all 4 mound registrations — add the new decorations boolean (3rd arg):
        context.register(DIORITE_MOUND,  new ConfiguredFeature<>(ModFeatures.STONE_MOUND,
                new StoneMoundFeature.Config(Blocks.DIORITE.getDefaultState(),  false, true)));
        context.register(ANDESITE_MOUND, new ConfiguredFeature<>(ModFeatures.STONE_MOUND,
                new StoneMoundFeature.Config(Blocks.ANDESITE.getDefaultState(), false, true)));
        context.register(GRANITE_MOUND,  new ConfiguredFeature<>(ModFeatures.STONE_MOUND,
                new StoneMoundFeature.Config(Blocks.GRANITE.getDefaultState(),  false, true)));
// Slate — waterlogged=true, decorations=false (no rocks/pebbles on it)
        context.register(SLATE_WATER_MOUND, new ConfiguredFeature<>(ModFeatures.STONE_MOUND,
                new StoneMoundFeature.Config(ModBlocks.SLATE.getDefaultState(), true, false)));
        // ── Structures ─────────────────────────────────────────────────────────
        context.register(FALLEN_OAK_LOG, new ConfiguredFeature<>(ModFeatures.FALLEN_OAK_LOG, new MapleTreeFeatureConfig()));
        context.register(CATTAILS,        new ConfiguredFeature<>(ModFeatures.WATER_EDGE_CATTAIL, new MapleTreeFeatureConfig()));
// ADD these at the bottom of bootstrap():

// Water-adjacent silt — only places near water edges
        context.register(WATER_SILT_DISK, new ConfiguredFeature<>(ModFeatures.WATER_EDGE_SILT,
                new MapleTreeFeatureConfig()));

        context.register(DRY_GRASS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchFeatureConfig(32, 5, 0,
                        PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK,
                                new SimpleBlockFeatureConfig(
                                        new WeightedBlockStateProvider(
                                                DataPool.<BlockState>builder()
                                                        .add(ModBlocks.DRY_GRASS.getDefaultState(),      3)
                                                        .add(ModBlocks.TALL_DRY_GRASS.getDefaultState(), 1)
                                                        .build()))))));
// Replace LEAF_LITTER_PATCH registration:
        context.register(LEAF_LITTER_PATCH, new ConfiguredFeature<>(
                ModFeatures.LEAF_LITTER, new MapleTreeFeatureConfig()));

// Replace SURFACE_PATCH registration:
        context.register(SURFACE_PATCH, new ConfiguredFeature<>(
                ModFeatures.SURFACE_PATCH, new MapleTreeFeatureConfig()));

        context.register(SHELF_FUNGUS_CLUSTER, new ConfiguredFeature<>(
                ModFeatures.SHELF_FUNGUS_CLUSTER, new MapleTreeFeatureConfig()));

        context.register(MAPLE_OAK_TREE, new ConfiguredFeature<>(Feature.TREE,
                new net.minecraft.world.gen.feature.TreeFeatureConfig.Builder(
                        BlockStateProvider.of(Blocks.OAK_LOG),
                        new net.minecraft.world.gen.trunk.StraightTrunkPlacer(4, 2, 0),
                        BlockStateProvider.of(Blocks.OAK_LEAVES),
                        new net.minecraft.world.gen.foliage.BlobFoliagePlacer(
                                net.minecraft.util.math.intprovider.ConstantIntProvider.create(2),
                                net.minecraft.util.math.intprovider.ConstantIntProvider.create(0), 3),
                        new net.minecraft.world.gen.feature.size.TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().build()));

        context.register(MAPLE_BIRCH_TREE, new ConfiguredFeature<>(Feature.TREE,
                new net.minecraft.world.gen.feature.TreeFeatureConfig.Builder(
                        BlockStateProvider.of(Blocks.BIRCH_LOG),
                        new net.minecraft.world.gen.trunk.StraightTrunkPlacer(7, 4, 0),
                        BlockStateProvider.of(Blocks.BIRCH_LEAVES),
                        new net.minecraft.world.gen.foliage.BlobFoliagePlacer(
                                net.minecraft.util.math.intprovider.ConstantIntProvider.create(2),
                                net.minecraft.util.math.intprovider.ConstantIntProvider.create(0), 2),
                        new net.minecraft.world.gen.feature.size.TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().build()));
    }



    public static RegistryKey<ConfiguredFeature<?, ?>> key(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(Xenon.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(
            Registerable<ConfiguredFeature<?, ?>> context,
            RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC config) {
        context.register(key, new ConfiguredFeature<>(feature, config));
    }
}
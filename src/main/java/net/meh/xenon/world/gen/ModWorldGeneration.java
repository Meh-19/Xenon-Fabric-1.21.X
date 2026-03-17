package net.meh.xenon.world.gen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.meh.xenon.world.ModBiomes;
import net.meh.xenon.world.ModPlacedFeatures;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.PlacedFeature;

public class ModWorldGeneration {

    public static void generateModWorldGen() {
        ModOreGeneration.generateOres();

        // ── Global overworld features ─────────────────────────────────────────
        add(GenerationStep.Feature.UNDERGROUND_ORES, ModPlacedFeatures.SLATE_SHEET);

        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.RARE_BIRCH);
        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.MAPLE_OAK);
        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.MAPLE_TREES);
        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.MAPLE_BUSHES);
        // Ground plants
        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.CLOVER_PATCH);
        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.SHORT_GRASS_PATCH);
        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.FLOWER_PATCH);
        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.MYCENA_PATCH);
        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.MUSHROOM_PATCH);
        BiomeModifications.addFeature(
                BiomeSelectors.includeByKey(ModBiomes.MAPLE_FOREST),
                GenerationStep.Feature.VEGETAL_DECORATION,
                RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.ofVanilla("patch_pumpkin")));

        // Water plants
        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.LILY_PAD_PATCH);
        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.SMALL_LILY_PATCH);
        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.CATTAILS);
        mapleAdd(GenerationStep.Feature.TOP_LAYER_MODIFICATION, ModPlacedFeatures.SURFACE_PATCH);
        // Stone mounds — LOCAL_MODIFICATIONS runs before vegetation so mounds
        // appear as geological features the plants grow around.
        mapleAdd(GenerationStep.Feature.LOCAL_MODIFICATIONS, ModPlacedFeatures.DIORITE_MOUND);
        mapleAdd(GenerationStep.Feature.LOCAL_MODIFICATIONS, ModPlacedFeatures.ANDESITE_MOUND);
        mapleAdd(GenerationStep.Feature.LOCAL_MODIFICATIONS, ModPlacedFeatures.GRANITE_MOUND);
        mapleAdd(GenerationStep.Feature.LOCAL_MODIFICATIONS, ModPlacedFeatures.SLATE_WATER_MOUND);
// REPLACE the BiomeModifications.addFeature birch_tall block with:

// ADD with the water plants section:
        mapleAdd(GenerationStep.Feature.TOP_LAYER_MODIFICATION, ModPlacedFeatures.WATER_SILT_DISK);

// ADD with the ground plants section:
        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.DRY_GRASS_PATCH);
        // Fallen logs
        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.FALLEN_OAK_LOG);


        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.LEAF_LITTER_PATCH);
        mapleAdd(GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.SHELF_FUNGUS_CLUSTER);

    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    /** Adds a feature to every overworld biome. */
    private static void add(GenerationStep.Feature step, RegistryKey<PlacedFeature> feature) {
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), step, feature);
    }

    /** Adds a feature only to the maple forest biome. */
    private static void mapleAdd(GenerationStep.Feature step, RegistryKey<PlacedFeature> feature) {
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(ModBiomes.MAPLE_FOREST), step, feature);
    }
}
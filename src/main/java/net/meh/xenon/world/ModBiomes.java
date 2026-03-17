package net.meh.xenon.world;

import net.meh.xenon.Xenon;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BiomeMoodSound;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.*;
import net.minecraft.world.gen.carver.ConfiguredCarver;
import net.minecraft.world.gen.feature.DefaultBiomeFeatures;
import net.minecraft.world.gen.feature.PlacedFeature;

public final class ModBiomes {

    public static final RegistryKey<Biome> MAPLE_FOREST =
            RegistryKey.of(RegistryKeys.BIOME, Identifier.of(Xenon.MOD_ID, "maple_forest"));

    public static void bootstrap(Registerable<Biome> context) {
        var placedFeatures = context.getRegistryLookup(RegistryKeys.PLACED_FEATURE);
        var configuredCarvers = context.getRegistryLookup(RegistryKeys.CONFIGURED_CARVER);
        context.register(MAPLE_FOREST, createMapleForest(placedFeatures, configuredCarvers));
    }

    private static Biome createMapleForest(
            net.minecraft.registry.RegistryEntryLookup<PlacedFeature> placedFeatures,
            net.minecraft.registry.RegistryEntryLookup<ConfiguredCarver<?>> configuredCarvers
    ) {
        // Spawns
        SpawnSettings.Builder spawns = new SpawnSettings.Builder();
        spawns.creatureSpawnProbability(0.1F);
        DefaultBiomeFeatures.addFarmAnimals(spawns);
        DefaultBiomeFeatures.addBatsAndMonsters(spawns);
        spawns.spawn(SpawnGroup.CREATURE, new SpawnSettings.SpawnEntry(EntityType.WOLF, 5, 2, 4));
        spawns.spawn(SpawnGroup.CREATURE, new SpawnSettings.SpawnEntry(EntityType.FOX, 4, 2, 4));

        // Generation — COMPLETELY EMPTY.
        // All features added via BiomeModifications in ModWorldGeneration.
        GenerationSettings.LookupBackedBuilder gen =
                new GenerationSettings.LookupBackedBuilder(placedFeatures, configuredCarvers);

        return new Biome.Builder()
                .precipitation(true)
                .temperature(0.7F)
                .downfall(0.0F)
                .effects(new BiomeEffects.Builder()
                        .skyColor(7972607)
                        .fogColor(12638463)
                        .waterColor(4161252)
                        .waterFogColor(329011)
                        .grassColor(10335557)
                        .foliageColor(11914577)
                        .moodSound(new BiomeMoodSound(
                                net.minecraft.sound.SoundEvents.AMBIENT_CAVE,
                                6000, 8, 2.0))
                        .build())
                .spawnSettings(spawns.build())
                .generationSettings(gen.build())
                .build();
    }

    private ModBiomes() {}
}
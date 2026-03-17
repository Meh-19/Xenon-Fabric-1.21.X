package net.meh.xenon.world;

import com.mojang.datafixers.util.Pair;
import net.meh.xenon.Xenon;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import terrablender.api.Region;
import terrablender.api.RegionType;

import java.util.function.Consumer;

public class XenonOverworldRegion extends Region {

    public XenonOverworldRegion() {
        super(
                Identifier.of(Xenon.MOD_ID, "overworld"),
                RegionType.OVERWORLD,
                4   // weight relative to vanilla (10). Higher = more biome variety from this mod.
        );
    }

    @Override
    public void addBiomes(
            Registry<Biome> registry,
            Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> mapper
    ) {
        // Start with the full vanilla biome layout, then swap in maple forest
        // wherever vanilla would place FOREST. This inherits all the correct
        // noise parameters so the biome shows up in appropriate climates.
        this.addModifiedVanillaOverworldBiomes(mapper, builder -> {
            builder.replaceBiome(BiomeKeys.FOREST, ModBiomes.MAPLE_FOREST);
        });
    }
}
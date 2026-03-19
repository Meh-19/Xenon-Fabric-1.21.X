package net.meh.xenon.world.feature;

import com.mojang.serialization.Codec;
import net.minecraft.world.gen.feature.FeatureConfig;

public record FirTreeFeatureConfig() implements FeatureConfig {
    public static final Codec<FirTreeFeatureConfig> CODEC =
            Codec.unit(new FirTreeFeatureConfig());
}
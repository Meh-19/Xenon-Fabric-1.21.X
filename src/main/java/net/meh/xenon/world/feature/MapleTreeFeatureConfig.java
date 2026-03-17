package net.meh.xenon.world.feature;

import com.mojang.serialization.Codec;
import net.minecraft.world.gen.feature.FeatureConfig;

/**
 * Config for MapleTreeFeature.
 * The feature hardcodes ModBlocks directly since it only ever makes maple trees.
 * Codec.unit means the JSON config block is empty: "config": {}
 */
public record MapleTreeFeatureConfig() implements FeatureConfig {
    public static final Codec<MapleTreeFeatureConfig> CODEC =
            Codec.unit(new MapleTreeFeatureConfig());
}
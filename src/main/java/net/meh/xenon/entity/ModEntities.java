package net.meh.xenon.entity;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.meh.xenon.Xenon;
import net.meh.xenon.entity.custom.GrizzlyBearEntity;
import net.meh.xenon.entity.custom.TurkeyEntity;
import net.meh.xenon.world.ModBiomes;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.Heightmap;

public class ModEntities {

    public static final EntityType<TurkeyEntity> TURKEY = Registry.register(
            Registries.ENTITY_TYPE,
            Identifier.of(Xenon.MOD_ID, "turkey"),
            EntityType.Builder.<TurkeyEntity>create(TurkeyEntity::new, SpawnGroup.CREATURE)
                    .dimensions(0.6F, 0.9F)   // width, height — adjust to your model
                    .build()
    );

    public static final EntityType<GrizzlyBearEntity> GRIZZLY_BEAR = Registry.register(
            Registries.ENTITY_TYPE,
            Identifier.of(Xenon.MOD_ID, "grizzly_bear"),
            EntityType.Builder.<GrizzlyBearEntity>create(GrizzlyBearEntity::new, SpawnGroup.CREATURE)
                    .dimensions(1.4F, 1.4F)
                    .build()
    );

    public static void register() {
        // Spawn restriction — only on the surface like other passive mobs
        SpawnRestriction.register(
                TURKEY,
                SpawnLocationTypes.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                AnimalEntity::isValidNaturalSpawn
        );

        // Biome spawn — rarity 6 means uncommon but present.
        // Weight 6, groups of 1-3.
        // Vanilla chickens use weight 10 for comparison.
        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(ModBiomes.MAPLE_FOREST),
                SpawnGroup.CREATURE,
                TURKEY,
                25,
                1,
                3
        );
    }
}
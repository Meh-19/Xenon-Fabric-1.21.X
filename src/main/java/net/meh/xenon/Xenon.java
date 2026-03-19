package net.meh.xenon;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.meh.xenon.block.ModBlocks;
import net.meh.xenon.block.custom.plants.StickPlacementHandler;
import net.meh.xenon.block.entity.ModBlockEntities;
import net.meh.xenon.entity.ModEntities;
import net.meh.xenon.entity.custom.GrizzlyBearEntity;
import net.meh.xenon.entity.custom.TurkeyEntity;
import net.meh.xenon.event.CaptureNetEventHandler;
import net.meh.xenon.item.ModItemGroups;
import net.meh.xenon.item.ModItems;
import net.meh.xenon.network.ModPayloads;
import net.meh.xenon.network.RocketBootsPackets;
import net.meh.xenon.sound.ModSounds;
import net.meh.xenon.util.RocketBootsSafety;
import net.meh.xenon.world.feature.ModFeatures;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.meh.xenon.world.gen.ModWorldGeneration;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Xenon implements ModInitializer {

	public static final String MOD_ID = "xenon";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		CaptureNetEventHandler.register();
		RocketBootsSafety.register();
		ModPayloads.register();
		RocketBootsPackets.register();
		ModItemGroups.registerModItemGroups();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModBlockEntities.register();
		StickPlacementHandler.register();
		ModSounds.registerSounds();
		logBlockCount();
		ModEntities.register();
		FabricDefaultAttributeRegistry.register(ModEntities.TURKEY, TurkeyEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.GRIZZLY_BEAR, GrizzlyBearEntity.createAttributes());
		StrippableBlockRegistry.register(ModBlocks.MAPLE_LOG,   ModBlocks.STRIPPED_MAPLE_LOG);
		StrippableBlockRegistry.register(ModBlocks.MAPLE_WOOD,  ModBlocks.STRIPPED_MAPLE_WOOD);

		ModFeatures.register();
		ModWorldGeneration.generateModWorldGen();
	}

	private static void logBlockCount() {
		long count = Registries.BLOCK.stream()
				.filter(block -> {
					Identifier id = Registries.BLOCK.getId(block);
					return id != null && id.getNamespace().equals(MOD_ID);
				})
				.count();
		LOGGER.info("Xenon has registered {} blocks.", count);
	}
}
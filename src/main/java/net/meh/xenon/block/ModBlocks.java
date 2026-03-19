package net.meh.xenon.block;

import com.mojang.serialization.MapCodec;
import net.meh.xenon.block.custom.*;
import net.meh.xenon.block.custom.plants.*;
import net.meh.xenon.block.custom.vines.*;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.meh.xenon.Xenon;
import net.minecraft.block.*;
import net.minecraft.block.SaplingBlock;
import net.meh.xenon.world.ModConfiguredFeatures;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ModBlocks {

    // Tracks every block registered through registerBlock() so ModItemGroups
    // can add them all to creative tabs without any manual bookkeeping.
    private static final List<ItemConvertible> REGISTERED_BLOCKS = new ArrayList<>();

    /** Returns an unmodifiable view of every block registered by this class. */
    public static List<ItemConvertible> getAll() {
        return Collections.unmodifiableList(REGISTERED_BLOCKS);
    }

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        Block registered = Registry.register(Registries.BLOCK, Identifier.of(Xenon.MOD_ID, name), block);
        REGISTERED_BLOCKS.add(registered);
        return registered;
    }

    private static Identifier id(String name) {
        return Identifier.of(Xenon.MOD_ID, name);
    }

    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(
                Registries.ITEM,
                id(name),
                new ModBlockItem(block, new Item.Settings())
        );
    }


    // region Blocks 1.4.1 and below

    public static final Block PLATINUM_BLOCK = registerBlock("platinum_block",
            new Block(BlockBuilders.metalBlock()));

    public static final Block PLATINUM_BRICKS = registerBlock("platinum_bricks",
            new Block(BlockBuilders.metalBlock()));

    public static final Block PLATINUM_PILLAR = registerBlock("platinum_pillar",
            new PillarBlock(BlockBuilders.metalBlock()));

    public static final Block PLATINUM_ORE = registerBlock("platinum_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(3, 7),BlockBuilders.ore()));

    public static final Block DEEPSLATE_PLATINUM_ORE = registerBlock("deepslate_platinum_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(3, 7),BlockBuilders.deepslateOre()));

    public static final Block RUBY_BLOCK = registerBlock("ruby_block",
            new Block(BlockBuilders.metalBlock()));

    public static final Block RUBY_BRICKS = registerBlock("ruby_bricks",
            new Block(BlockBuilders.metalBlock()));

    public static final Block RUBY_PILLAR = registerBlock("ruby_pillar",
            new PillarBlock(BlockBuilders.metalBlock()));

    public static final Block RUBY_ORE = registerBlock("ruby_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(3, 7),BlockBuilders.ore()));

    public static final Block DEEPSLATE_RUBY_ORE = registerBlock("deepslate_ruby_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(3, 7),BlockBuilders.deepslateOre()));

    public static final Block MAPLE_LOG = registerBlock("maple_log",
            new PillarBlock(BlockBuilders.log()));

    public static final Block MAPLE_WOOD = registerBlock("maple_wood",
            new PillarBlock(BlockBuilders.log()));

    public static final Block STRIPPED_MAPLE_LOG = registerBlock("stripped_maple_log",
            new PillarBlock(BlockBuilders.log()));

    public static final Block STRIPPED_MAPLE_WOOD = registerBlock("stripped_maple_wood",
            new PillarBlock(BlockBuilders.log()));

    public static final Block MAPLE_PLANKS = registerBlock("maple_planks",
            new Block(BlockBuilders.planks()));

    public static final Block VERTICAL_MAPLE_PLANKS = registerBlock("vertical_maple_planks",
            new Block(BlockBuilders.planks()));

    public static final Block MAPLE_PLANKS_CARVED = registerBlock("maple_planks_carved",
            new Block(BlockBuilders.planks()));

    public static final Block MAPLE_STAIRS = registerBlock(
            "maple_stairs",
            new StairsBlock(ModBlocks.MAPLE_PLANKS.getDefaultState(), BlockBuilders.oakStairs()));

    public static final Block MAPLE_SLAB = registerBlock("maple_slab",
            new SlabBlock(BlockBuilders.oakSlab()));

    public static final Block MAPLE_FENCE = registerBlock("maple_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block MAPLE_FENCE_GATE = registerBlock("maple_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block MAPLE_PRESSURE_PLATE = registerBlock("maple_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block MAPLE_BUTTON = registerBlock("maple_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block MAPLE_BEAM = registerBlock("maple_beam",
            new PillarBlock(BlockBuilders.log()));

    public static final Block RED_MAPLE_LEAVES = registerBlock("red_maple_leaves",
            new LeavesBlock(BlockBuilders.leaves()));

    public static final Block ORANGE_MAPLE_LEAVES = registerBlock("orange_maple_leaves",
            new LeavesBlock(BlockBuilders.leaves()));

    public static final Block MAPLE_SAPLING = registerBlock("maple_sapling",
            new SaplingBlock(
                    new SaplingGenerator(
                            "maple",
                            java.util.Optional.empty(),
                            java.util.Optional.of(ModConfiguredFeatures.MAPLE_TREE),
                            java.util.Optional.empty()
                    ),
                    AbstractBlock.Settings.copy(net.minecraft.block.Blocks.OAK_SAPLING)
            ));

    public static final Block BLEAK_LOG = registerBlock("bleak_log",
            new PillarBlock(BlockBuilders.log()));

    public static final Block BLEAK_WOOD = registerBlock("bleak_wood",
            new PillarBlock(BlockBuilders.log()));

    public static final Block STRIPPED_BLEAK_LOG = registerBlock("stripped_bleak_log",
            new PillarBlock(BlockBuilders.log()));

    public static final Block STRIPPED_BLEAK_WOOD = registerBlock("stripped_bleak_wood",
            new PillarBlock(BlockBuilders.log()));

    public static final Block BLEAK_PLANKS = registerBlock("bleak_planks",
            new Block(BlockBuilders.planks()));

    public static final Block VERTICAL_BLEAK_PLANKS = registerBlock("vertical_bleak_planks",
            new Block(BlockBuilders.planks()));

    public static final Block BLEAK_PLANKS_CARVED = registerBlock("bleak_planks_carved",
            new Block(BlockBuilders.planks()));

    public static final Block BLEAK_STAIRS = registerBlock(
            "bleak_stairs",
            new StairsBlock(ModBlocks.BLEAK_PLANKS.getDefaultState(), BlockBuilders.oakStairs()));

    public static final Block BLEAK_SLAB = registerBlock("bleak_slab",
            new SlabBlock(BlockBuilders.oakSlab()));

    public static final Block BLEAK_FENCE = registerBlock("bleak_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block BLEAK_FENCE_GATE = registerBlock("bleak_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block BLEAK_PRESSURE_PLATE = registerBlock("bleak_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block BLEAK_BUTTON = registerBlock("bleak_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block BLEAK_BEAM = registerBlock("bleak_beam",
            new PillarBlock(BlockBuilders.log()));

    public static final Block BLEAK_LEAVES = registerBlock("bleak_leaves",
            new LeavesBlock(BlockBuilders.leaves()));

    public static final Block FIR_LOG = registerBlock("fir_log",
            new PillarBlock(BlockBuilders.log()));

    public static final Block FIR_WOOD = registerBlock("fir_wood",
            new PillarBlock(BlockBuilders.log()));

    public static final Block STRIPPED_FIR_LOG = registerBlock("stripped_fir_log",
            new PillarBlock(BlockBuilders.log()));

    public static final Block STRIPPED_FIR_WOOD = registerBlock("stripped_fir_wood",
            new PillarBlock(BlockBuilders.log()));

    public static final Block FIR_PLANKS = registerBlock("fir_planks",
            new Block(BlockBuilders.planks()));

    public static final Block VERTICAL_FIR_PLANKS = registerBlock("vertical_fir_planks",
            new Block(BlockBuilders.planks()));

    public static final Block FIR_PLANKS_CARVED = registerBlock("fir_planks_carved",
            new Block(BlockBuilders.planks()));

    public static final Block FIR_STAIRS = registerBlock("fir_stairs",
            new StairsBlock(ModBlocks.FIR_PLANKS.getDefaultState(), BlockBuilders.oakStairs()));

    public static final Block FIR_SLAB = registerBlock("fir_slab",
            new SlabBlock(BlockBuilders.oakSlab()));

    public static final Block FIR_FENCE = registerBlock("fir_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block FIR_FENCE_GATE = registerBlock("fir_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block FIR_PRESSURE_PLATE = registerBlock("fir_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block FIR_BUTTON = registerBlock("fir_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block FIR_BEAM = registerBlock("fir_beam",
            new PillarBlock(BlockBuilders.log()));

    public static final Block GREEN_FIR_LEAVES = registerBlock("green_fir_leaves",
            new LeavesBlock(BlockBuilders.leaves()));

    public static final Block ORANGE_FIR_LEAVES = registerBlock("orange_fir_leaves",
            new LeavesBlock(BlockBuilders.leaves()));

    public static final Block PALM_LOG = registerBlock("palm_log",
            new PillarBlock(BlockBuilders.log()));

    public static final Block PALM_WOOD = registerBlock("palm_wood",
            new PillarBlock(BlockBuilders.log()));

    public static final Block STRIPPED_PALM_LOG = registerBlock("stripped_palm_log",
            new PillarBlock(BlockBuilders.log()));

    public static final Block STRIPPED_PALM_WOOD = registerBlock("stripped_palm_wood",
            new PillarBlock(BlockBuilders.log()));

    public static final Block PALM_PLANKS = registerBlock("palm_planks",
            new Block(BlockBuilders.planks()));

    public static final Block VERTICAL_PALM_PLANKS = registerBlock("vertical_palm_planks",
            new Block(BlockBuilders.planks()));

    public static final Block PALM_PLANKS_CARVED = registerBlock("palm_planks_carved",
            new Block(BlockBuilders.planks()));

    public static final Block PALM_STAIRS = registerBlock("palm_stairs",
            new StairsBlock(ModBlocks.PALM_PLANKS.getDefaultState(), BlockBuilders.oakStairs()));

    public static final Block PALM_SLAB = registerBlock("palm_slab",
            new SlabBlock(BlockBuilders.oakSlab()));

    public static final Block PALM_FENCE = registerBlock("palm_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block PALM_FENCE_GATE = registerBlock("palm_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block PALM_PRESSURE_PLATE = registerBlock("palm_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block PALM_BUTTON = registerBlock("palm_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block PALM_BEAM = registerBlock("palm_beam",
            new PillarBlock(BlockBuilders.log()));

    public static final Block PALM_CROWN = registerBlock("palm_crown",
            new Block(BlockBuilders.crown()));

    public static final Block PALM_LEAVES = registerBlock("palm_leaves",
            new LeavesBlock(BlockBuilders.leaves()));

    public static final Block BAYOU_LOG = registerBlock("bayou_log",
            new PillarBlock(BlockBuilders.log()));

    public static final Block BAYOU_WOOD = registerBlock("bayou_wood",
            new PillarBlock(BlockBuilders.log()));

    public static final Block STRIPPED_BAYOU_LOG = registerBlock("stripped_bayou_log",
            new PillarBlock(BlockBuilders.log()));

    public static final Block STRIPPED_BAYOU_WOOD = registerBlock("stripped_bayou_wood",
            new PillarBlock(BlockBuilders.log()));

    public static final Block BAYOU_PLANKS = registerBlock("bayou_planks",
            new Block(BlockBuilders.planks()));

    public static final Block VERTICAL_BAYOU_PLANKS = registerBlock("vertical_bayou_planks",
            new Block(BlockBuilders.planks()));

    public static final Block BAYOU_PLANKS_CARVED = registerBlock("bayou_planks_carved",
            new Block(BlockBuilders.planks()));

    public static final Block BAYOU_STAIRS = registerBlock("bayou_stairs",
            new StairsBlock(ModBlocks.BAYOU_PLANKS.getDefaultState(), BlockBuilders.oakStairs()));

    public static final Block BAYOU_SLAB = registerBlock("bayou_slab",
            new SlabBlock(BlockBuilders.oakSlab()));

    public static final Block BAYOU_FENCE = registerBlock("bayou_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block BAYOU_FENCE_GATE = registerBlock("bayou_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block BAYOU_PRESSURE_PLATE = registerBlock("bayou_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block BAYOU_BUTTON = registerBlock("bayou_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block BAYOU_BEAM = registerBlock("bayou_beam",
            new PillarBlock(BlockBuilders.log()));

    public static final Block BAYOU_LEAVES = registerBlock("bayou_leaves",
            new LeavesBlock(BlockBuilders.leaves()));

    public static final Block WISTERIA_LOG = registerBlock("wisteria_log",
            new PillarBlock(BlockBuilders.log()));

    public static final Block WISTERIA_WOOD = registerBlock("wisteria_wood",
            new PillarBlock(BlockBuilders.log()));

    public static final Block STRIPPED_WISTERIA_LOG = registerBlock("stripped_wisteria_log",
            new PillarBlock(BlockBuilders.log()));

    public static final Block STRIPPED_WISTERIA_WOOD = registerBlock("stripped_wisteria_wood",
            new PillarBlock(BlockBuilders.log()));

    public static final Block WISTERIA_PLANKS = registerBlock("wisteria_planks",
            new Block(BlockBuilders.planks()));

    public static final Block VERTICAL_WISTERIA_PLANKS = registerBlock("vertical_wisteria_planks",
            new Block(BlockBuilders.planks()));

    public static final Block WISTERIA_PLANKS_CARVED = registerBlock("wisteria_planks_carved",
            new Block(BlockBuilders.planks()));

    public static final Block WISTERIA_STAIRS = registerBlock("wisteria_stairs",
            new StairsBlock(ModBlocks.WISTERIA_PLANKS.getDefaultState(), BlockBuilders.oakStairs()));

    public static final Block WISTERIA_SLAB = registerBlock("wisteria_slab",
            new SlabBlock(BlockBuilders.oakSlab()));

    public static final Block WISTERIA_FENCE = registerBlock("wisteria_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block WISTERIA_FENCE_GATE = registerBlock("wisteria_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block WISTERIA_PRESSURE_PLATE = registerBlock("wisteria_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block WISTERIA_BUTTON = registerBlock("wisteria_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block WISTERIA_BEAM = registerBlock("wisteria_beam",
            new PillarBlock(BlockBuilders.log()));

    public static final Block WISTERIA_LEAVES = registerBlock("wisteria_leaves",
            new LeavesBlock(BlockBuilders.leaves()));

    public static final Block WISTERIA_FLOWERS_BLUE = registerBlock("wisteria_flowers_blue",
            new LeavesBlock(BlockBuilders.leaves()));


    public static final Block WISTERIA_FLOWERS_PINK = registerBlock("wisteria_flowers_pink",
            new LeavesBlock(BlockBuilders.leaves()));

    public static final Block WISTERIA_FLOWERS_PURPLE = registerBlock("wisteria_flowers_purple",
            new LeavesBlock(BlockBuilders.leaves()));

    public static final Block WISTERIA_FLOWERS_WHITE = registerBlock("wisteria_flowers_white",
            new LeavesBlock(BlockBuilders.leaves()));

    public static final Block BAOBAB_LOG = registerBlock("baobab_log",
            new PillarBlock(BlockBuilders.log()));

    public static final Block BAOBAB_WOOD = registerBlock("baobab_wood",
            new PillarBlock(BlockBuilders.log()));

    public static final Block STRIPPED_BAOBAB_LOG = registerBlock("stripped_baobab_log",
            new PillarBlock(BlockBuilders.log()));

    public static final Block STRIPPED_BAOBAB_WOOD = registerBlock("stripped_baobab_wood",
            new PillarBlock(BlockBuilders.log()));

    public static final Block BAOBAB_PLANKS = registerBlock("baobab_planks",
            new Block(BlockBuilders.planks()));

    public static final Block VERTICAL_BAOBAB_PLANKS = registerBlock("vertical_baobab_planks",
            new Block(BlockBuilders.planks()));

    public static final Block BAOBAB_PLANKS_CARVED = registerBlock("baobab_planks_carved",
            new Block(BlockBuilders.planks()));

    public static final Block BAOBAB_STAIRS = registerBlock("baobab_stairs",
            new StairsBlock(ModBlocks.BAOBAB_PLANKS.getDefaultState(), BlockBuilders.oakStairs()));

    public static final Block BAOBAB_SLAB = registerBlock("baobab_slab",
            new SlabBlock(BlockBuilders.oakSlab()));

    public static final Block BAOBAB_FENCE = registerBlock("baobab_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block BAOBAB_FENCE_GATE = registerBlock("baobab_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block BAOBAB_PRESSURE_PLATE = registerBlock("baobab_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block BAOBAB_BUTTON = registerBlock("baobab_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block BAOBAB_BEAM = registerBlock("baobab_beam",
            new PillarBlock(BlockBuilders.log()));

    public static final Block BAOBAB_LEAVES = registerBlock("baobab_leaves",
            new LeavesBlock(BlockBuilders.leaves()));

    public static final Block FUNGAL_PLANKS = registerBlock("fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block VERTICAL_FUNGAL_PLANKS = registerBlock("vertical_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block FUNGAL_PLANKS_CARVED = registerBlock("fungal_planks_carved",
            new Block(BlockBuilders.planks()));

    public static final Block FUNGAL_STAIRS = registerBlock("fungal_stairs",
            new StairsBlock(ModBlocks.FUNGAL_PLANKS.getDefaultState(), BlockBuilders.oakStairs()));

    public static final Block FUNGAL_SLAB = registerBlock("fungal_slab",
            new SlabBlock(BlockBuilders.oakSlab()));

    public static final Block FUNGAL_FENCE = registerBlock("fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block FUNGAL_FENCE_GATE = registerBlock("fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block FUNGAL_PRESSURE_PLATE = registerBlock("fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block FUNGAL_BUTTON = registerBlock("fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block WHITE_FUNGAL_PLANKS = registerBlock("white_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block WHITE_FUNGAL_STAIRS = registerBlock("white_fungal_stairs",
            new StairsBlock(ModBlocks.WHITE_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block WHITE_FUNGAL_SLAB = registerBlock("white_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block WHITE_FUNGAL_FENCE = registerBlock("white_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block WHITE_FUNGAL_FENCE_GATE = registerBlock("white_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block WHITE_FUNGAL_PRESSURE_PLATE = registerBlock("white_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block WHITE_FUNGAL_BUTTON = registerBlock("white_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block LIGHT_GRAY_FUNGAL_PLANKS = registerBlock("light_gray_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block LIGHT_GRAY_FUNGAL_STAIRS = registerBlock("light_gray_fungal_stairs",
            new StairsBlock(ModBlocks.LIGHT_GRAY_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block LIGHT_GRAY_FUNGAL_SLAB = registerBlock("light_gray_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block LIGHT_GRAY_FUNGAL_FENCE = registerBlock("light_gray_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block LIGHT_GRAY_FUNGAL_FENCE_GATE = registerBlock("light_gray_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block LIGHT_GRAY_FUNGAL_PRESSURE_PLATE = registerBlock("light_gray_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block LIGHT_GRAY_FUNGAL_BUTTON = registerBlock("light_gray_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block GRAY_FUNGAL_PLANKS = registerBlock("gray_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block GRAY_FUNGAL_STAIRS = registerBlock("gray_fungal_stairs",
            new StairsBlock(ModBlocks.GRAY_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block GRAY_FUNGAL_SLAB = registerBlock("gray_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block GRAY_FUNGAL_FENCE = registerBlock("gray_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block GRAY_FUNGAL_FENCE_GATE = registerBlock("gray_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block GRAY_FUNGAL_PRESSURE_PLATE = registerBlock("gray_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block GRAY_FUNGAL_BUTTON = registerBlock("gray_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block BLACK_FUNGAL_PLANKS = registerBlock("black_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block BLACK_FUNGAL_STAIRS = registerBlock("black_fungal_stairs",
            new StairsBlock(ModBlocks.BLACK_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block BLACK_FUNGAL_SLAB = registerBlock("black_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block BLACK_FUNGAL_FENCE = registerBlock("black_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block BLACK_FUNGAL_FENCE_GATE = registerBlock("black_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block BLACK_FUNGAL_PRESSURE_PLATE = registerBlock("black_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block BLACK_FUNGAL_BUTTON = registerBlock("black_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block BROWN_FUNGAL_PLANKS = registerBlock("brown_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block BROWN_FUNGAL_STAIRS = registerBlock("brown_fungal_stairs",
            new StairsBlock(ModBlocks.BROWN_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block BROWN_FUNGAL_SLAB = registerBlock("brown_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block BROWN_FUNGAL_FENCE = registerBlock("brown_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block BROWN_FUNGAL_FENCE_GATE = registerBlock("brown_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block BROWN_FUNGAL_PRESSURE_PLATE = registerBlock("brown_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block BROWN_FUNGAL_BUTTON = registerBlock("brown_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block RED_FUNGAL_PLANKS = registerBlock("red_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block RED_FUNGAL_STAIRS = registerBlock("red_fungal_stairs",
            new StairsBlock(ModBlocks.RED_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block RED_FUNGAL_SLAB = registerBlock("red_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block RED_FUNGAL_FENCE = registerBlock("red_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block RED_FUNGAL_FENCE_GATE = registerBlock("red_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block RED_FUNGAL_PRESSURE_PLATE = registerBlock("red_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block RED_FUNGAL_BUTTON = registerBlock("red_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block ORANGE_FUNGAL_PLANKS = registerBlock("orange_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block ORANGE_FUNGAL_STAIRS = registerBlock("orange_fungal_stairs",
            new StairsBlock(ModBlocks.ORANGE_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block ORANGE_FUNGAL_SLAB = registerBlock("orange_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block ORANGE_FUNGAL_FENCE = registerBlock("orange_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block ORANGE_FUNGAL_FENCE_GATE = registerBlock("orange_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block ORANGE_FUNGAL_PRESSURE_PLATE = registerBlock("orange_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block ORANGE_FUNGAL_BUTTON = registerBlock("orange_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block YELLOW_FUNGAL_PLANKS = registerBlock("yellow_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block YELLOW_FUNGAL_STAIRS = registerBlock("yellow_fungal_stairs",
            new StairsBlock(ModBlocks.YELLOW_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block YELLOW_FUNGAL_SLAB = registerBlock("yellow_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block YELLOW_FUNGAL_FENCE = registerBlock("yellow_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block YELLOW_FUNGAL_FENCE_GATE = registerBlock("yellow_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block YELLOW_FUNGAL_PRESSURE_PLATE = registerBlock("yellow_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block YELLOW_FUNGAL_BUTTON = registerBlock("yellow_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block LIME_FUNGAL_PLANKS = registerBlock("lime_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block LIME_FUNGAL_STAIRS = registerBlock("lime_fungal_stairs",
            new StairsBlock(ModBlocks.LIME_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block LIME_FUNGAL_SLAB = registerBlock("lime_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block LIME_FUNGAL_FENCE = registerBlock("lime_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block LIME_FUNGAL_FENCE_GATE = registerBlock("lime_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block LIME_FUNGAL_PRESSURE_PLATE = registerBlock("lime_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block LIME_FUNGAL_BUTTON = registerBlock("lime_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block GREEN_FUNGAL_PLANKS = registerBlock("green_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block GREEN_FUNGAL_STAIRS = registerBlock("green_fungal_stairs",
            new StairsBlock(ModBlocks.GREEN_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block GREEN_FUNGAL_SLAB = registerBlock("green_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block GREEN_FUNGAL_FENCE = registerBlock("green_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block GREEN_FUNGAL_FENCE_GATE = registerBlock("green_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block GREEN_FUNGAL_PRESSURE_PLATE = registerBlock("green_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block GREEN_FUNGAL_BUTTON = registerBlock("green_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block CYAN_FUNGAL_PLANKS = registerBlock("cyan_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block CYAN_FUNGAL_STAIRS = registerBlock("cyan_fungal_stairs",
            new StairsBlock(ModBlocks.CYAN_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block CYAN_FUNGAL_SLAB = registerBlock("cyan_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block CYAN_FUNGAL_FENCE = registerBlock("cyan_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block CYAN_FUNGAL_FENCE_GATE = registerBlock("cyan_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block CYAN_FUNGAL_PRESSURE_PLATE = registerBlock("cyan_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block CYAN_FUNGAL_BUTTON = registerBlock("cyan_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block LIGHT_BLUE_FUNGAL_PLANKS = registerBlock("light_blue_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block LIGHT_BLUE_FUNGAL_STAIRS = registerBlock("light_blue_fungal_stairs",
            new StairsBlock(ModBlocks.LIGHT_BLUE_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block LIGHT_BLUE_FUNGAL_SLAB = registerBlock("light_blue_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block LIGHT_BLUE_FUNGAL_FENCE = registerBlock("light_blue_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block LIGHT_BLUE_FUNGAL_FENCE_GATE = registerBlock("light_blue_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));
    public static final Block LIGHT_BLUE_FUNGAL_PRESSURE_PLATE = registerBlock("light_blue_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block LIGHT_BLUE_FUNGAL_BUTTON = registerBlock("light_blue_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block BLUE_FUNGAL_PLANKS = registerBlock("blue_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block BLUE_FUNGAL_STAIRS = registerBlock("blue_fungal_stairs",
            new StairsBlock(ModBlocks.BLUE_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block BLUE_FUNGAL_SLAB = registerBlock("blue_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block BLUE_FUNGAL_FENCE = registerBlock("blue_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block BLUE_FUNGAL_FENCE_GATE = registerBlock("blue_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block BLUE_FUNGAL_PRESSURE_PLATE = registerBlock("blue_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block BLUE_FUNGAL_BUTTON = registerBlock("blue_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block PURPLE_FUNGAL_PLANKS = registerBlock("purple_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block PURPLE_FUNGAL_STAIRS = registerBlock("purple_fungal_stairs",
            new StairsBlock(ModBlocks.PURPLE_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block PURPLE_FUNGAL_SLAB = registerBlock("purple_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block PURPLE_FUNGAL_FENCE = registerBlock("purple_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block PURPLE_FUNGAL_FENCE_GATE = registerBlock("purple_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block PURPLE_FUNGAL_PRESSURE_PLATE = registerBlock("purple_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block PURPLE_FUNGAL_BUTTON = registerBlock("purple_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block MAGENTA_FUNGAL_PLANKS = registerBlock("magenta_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block MAGENTA_FUNGAL_STAIRS = registerBlock("magenta_fungal_stairs",
            new StairsBlock(ModBlocks.MAGENTA_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block MAGENTA_FUNGAL_SLAB = registerBlock("magenta_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block MAGENTA_FUNGAL_FENCE = registerBlock("magenta_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block MAGENTA_FUNGAL_FENCE_GATE = registerBlock("magenta_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block MAGENTA_FUNGAL_PRESSURE_PLATE = registerBlock("magenta_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block MAGENTA_FUNGAL_BUTTON = registerBlock("magenta_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block PINK_FUNGAL_PLANKS = registerBlock("pink_fungal_planks",
            new Block(BlockBuilders.planks()));

    public static final Block PINK_FUNGAL_STAIRS = registerBlock("pink_fungal_stairs",
            new StairsBlock(ModBlocks.PINK_FUNGAL_PLANKS.getDefaultState(), BlockBuilders.planks()));

    public static final Block PINK_FUNGAL_SLAB = registerBlock("pink_fungal_slab",
            new SlabBlock(BlockBuilders.planks()));

    public static final Block PINK_FUNGAL_FENCE = registerBlock("pink_fungal_fence",
            new FenceBlock(BlockBuilders.fence()));

    public static final Block PINK_FUNGAL_FENCE_GATE = registerBlock("pink_fungal_fence_gate",
            new FenceGateBlock(WoodType.OAK, BlockBuilders.fenceGate()));

    public static final Block PINK_FUNGAL_PRESSURE_PLATE = registerBlock("pink_fungal_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, BlockBuilders.oakPressurePlate()));

    public static final Block PINK_FUNGAL_BUTTON = registerBlock("pink_fungal_button",
            new ButtonBlock(BlockSetType.OAK, 30, BlockBuilders.oakButton()));

    public static final Block OAK_BEAM = registerBlock("oak_beam",
            new PillarBlock(BlockBuilders.log()));

    public static final Block SPRUCE_BEAM = registerBlock("spruce_beam",
            new PillarBlock(BlockBuilders.log()));

    public static final Block BIRCH_BEAM = registerBlock("birch_beam",
            new PillarBlock(BlockBuilders.log()));

    public static final Block JUNGLE_BEAM = registerBlock("jungle_beam",
            new PillarBlock(BlockBuilders.log()));

    public static final Block ACACIA_BEAM = registerBlock("acacia_beam",
            new PillarBlock(BlockBuilders.log()));

    public static final Block DARK_OAK_BEAM = registerBlock("dark_oak_beam",
            new PillarBlock(BlockBuilders.log()));

    public static final Block MANGROVE_BEAM = registerBlock("mangrove_beam",
            new PillarBlock(BlockBuilders.log()));

    public static final Block CHERRY_BEAM = registerBlock("cherry_beam",
            new PillarBlock(BlockBuilders.cherryLog()));

    public static final Block WARPED_BEAM = registerBlock("warped_beam",
            new PillarBlock(BlockBuilders.netherLog()));

    public static final Block CRIMSON_BEAM = registerBlock("crimson_beam",
            new PillarBlock(BlockBuilders.netherLog()));

    public static final Block ANDESITE_BRICKS = registerBlock("andesite_bricks",
            new Block(BlockBuilders.stoneBricks()));

    public static final Block CHISELED_ANDESITE = registerBlock("chiseled_andesite",
            new Block(BlockBuilders.chiseledStone()));

    public static final Block DIORITE_BRICKS = registerBlock("diorite_bricks",
            new Block(BlockBuilders.stoneBricks()));

    public static final Block CHISELED_DIORITE = registerBlock("chiseled_diorite",
            new Block(BlockBuilders.chiseledStone()));

    public static final Block GRANITE_BRICKS = registerBlock("granite_bricks",
            new Block(BlockBuilders.stoneBricks()));

    public static final Block CHISELED_GRANITE = registerBlock("chiseled_granite",
            new Block(BlockBuilders.chiseledStone()));

    public static final Block CHISELED_STONE = registerBlock("chiseled_stone",
            new Block(BlockBuilders.chiseledStone()));

    public static final Block CHISELED_MUD = registerBlock("chiseled_mud",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_MUD = registerBlock("polished_mud",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block STAINED_STONE_LIGHT_15 = registerBlock("stained_stone_light_15",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block STAINED_STONE_LIGHT_30 = registerBlock("stained_stone_light_30",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block STAINED_STONE_DARK_15 = registerBlock("stained_stone_dark_15",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block STAINED_STONE_DARK_30 = registerBlock("stained_stone_dark_30",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block STAINED_STONE_DARK_45 = registerBlock("stained_stone_dark_45",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block STAINED_STONE_DARK_60 = registerBlock("stained_stone_dark_60",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block STAINED_STONE_DARK_75 = registerBlock("stained_stone_dark_75",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block STAINED_STONE_DARK_90 = registerBlock("stained_stone_dark_90",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block STAINED_STONE_DARK_105 = registerBlock("stained_stone_dark_105",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block VERTICAL_OAK_PLANKS = registerBlock("vertical_oak_planks",
            new Block(BlockBuilders.planks()));

    public static final Block VERTICAL_SPRUCE_PLANKS = registerBlock("vertical_spruce_planks",
            new Block(BlockBuilders.planks()));

    public static final Block VERTICAL_BIRCH_PLANKS = registerBlock("vertical_birch_planks",
            new Block(BlockBuilders.planks()));

    public static final Block VERTICAL_JUNGLE_PLANKS = registerBlock("vertical_jungle_planks",
            new Block(BlockBuilders.planks()));

    public static final Block VERTICAL_ACACIA_PLANKS = registerBlock("vertical_acacia_planks",
            new Block(BlockBuilders.planks()));

    public static final Block VERTICAL_DARK_OAK_PLANKS = registerBlock("vertical_dark_oak_planks",
            new Block(BlockBuilders.planks()));

    public static final Block VERTICAL_MANGROVE_PLANKS = registerBlock("vertical_mangrove_planks",
            new Block(BlockBuilders.planks()));

    public static final Block VERTICAL_CHERRY_PLANKS = registerBlock("vertical_cherry_planks",
            new Block(BlockBuilders.cherryPlanks()));

    public static final Block VERTICAL_CRIMSON_PLANKS = registerBlock("vertical_crimson_planks",
            new Block(BlockBuilders.netherPlanks()));

    public static final Block VERTICAL_WARPED_PLANKS = registerBlock("vertical_warped_planks",
            new Block(BlockBuilders.netherPlanks()));

    public static final Block VERTICAL_BAMBOO_PLANKS = registerBlock("vertical_bamboo_planks",
            new Block(BlockBuilders.bambooPlanks()));

    public static final Block OAK_PAPER_LANTERN = registerBlock("oak_paper_lantern",
            new Block(BlockBuilders.paperLantern()));

    public static final Block SPRUCE_PAPER_LANTERN = registerBlock("spruce_paper_lantern",
            new Block(BlockBuilders.paperLantern()));

    public static final Block BIRCH_PAPER_LANTERN = registerBlock("birch_paper_lantern",
            new Block(BlockBuilders.paperLantern()));

    public static final Block JUNGLE_PAPER_LANTERN = registerBlock("jungle_paper_lantern",
            new Block(BlockBuilders.paperLantern()));

    public static final Block ACACIA_PAPER_LANTERN = registerBlock("acacia_paper_lantern",
            new Block(BlockBuilders.paperLantern()));

    public static final Block DARK_OAK_PAPER_LANTERN = registerBlock("dark_oak_paper_lantern",
            new Block(BlockBuilders.paperLantern()));

    public static final Block MANGROVE_PAPER_LANTERN = registerBlock("mangrove_paper_lantern",
            new Block(BlockBuilders.paperLantern()));

    public static final Block CHERRY_PAPER_LANTERN = registerBlock("cherry_paper_lantern",
            new Block(BlockBuilders.paperLantern()));

    public static final Block CRIMSON_SHROOM_LANTERN = registerBlock("crimson_shroom_lantern",
            new Block(BlockBuilders.shroomLantern()));

    public static final Block WARPED_SHROOM_LANTERN = registerBlock("warped_shroom_lantern",
            new Block(BlockBuilders.shroomLantern()));

    public static final Block MAPLE_PAPER_LANTERN = registerBlock("maple_paper_lantern",
            new Block(BlockBuilders.paperLantern()));

    public static final Block BLEAK_PAPER_LANTERN = registerBlock("bleak_paper_lantern",
            new Block(BlockBuilders.paperLantern()));

    public static final Block FIR_PAPER_LANTERN = registerBlock("fir_paper_lantern",
            new Block(BlockBuilders.paperLantern()));

    public static final Block PALM_PAPER_LANTERN = registerBlock("palm_paper_lantern",
            new Block(BlockBuilders.paperLantern()));

    public static final Block BAYOU_PAPER_LANTERN = registerBlock("bayou_paper_lantern",
            new Block(BlockBuilders.paperLantern()));

    public static final Block WISTERIA_PAPER_LANTERN = registerBlock("wisteria_paper_lantern",
            new Block(BlockBuilders.paperLantern()));

    public static final Block FUNGAL_PAPER_LANTERN = registerBlock("fungal_paper_lantern",
            new Block(BlockBuilders.fungalPaperLantern()));

    public static final Block BAOBAB_PAPER_LANTERN = registerBlock("baobab_paper_lantern",
            new Block(BlockBuilders.paperLantern()));

    public static final Block BAMBOO_PAPER_LANTERN = registerBlock("bamboo_paper_lantern",
            new Block(BlockBuilders.bambooLantern()));

    public static final Block OAK_PLANKS_CARVED = registerBlock("oak_planks_carved",
            new Block(BlockBuilders.carved()));

    public static final Block SPRUCE_PLANKS_CARVED = registerBlock("spruce_planks_carved",
            new Block(BlockBuilders.carved()));

    public static final Block BIRCH_PLANKS_CARVED = registerBlock("birch_planks_carved",
            new Block(BlockBuilders.carved()));

    public static final Block JUNGLE_PLANKS_CARVED = registerBlock("jungle_planks_carved",
            new Block(BlockBuilders.carved()));

    public static final Block ACACIA_PLANKS_CARVED = registerBlock("acacia_planks_carved",
            new Block(BlockBuilders.carved()));

    public static final Block DARK_OAK_PLANKS_CARVED = registerBlock("dark_oak_planks_carved",
            new Block(BlockBuilders.carved()));

    public static final Block MANGROVE_PLANKS_CARVED = registerBlock("mangrove_planks_carved",
            new Block(BlockBuilders.carved()));

    public static final Block CHERRY_PLANKS_CARVED = registerBlock("cherry_planks_carved",
            new Block(BlockBuilders.cherryCarved()));

    public static final Block CRIMSON_PLANKS_CARVED = registerBlock("crimson_planks_carved",
            new Block(BlockBuilders.netherCarved()));

    public static final Block WARPED_PLANKS_CARVED = registerBlock("warped_planks_carved",
            new Block(BlockBuilders.netherCarved()));

    public static final Block PACKED_DIRT = registerBlock("packed_dirt",
            new Block(BlockBuilders.packedDirt()));

    public static final Block PACKED_DIRT_SLAB = registerBlock("packed_dirt_slab",
            new SlabBlock(BlockBuilders.packedDirt()));

    public static final Block PACKED_SAND = registerBlock("packed_sand",
            new Block(BlockBuilders.packedSand()));

    public static final Block PACKED_RED_SAND = registerBlock("packed_red_sand",
            new Block(BlockBuilders.packedSand()));

    public static final Block DIAMOND_BRICK = registerBlock("diamond_brick",
            new Block(BlockBuilders.mineralBrick()));

    public static final Block DIAMOND_PILLAR = registerBlock("diamond_pillar",
            new PillarBlock(BlockBuilders.mineralBrick()));

    public static final Block EMERALD_BRICK = registerBlock("emerald_brick",
            new Block(BlockBuilders.mineralBrick()));

    public static final Block EMERALD_PILLAR = registerBlock("emerald_pillar",
            new PillarBlock(BlockBuilders.mineralBrick()));

    public static final Block GOLD_BRICK = registerBlock("gold_brick",
            new Block(BlockBuilders.mineralBrick()));

    public static final Block GOLD_PILLAR = registerBlock("gold_pillar",
            new PillarBlock(BlockBuilders.mineralBrick()));

    public static final Block IRON_BRICK = registerBlock("iron_brick",
            new Block(BlockBuilders.mineralBrick()));

    public static final Block IRON_PILLAR = registerBlock("iron_pillar",
            new PillarBlock(BlockBuilders.mineralBrick()));

    public static final Block NETHERITE_BRICK = registerBlock("netherite_brick",
            new Block(BlockBuilders.netherite()));

    public static final Block NETHERITE_PILLAR = registerBlock("netherite_pillar",
            new PillarBlock(BlockBuilders.netherite()));

    // endregion

    // region V1.2.1
    public static final Block ASHEN_SAND = registerBlock("ashen_sand",
            new FallingBlock(BlockBuilders.sand()) {
                @Override
                protected MapCodec<? extends FallingBlock> getCodec() {
                    return null;
                }
            });

    public static final Block ASHEN_SANDSTONE = registerBlock("ashen_sandstone",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block SMOOTH_ASHEN_SANDSTONE = registerBlock("smooth_ashen_sandstone",
            new Block(BlockBuilders.stoneBlock()));


    public static final Block CHISELED_ASHEN_SANDSTONE = registerBlock("chiseled_ashen_sandstone",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CUT_ASHEN_SANDSTONE = registerBlock("cut_ashen_sandstone",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block DAMP_MOSS_BLOCK = registerBlock("damp_moss_block",
            new Block(BlockBuilders.dampMossBlock()));

    public static final Block PERMAFROST = registerBlock("permafrost",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block FROST = registerBlock("frost",
            new GroundCoverBlock(BlockBuilders.frost()));

    public static final Block GRIMOSS_BLOCK = registerBlock("grimoss_block",
            new Block(BlockBuilders.dampMossBlock()));


    public static final Block GRIMWEED_BLOCK = registerBlock("grimweed_block",
            new Block(BlockBuilders.grass()));

    public static final Block PACKED_ASHEN_SAND = registerBlock("packed_ashen_sand",
            new Block(BlockBuilders.packedSand()));


    public static final Block PALE_GRIMWEED_BLOCK = registerBlock("pale_grimweed_block",
            new Block(BlockBuilders.grass()));

    public static final Block BLIGHTED_SHROOMLIGHT = registerBlock("blighted_shroomlight",
            new Block(BlockBuilders.shroomlight()));

    public static final Block LIMESTONE = registerBlock("limestone",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block LIMESTONE_STAIRS = registerBlock(
            "limestone_stairs",
            new StairsBlock(ModBlocks.LIMESTONE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block LIMESTONE_SLAB = registerBlock("limestone_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block LIMESTONE_WALL = registerBlock("limestone_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_LIMESTONE = registerBlock("chiseled_limestone",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block LIMESTONE_BRICKS = registerBlock("limestone_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block LIMESTONE_BRICKS_STAIRS = registerBlock("limestone_bricks_stairs",
            new StairsBlock(ModBlocks.LIMESTONE_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block LIMESTONE_BRICKS_SLAB = registerBlock("limestone_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block LIMESTONE_BRICKS_WALL = registerBlock("limestone_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_LIMESTONE = registerBlock("polished_limestone",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_LIMESTONE_STAIRS = registerBlock("polished_limestone_stairs",
            new StairsBlock(ModBlocks.POLISHED_LIMESTONE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block POLISHED_LIMESTONE_SLAB = registerBlock("polished_limestone_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_LIMESTONE_WALL = registerBlock("polished_limestone_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block SANDY_LIMESTONE_BRICKS = registerBlock("sandy_limestone_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block SANDY_LIMESTONE_BRICKS_STAIRS = registerBlock("sandy_limestone_bricks_stairs",
            new StairsBlock(ModBlocks.SANDY_LIMESTONE_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block SANDY_LIMESTONE_BRICKS_SLAB = registerBlock("sandy_limestone_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block SANDY_LIMESTONE_BRICKS_WALL = registerBlock("sandy_limestone_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block RHYOLITE = registerBlock("rhyolite",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block MOSSY_RHYOLITE = registerBlock("mossy_rhyolite",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block RHYOLITE_STAIRS = registerBlock("rhyolite_stairs",
            new StairsBlock(ModBlocks.RHYOLITE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block RHYOLITE_SLAB = registerBlock("rhyolite_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block RHYOLITE_WALL = registerBlock("rhyolite_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block MOSSY_RHYOLITE_STAIRS = registerBlock("mossy_rhyolite_stairs",
            new StairsBlock(ModBlocks.MOSSY_RHYOLITE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block MOSSY_RHYOLITE_SLAB = registerBlock("mossy_rhyolite_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block MOSSY_RHYOLITE_WALL = registerBlock("mossy_rhyolite_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_RHYOLITE = registerBlock("chiseled_rhyolite",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block RHYOLITE_BRICKS = registerBlock("rhyolite_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block RHYOLITE_BRICKS_STAIRS = registerBlock("rhyolite_bricks_stairs",
            new StairsBlock(ModBlocks.RHYOLITE_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block RHYOLITE_BRICKS_SLAB = registerBlock("rhyolite_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block RHYOLITE_BRICKS_WALL = registerBlock("rhyolite_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CRACKED_RHYOLITE_BRICKS = registerBlock("cracked_rhyolite_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CRACKED_RHYOLITE_BRICKS_STAIRS = registerBlock("cracked_rhyolite_bricks_stairs",
            new StairsBlock(ModBlocks.CRACKED_RHYOLITE_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CRACKED_RHYOLITE_BRICKS_SLAB = registerBlock("cracked_rhyolite_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CRACKED_RHYOLITE_BRICKS_WALL = registerBlock("cracked_rhyolite_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block MOSSY_RHYOLITE_BRICKS = registerBlock("mossy_rhyolite_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block MOSSY_RHYOLITE_BRICKS_STAIRS = registerBlock("mossy_rhyolite_bricks_stairs",
            new StairsBlock(ModBlocks.MOSSY_RHYOLITE_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block MOSSY_RHYOLITE_BRICKS_SLAB = registerBlock("mossy_rhyolite_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block MOSSY_RHYOLITE_BRICKS_WALL = registerBlock("mossy_rhyolite_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block GRIMROCK = registerBlock("grimrock",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block GRIMROCK_STAIRS = registerBlock("grimrock_stairs",
            new StairsBlock(ModBlocks.GRIMROCK.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block GRIMROCK_SLAB = registerBlock("grimrock_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block GRIMROCK_WALL = registerBlock("grimrock_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_GRIMROCK = registerBlock("chiseled_grimrock",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block COBBLED_GRIMROCK = registerBlock("cobbled_grimrock",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block COBBLED_GRIMROCK_STAIRS = registerBlock("cobbled_grimrock_stairs",
            new StairsBlock(ModBlocks.COBBLED_GRIMROCK.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block COBBLED_GRIMROCK_SLAB = registerBlock("cobbled_grimrock_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block COBBLED_GRIMROCK_WALL = registerBlock("cobbled_grimrock_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CRACKED_GRIMROCK_BRICKS = registerBlock("cracked_grimrock_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CRACKED_GRIMROCK_BRICKS_STAIRS = registerBlock("cracked_grimrock_bricks_stairs",
            new StairsBlock(ModBlocks.CRACKED_GRIMROCK_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CRACKED_GRIMROCK_BRICKS_SLAB = registerBlock("cracked_grimrock_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CRACKED_GRIMROCK_BRICKS_WALL = registerBlock("cracked_grimrock_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block GRIMROCK_BRICKS = registerBlock("grimrock_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block GRIMROCK_BRICKS_STAIRS = registerBlock("grimrock_bricks_stairs",
            new StairsBlock(ModBlocks.GRIMROCK_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block GRIMROCK_BRICKS_SLAB = registerBlock("grimrock_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block GRIMROCK_BRICKS_WALL = registerBlock("grimrock_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block MOSSY_GRIMROCK_BRICKS = registerBlock("mossy_grimrock_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block MOSSY_GRIMROCK_BRICKS_STAIRS = registerBlock("mossy_grimrock_bricks_stairs",
            new StairsBlock(ModBlocks.MOSSY_GRIMROCK_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block MOSSY_GRIMROCK_BRICKS_SLAB = registerBlock("mossy_grimrock_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block MOSSY_GRIMROCK_BRICKS_WALL = registerBlock("mossy_grimrock_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_GRIMROCK = registerBlock("polished_grimrock",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_GRIMROCK_STAIRS = registerBlock("polished_grimrock_stairs",
            new StairsBlock(ModBlocks.POLISHED_GRIMROCK.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block POLISHED_GRIMROCK_SLAB = registerBlock("polished_grimrock_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_GRIMROCK_WALL = registerBlock("polished_grimrock_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block LOAM = registerBlock("loam",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_PACKED_LOAM = registerBlock("chiseled_packed_loam",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block MOSSY_PACKED_LOAM_BRICKS = registerBlock("mossy_packed_loam_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block MOSSY_PACKED_LOAM_BRICKS_STAIRS = registerBlock("mossy_packed_loam_bricks_stairs",
            new StairsBlock(ModBlocks.MOSSY_PACKED_LOAM_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block MOSSY_PACKED_LOAM_BRICKS_SLAB = registerBlock("mossy_packed_loam_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block MOSSY_PACKED_LOAM_BRICKS_WALL = registerBlock("mossy_packed_loam_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block PACKED_LOAM = registerBlock("packed_loam",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block PACKED_LOAM_STAIRS = registerBlock("packed_loam_stairs",
            new StairsBlock(ModBlocks.PACKED_LOAM.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block PACKED_LOAM_SLAB = registerBlock("packed_loam_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block PACKED_LOAM_WALL = registerBlock("packed_loam_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block PACKED_LOAM_BRICKS = registerBlock("packed_loam_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block PACKED_LOAM_BRICKS_STAIRS = registerBlock("packed_loam_bricks_stairs",
            new StairsBlock(ModBlocks.PACKED_LOAM_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block PACKED_LOAM_BRICKS_SLAB = registerBlock("packed_loam_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block PACKED_LOAM_BRICKS_WALL = registerBlock("packed_loam_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block DRIED_SILT = registerBlock("dried_silt",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block DRIED_SILT_STAIRS = registerBlock("dried_silt_stairs",
            new StairsBlock(ModBlocks.DRIED_SILT.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block DRIED_SILT_SLAB = registerBlock("dried_silt_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block DRIED_SILT_WALL = registerBlock("dried_silt_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_SILT = registerBlock("polished_silt",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_SILT_STAIRS = registerBlock("polished_silt_stairs",
            new StairsBlock(ModBlocks.POLISHED_SILT.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block POLISHED_SILT_SLAB = registerBlock("polished_silt_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_SILT_WALL = registerBlock("polished_silt_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block SILT_BRICKS = registerBlock("silt_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block SILT_BRICKS_STAIRS = registerBlock("silt_bricks_stairs",
            new StairsBlock(ModBlocks.SILT_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block SILT_BRICKS_SLAB = registerBlock("silt_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block SILT_BRICKS_WALL = registerBlock("silt_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_SILT_BRICKS = registerBlock("chiseled_silt_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block SLATE = registerBlock("slate",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block SLATE_STAIRS = registerBlock("slate_stairs",
            new StairsBlock(ModBlocks.SLATE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block SLATE_SLAB = registerBlock("slate_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block SLATE_WALL = registerBlock("slate_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_SLATE = registerBlock("chiseled_slate",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_SLATE = registerBlock("polished_slate",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_SLATE_STAIRS = registerBlock("polished_slate_stairs",
            new StairsBlock(ModBlocks.POLISHED_SLATE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block POLISHED_SLATE_SLAB = registerBlock("polished_slate_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_SLATE_WALL = registerBlock("polished_slate_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block SLATE_BRICKS = registerBlock("slate_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block SLATE_BRICKS_STAIRS = registerBlock("slate_bricks_stairs",
            new StairsBlock(ModBlocks.SLATE_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block SLATE_BRICKS_SLAB = registerBlock("slate_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block SLATE_BRICKS_WALL = registerBlock("slate_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block STRATA = registerBlock("strata",
            new Block(BlockBuilders.stoneBlock()));
    public static final Block STRATA_STAIRS = registerBlock("strata_stairs",
            new StairsBlock(ModBlocks.STRATA.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block STRATA_SLAB = registerBlock("strata_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block STRATA_WALL = registerBlock("strata_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_STRATA = registerBlock("chiseled_strata",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_STRATA = registerBlock("polished_strata",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_STRATA_STAIRS = registerBlock("polished_strata_stairs",
            new StairsBlock(ModBlocks.POLISHED_STRATA.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block POLISHED_STRATA_SLAB = registerBlock("polished_strata_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_STRATA_WALL = registerBlock("polished_strata_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block STRATA_BRICKS = registerBlock("strata_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block STRATA_BRICKS_STAIRS = registerBlock("strata_bricks_stairs",
            new StairsBlock(ModBlocks.STRATA_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block STRATA_BRICKS_SLAB = registerBlock("strata_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block STRATA_BRICKS_WALL = registerBlock("strata_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_POLISHED_BASALT = registerBlock("chiseled_polished_basalt",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CUT_POLISHED_BASALT = registerBlock("cut_polished_basalt",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CUT_POLISHED_BASALT_STAIRS = registerBlock("cut_polished_basalt_stairs",
            new StairsBlock(ModBlocks.CUT_POLISHED_BASALT.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CUT_POLISHED_BASALT_SLAB = registerBlock("cut_polished_basalt_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CUT_POLISHED_BASALT_WALL = registerBlock("cut_polished_basalt_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_BASALT_BRICKS = registerBlock("polished_basalt_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_BASALT_BRICKS_STAIRS = registerBlock("polished_basalt_bricks_stairs",
            new StairsBlock(ModBlocks.POLISHED_BASALT_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block POLISHED_BASALT_BRICKS_SLAB = registerBlock("polished_basalt_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_BASALT_BRICKS_WALL = registerBlock("polished_basalt_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_BASALT_TILES = registerBlock("polished_basalt_tiles",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_BASALT_TILES_STAIRS = registerBlock("polished_basalt_tiles_stairs",
            new StairsBlock(ModBlocks.POLISHED_BASALT_TILES.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block POLISHED_BASALT_TILES_SLAB = registerBlock("polished_basalt_tiles_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_BASALT_TILES_WALL = registerBlock("polished_basalt_tiles_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block GRAVESTONE = registerBlock("gravestone",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block GRAVESTONE_STAIRS = registerBlock("gravestone_stairs",
            new StairsBlock(ModBlocks.GRAVESTONE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block GRAVESTONE_SLAB = registerBlock("gravestone_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block GRAVESTONE_WALL = registerBlock("gravestone_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_GRAVESTONE = registerBlock("chiseled_gravestone",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block GRAVESTONE_BRICKS = registerBlock("gravestone_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block GRAVESTONE_BRICKS_STAIRS = registerBlock("gravestone_bricks_stairs",
            new StairsBlock(ModBlocks.GRAVESTONE_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block GRAVESTONE_BRICKS_SLAB = registerBlock("gravestone_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block GRAVESTONE_BRICKS_WALL = registerBlock("gravestone_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_GRAVESTONE = registerBlock("polished_gravestone",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_GRAVESTONE_STAIRS = registerBlock("polished_gravestone_stairs",
            new StairsBlock(ModBlocks.POLISHED_GRAVESTONE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block POLISHED_GRAVESTONE_SLAB = registerBlock("polished_gravestone_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_GRAVESTONE_WALL = registerBlock("polished_gravestone_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_DRIPSTONE = registerBlock("chiseled_dripstone",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block DRIPSTONE_BRICKS = registerBlock("dripstone_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block DRIPSTONE_BRICKS_STAIRS = registerBlock("dripstone_bricks_stairs",
            new StairsBlock(ModBlocks.DRIPSTONE_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block DRIPSTONE_BRICKS_SLAB = registerBlock("dripstone_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block DRIPSTONE_BRICKS_WALL = registerBlock("dripstone_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_DRIPSTONE = registerBlock("polished_dripstone",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_DRIPSTONE_STAIRS = registerBlock("polished_dripstone_stairs",
            new StairsBlock(ModBlocks.POLISHED_DRIPSTONE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block POLISHED_DRIPSTONE_SLAB = registerBlock("polished_dripstone_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_DRIPSTONE_WALL = registerBlock("polished_dripstone_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block BLUE_NETHER_BRICKS = registerBlock("blue_nether_bricks",
            new Block(BlockBuilders.netherBrick()));

    public static final Block BLUE_NETHER_BRICKS_STAIRS = registerBlock("blue_nether_bricks_stairs",
            new StairsBlock(ModBlocks.BLUE_NETHER_BRICKS.getDefaultState(), BlockBuilders.netherBrick()));

    public static final Block BLUE_NETHER_BRICKS_SLAB = registerBlock("blue_nether_bricks_slab",
            new SlabBlock(BlockBuilders.netherBrick()));

    public static final Block BLUE_NETHER_BRICKS_WALL = registerBlock("blue_nether_bricks_wall",
            new WallBlock(BlockBuilders.netherBrick()));

    public static final Block CHISELED_BLUE_NETHER_BRICKS = registerBlock("chiseled_blue_nether_bricks",
            new Block(BlockBuilders.netherBrick()));

    public static final Block CHISELED_RED_NETHER_BRICKS = registerBlock("chiseled_red_nether_bricks",
            new Block(BlockBuilders.netherBrick()));

    public static final Block POLISHED_BLUE_NETHER_BRICKS = registerBlock("polished_blue_nether_bricks",
            new Block(BlockBuilders.netherBrick()));

    public static final Block POLISHED_NETHER_BRICKS = registerBlock("polished_nether_bricks",
            new Block(BlockBuilders.netherBrick()));

    public static final Block POLISHED_RED_NETHER_BRICKS = registerBlock("polished_red_nether_bricks",
            new Block(BlockBuilders.netherBrick()));

    public static final Block TAINTED_NETHER_BRICKS = registerBlock("tainted_nether_bricks",
            new Block(BlockBuilders.netherBrick()));

    public static final Block TAINTED_NETHER_BRICKS_STAIRS = registerBlock("tainted_nether_bricks_stairs",
            new StairsBlock(ModBlocks.TAINTED_NETHER_BRICKS.getDefaultState(), BlockBuilders.netherBrick()));

    public static final Block TAINTED_NETHER_BRICKS_SLAB = registerBlock("tainted_nether_bricks_slab",
            new SlabBlock(BlockBuilders.netherBrick()));

    public static final Block TAINTED_NETHER_BRICKS_WALL = registerBlock("tainted_nether_bricks_wall",
            new WallBlock(BlockBuilders.netherBrick()));

    public static final Block CHISELED_SOUL_BRICKS = registerBlock("chiseled_soul_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_SOULSAND = registerBlock("polished_soulsand",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_SOULSAND_STAIRS = registerBlock("polished_soulsand_stairs",
            new StairsBlock(ModBlocks.POLISHED_SOULSAND.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block POLISHED_SOULSAND_SLAB = registerBlock("polished_soulsand_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_SOULSAND_WALL = registerBlock("polished_soulsand_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block POSSESSED_CHISELED_SOUL_BRICKS = registerBlock("possessed_chiseled_soul_bricks",
            new Block(BlockBuilders.possessed()));

    public static final Block SOUL_BRICKS = registerBlock("soul_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block SOUL_BRICKS_STAIRS = registerBlock("soul_bricks_stairs",
            new StairsBlock(ModBlocks.SOUL_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block SOUL_BRICKS_SLAB = registerBlock("soul_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block SOUL_BRICKS_WALL = registerBlock("soul_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_SNOW_BRICKS = registerBlock("chiseled_snow_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block PACKED_SNOW = registerBlock("packed_snow",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block PACKED_SNOW_STAIRS = registerBlock("packed_snow_stairs",
            new StairsBlock(ModBlocks.PACKED_SNOW.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block PACKED_SNOW_SLAB = registerBlock("packed_snow_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block PACKED_SNOW_WALL = registerBlock("packed_snow_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block SNOW_BRICKS = registerBlock("snow_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block SNOW_BRICKS_STAIRS = registerBlock("snow_bricks_stairs",
            new StairsBlock(ModBlocks.SNOW_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block SNOW_BRICKS_SLAB = registerBlock("snow_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block SNOW_BRICKS_WALL = registerBlock("snow_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_PACKED_ICE_BRICKS = registerBlock("chiseled_packed_ice_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block PACKED_ICE_BRICKS = registerBlock("packed_ice_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block PACKED_ICE_BRICKS_STAIRS = registerBlock("packed_ice_bricks_stairs",
            new StairsBlock(ModBlocks.PACKED_ICE_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block PACKED_ICE_BRICKS_SLAB = registerBlock("packed_ice_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block PACKED_ICE_BRICKS_WALL = registerBlock("packed_ice_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_PACKED_ICE = registerBlock("polished_packed_ice",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_PACKED_ICE_STAIRS = registerBlock("polished_packed_ice_stairs",
            new StairsBlock(ModBlocks.POLISHED_PACKED_ICE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block POLISHED_PACKED_ICE_SLAB = registerBlock("polished_packed_ice_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_PACKED_ICE_WALL = registerBlock("polished_packed_ice_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_PRISMARINE = registerBlock("chiseled_prismarine",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_PRISMARINE = registerBlock("polished_prismarine",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_PRISMARINE_STAIRS = registerBlock("polished_prismarine_stairs",
            new StairsBlock(ModBlocks.POLISHED_PRISMARINE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block POLISHED_PRISMARINE_SLAB = registerBlock("polished_prismarine_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_PRISMARINE_WALL = registerBlock("polished_prismarine_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block PRISMARINE_PILLAR = registerBlock("prismarine_pillar",
            new PillarBlock(BlockBuilders.stoneBlock()));

    public static final Block PRISMARINE_TILES = registerBlock("prismarine_tiles",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block PRISMARINE_TILES_STAIRS = registerBlock("prismarine_tiles_stairs",
            new StairsBlock(ModBlocks.PRISMARINE_TILES.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block PRISMARINE_TILES_SLAB = registerBlock("prismarine_tiles_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block PRISMARINE_TILES_WALL = registerBlock("prismarine_tiles_wall",
            new WallBlock(BlockBuilders.stoneBlock()));
    public static final Block DOLOMITE = registerBlock("dolomite",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POROUS_DOLOMITE = registerBlock("porous_dolomite",
            new PorousDolomiteBlock(BlockBuilders.stoneBlock()));


    public static final Block DOLOMITE_STAIRS = registerBlock("dolomite_stairs",
            new StairsBlock(ModBlocks.DOLOMITE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block DOLOMITE_SLAB = registerBlock("dolomite_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block DOLOMITE_WALL = registerBlock("dolomite_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_DOLOMITE = registerBlock("chiseled_dolomite",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_DOLOMITE = registerBlock("polished_dolomite",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_DOLOMITE_STAIRS = registerBlock("polished_dolomite_stairs",
            new StairsBlock(ModBlocks.POLISHED_DOLOMITE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block POLISHED_DOLOMITE_SLAB = registerBlock("polished_dolomite_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_DOLOMITE_WALL = registerBlock("polished_dolomite_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block DOLOMITE_BRICKS = registerBlock("dolomite_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block DOLOMITE_BRICKS_STAIRS = registerBlock("dolomite_bricks_stairs",
            new StairsBlock(ModBlocks.DOLOMITE_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block DOLOMITE_BRICKS_SLAB = registerBlock("dolomite_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block DOLOMITE_BRICKS_WALL = registerBlock("dolomite_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block DOLOMITE_PILLAR = registerBlock("dolomite_pillar",
            new PillarBlock(BlockBuilders.stoneBlock()));

    public static final Block RHYOLITE_PILLAR = registerBlock("rhyolite_pillar",
            new PillarBlock(BlockBuilders.stoneBlock()));

    public static final Block BRITTLE_BONE_BLOCK = registerBlock("brittle_bone_block",
            new PillarBlock(BlockBuilders.bone()));

    public static final Block CARVED_BRITTLE_BONE_BLOCK = registerBlock("carved_brittle_bone_block",
            new PillarBlock(BlockBuilders.bone()));

    public static final Block BLIGHTED_BONE_BLOCK = registerBlock("blighted_bone_block",
            new PillarBlock(BlockBuilders.bone()));

    public static final Block CARVED_BLIGHTED_BONE_BLOCK = registerBlock("carved_blighted_bone_block",
            new PillarBlock(BlockBuilders.bone()));

    public static final Block SCORCHED_BONE_BLOCK = registerBlock("scorched_bone_block",
            new PillarBlock(BlockBuilders.bone()));

    public static final Block CARVED_SCORCHED_BONE_BLOCK = registerBlock("carved_scorched_bone_block",
            new PillarBlock(BlockBuilders.bone()));

    public static final Block KYANITE = registerBlock("kyanite",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block KYANITE_STAIRS = registerBlock("kyanite_stairs",
            new StairsBlock(ModBlocks.KYANITE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block KYANITE_SLAB = registerBlock("kyanite_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block KYANITE_WALL = registerBlock("kyanite_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_KYANITE = registerBlock("chiseled_kyanite",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block KYANITE_BRICKS = registerBlock("kyanite_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block KYANITE_BRICKS_STAIRS = registerBlock("kyanite_bricks_stairs",
            new StairsBlock(ModBlocks.KYANITE_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block KYANITE_BRICKS_SLAB = registerBlock("kyanite_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block KYANITE_BRICKS_WALL = registerBlock("kyanite_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_KYANITE = registerBlock("polished_kyanite",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_KYANITE_STAIRS = registerBlock("polished_kyanite_stairs",
            new StairsBlock(ModBlocks.POLISHED_KYANITE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block POLISHED_KYANITE_SLAB = registerBlock("polished_kyanite_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block POLISHED_KYANITE_WALL = registerBlock("polished_kyanite_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block SCORIA = registerBlock("scoria",
            new PillarBlock(BlockBuilders.stoneBlock()));

    public static final Block MOLTEN_SCORIA = registerBlock("molten_scoria",
            new PillarBlock(BlockBuilders.stoneBlock()));

    public static final Block SCORIA_BRICKS = registerBlock("scoria_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block SCORIA_BRICKS_STAIRS = registerBlock("scoria_bricks_stairs",
            new StairsBlock(ModBlocks.SCORIA_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block SCORIA_BRICKS_SLAB = registerBlock("scoria_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block SCORIA_BRICKS_WALL = registerBlock("scoria_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));


    public static final Block MOLTEN_SCORIA_BRICKS = registerBlock("molten_scoria_bricks",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block MOLTEN_SCORIA_BRICKS_STAIRS = registerBlock("molten_scoria_bricks_stairs",
            new StairsBlock(ModBlocks.MOLTEN_SCORIA_BRICKS.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block MOLTEN_SCORIA_BRICKS_SLAB = registerBlock("molten_scoria_bricks_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block MOLTEN_SCORIA_BRICKS_WALL = registerBlock("molten_scoria_bricks_wall",
            new WallBlock(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_SCORIA = registerBlock("chiseled_scoria",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CHISELED_MOLTEN_SCORIA = registerBlock("chiseled_molten_scoria",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES = registerBlock("terracotta_shingles",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_WHITE = registerBlock("terracotta_shingles_white",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_LIGHT_GRAY = registerBlock("terracotta_shingles_light_gray",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_GRAY = registerBlock("terracotta_shingles_gray",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_BLACK = registerBlock("terracotta_shingles_black",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_BROWN = registerBlock("terracotta_shingles_brown",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_RED = registerBlock("terracotta_shingles_red",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_ORANGE = registerBlock("terracotta_shingles_orange",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_YELLOW = registerBlock("terracotta_shingles_yellow",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_LIME = registerBlock("terracotta_shingles_lime",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_GREEN = registerBlock("terracotta_shingles_green",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_CYAN = registerBlock("terracotta_shingles_cyan",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_LIGHT_BLUE = registerBlock("terracotta_shingles_light_blue",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_BLUE = registerBlock("terracotta_shingles_blue",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_PURPLE = registerBlock("terracotta_shingles_purple",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_MAGENTA = registerBlock("terracotta_shingles_magenta",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_PINK = registerBlock("terracotta_shingles_pink",
            new Block(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_STAIRS = registerBlock("terracotta_shingles_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_WHITE_STAIRS = registerBlock("terracotta_shingles_white_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_WHITE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_LIGHT_GRAY_STAIRS = registerBlock("terracotta_shingles_light_gray_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_LIGHT_GRAY.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_GRAY_STAIRS = registerBlock("terracotta_shingles_gray_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_GRAY.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_BLACK_STAIRS = registerBlock("terracotta_shingles_black_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_BLACK.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_BROWN_STAIRS = registerBlock("terracotta_shingles_brown_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_BROWN.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_RED_STAIRS = registerBlock("terracotta_shingles_red_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_RED.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_ORANGE_STAIRS = registerBlock("terracotta_shingles_orange_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_ORANGE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_YELLOW_STAIRS = registerBlock("terracotta_shingles_yellow_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_YELLOW.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_LIME_STAIRS = registerBlock("terracotta_shingles_lime_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_LIME.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_GREEN_STAIRS = registerBlock("terracotta_shingles_green_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_GREEN.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_CYAN_STAIRS = registerBlock("terracotta_shingles_cyan_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_CYAN.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_LIGHT_BLUE_STAIRS = registerBlock("terracotta_shingles_light_blue_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_LIGHT_BLUE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_BLUE_STAIRS = registerBlock("terracotta_shingles_blue_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_BLUE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_PURPLE_STAIRS = registerBlock("terracotta_shingles_purple_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_PURPLE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_MAGENTA_STAIRS = registerBlock("terracotta_shingles_magenta_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_MAGENTA.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_PINK_STAIRS = registerBlock("terracotta_shingles_pink_stairs",
            new StairsBlock(ModBlocks.TERRACOTTA_SHINGLES_PINK.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block TERRACOTTA_SHINGLES_SLAB = registerBlock("terracotta_shingles_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_WHITE_SLAB = registerBlock("terracotta_shingles_white_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));


    public static final Block TERRACOTTA_SHINGLES_LIGHT_GRAY_SLAB = registerBlock("terracotta_shingles_light_gray_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_GRAY_SLAB = registerBlock("terracotta_shingles_gray_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_BLACK_SLAB = registerBlock("terracotta_shingles_black_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_BROWN_SLAB = registerBlock("terracotta_shingles_brown_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_RED_SLAB = registerBlock("terracotta_shingles_red_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_ORANGE_SLAB = registerBlock("terracotta_shingles_orange_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_YELLOW_SLAB = registerBlock("terracotta_shingles_yellow_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_LIME_SLAB = registerBlock("terracotta_shingles_lime_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_GREEN_SLAB = registerBlock("terracotta_shingles_green_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_CYAN_SLAB = registerBlock("terracotta_shingles_cyan_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_LIGHT_BLUE_SLAB = registerBlock("terracotta_shingles_light_blue_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_BLUE_SLAB = registerBlock("terracotta_shingles_blue_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_PURPLE_SLAB = registerBlock("terracotta_shingles_purple_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_MAGENTA_SLAB = registerBlock("terracotta_shingles_magenta_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block TERRACOTTA_SHINGLES_PINK_SLAB = registerBlock("terracotta_shingles_pink_slab",
            new SlabBlock(BlockBuilders.terracottaShingles()));

    public static final Block CONCRETE_BRICKS_WHITE = registerBlock("concrete_bricks_white",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_LIGHT_GRAY = registerBlock("concrete_bricks_light_gray",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_GRAY = registerBlock("concrete_bricks_gray",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_BLACK = registerBlock("concrete_bricks_black",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_BROWN = registerBlock("concrete_bricks_brown",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_RED = registerBlock("concrete_bricks_red",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_ORANGE = registerBlock("concrete_bricks_orange",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_YELLOW = registerBlock("concrete_bricks_yellow",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_LIME = registerBlock("concrete_bricks_lime",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_GREEN = registerBlock("concrete_bricks_green",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_CYAN = registerBlock("concrete_bricks_cyan",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_LIGHT_BLUE = registerBlock("concrete_bricks_light_blue",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_BLUE = registerBlock("concrete_bricks_blue",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_PURPLE = registerBlock("concrete_bricks_purple",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_MAGENTA = registerBlock("concrete_bricks_magenta",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_PINK = registerBlock("concrete_bricks_pink",
            new Block(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_WHITE_STAIRS = registerBlock("concrete_bricks_white_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_WHITE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_LIGHT_GRAY_STAIRS = registerBlock("concrete_bricks_light_gray_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_LIGHT_GRAY.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_GRAY_STAIRS = registerBlock("concrete_bricks_gray_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_GRAY.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_BLACK_STAIRS = registerBlock("concrete_bricks_black_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_BLACK.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_BROWN_STAIRS = registerBlock("concrete_bricks_brown_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_BROWN.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_RED_STAIRS = registerBlock("concrete_bricks_red_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_RED.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_ORANGE_STAIRS = registerBlock("concrete_bricks_orange_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_ORANGE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_YELLOW_STAIRS = registerBlock("concrete_bricks_yellow_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_YELLOW.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_LIME_STAIRS = registerBlock("concrete_bricks_lime_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_LIME.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_GREEN_STAIRS = registerBlock("concrete_bricks_green_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_GREEN.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_CYAN_STAIRS = registerBlock("concrete_bricks_cyan_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_CYAN.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_LIGHT_BLUE_STAIRS = registerBlock("concrete_bricks_light_blue_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_LIGHT_BLUE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_BLUE_STAIRS = registerBlock("concrete_bricks_blue_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_BLUE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_PURPLE_STAIRS = registerBlock("concrete_bricks_purple_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_PURPLE.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_MAGENTA_STAIRS = registerBlock("concrete_bricks_magenta_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_MAGENTA.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_PINK_STAIRS = registerBlock("concrete_bricks_pink_stairs",
            new StairsBlock(ModBlocks.CONCRETE_BRICKS_PINK.getDefaultState(), BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_WHITE_SLAB = registerBlock("concrete_bricks_white_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_LIGHT_GRAY_SLAB = registerBlock("concrete_bricks_light_gray_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_GRAY_SLAB = registerBlock("concrete_bricks_gray_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_BLACK_SLAB = registerBlock("concrete_bricks_black_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_BROWN_SLAB = registerBlock("concrete_bricks_brown_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_RED_SLAB = registerBlock("concrete_bricks_red_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_ORANGE_SLAB = registerBlock("concrete_bricks_orange_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_YELLOW_SLAB = registerBlock("concrete_bricks_yellow_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_LIME_SLAB = registerBlock("concrete_bricks_lime_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_GREEN_SLAB = registerBlock("concrete_bricks_green_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_CYAN_SLAB = registerBlock("concrete_bricks_cyan_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_LIGHT_BLUE_SLAB = registerBlock("concrete_bricks_light_blue_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_BLUE_SLAB = registerBlock("concrete_bricks_blue_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_PURPLE_SLAB = registerBlock("concrete_bricks_purple_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_MAGENTA_SLAB = registerBlock("concrete_bricks_magenta_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block CONCRETE_BRICKS_PINK_SLAB = registerBlock("concrete_bricks_pink_slab",
            new SlabBlock(BlockBuilders.stoneBlock()));

    public static final Block SILT = registerBlock("silt",
            new Block(BlockBuilders.dirt()));

    public static final Block ECHO_GLASS = Registry.register(
            Registries.BLOCK,
            Identifier.of(Xenon.MOD_ID, "echo_glass"),
            new EchoGlassBlock(BlockBuilders.echoGlass()));


    public static final Block AQUARIUM_GLASS = Registry.register(
            Registries.BLOCK,
            Identifier.of(Xenon.MOD_ID, "aquarium_glass"),
            new TransparentBlock(BlockBuilders.aquaGlass()));

    public static final Block ROCK = registerBlock(
            "rock",
            new DecorationBlock(BlockBuilders.rockItem()));

    public static final Block PEBBLES = registerBlock(
            "pebbles",
            new DecorationBlock(BlockBuilders.rockItem()));

    public static final Block QUILTED_WOOL_WHITE = registerBlock("quilted_wool_white",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block QUILTED_WOOL_LIGHT_GRAY = registerBlock("quilted_wool_light_gray",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block QUILTED_WOOL_GRAY = registerBlock("quilted_wool_gray",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block QUILTED_WOOL_BLACK = registerBlock("quilted_wool_black",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block QUILTED_WOOL_BROWN = registerBlock("quilted_wool_brown",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block QUILTED_WOOL_RED = registerBlock("quilted_wool_red",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block QUILTED_WOOL_ORANGE = registerBlock("quilted_wool_orange",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block QUILTED_WOOL_YELLOW = registerBlock("quilted_wool_yellow",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block QUILTED_WOOL_LIME = registerBlock("quilted_wool_lime",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block QUILTED_WOOL_GREEN = registerBlock("quilted_wool_green",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block QUILTED_WOOL_CYAN = registerBlock("quilted_wool_cyan",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block QUILTED_WOOL_LIGHT_BLUE = registerBlock("quilted_wool_light_blue",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block QUILTED_WOOL_BLUE = registerBlock("quilted_wool_blue",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block QUILTED_WOOL_PURPLE = registerBlock("quilted_wool_purple",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block QUILTED_WOOL_MAGENTA = registerBlock("quilted_wool_magenta",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block QUILTED_WOOL_PINK = registerBlock("quilted_wool_pink",
            new Block(BlockBuilders.quiltedWool()));

    public static final Block FRAMED_WOODEN_CRATE = registerBlock("framed_wooden_crate",
            new Block(BlockBuilders.crates()));

    public static final Block CLOSED_WOODEN_CRATE = registerBlock("closed_wooden_crate",
            new Block(BlockBuilders.crates()));

    public static final Block SLATTED_WOODEN_CRATE = registerBlock("slatted_wooden_crate",
            new Block(BlockBuilders.crates()));

    public static final Block ENFORCED_WOODEN_CRATE = registerBlock("enforced_wooden_crate",
            new Block(BlockBuilders.crates()));

    public static final Block POTATO_CRATE = registerBlock("potato_crate",
            new Block(BlockBuilders.crates()));

    public static final Block CARROT_CRATE = registerBlock("carrot_crate",
            new Block(BlockBuilders.crates()));

    public static final Block BEET_CRATE = registerBlock("beet_crate",
            new Block(BlockBuilders.crates()));

    public static final Block APPLE_BASKET = registerBlock("apple_basket",
            new Block(BlockBuilders.crates()));

    public static final Block BERRY_BASKET = registerBlock("berry_basket",
            new Block(BlockBuilders.crates()));

    public static final Block BAMBOO_BUNDLE = registerBlock("bamboo_bundle",
            new PillarBlock(BlockBuilders.bambooCrates()));

    public static final Block CACTUS_BUNDLE = registerBlock("cactus_bundle",
            new PillarBlock(BlockBuilders.cactusCrates()));

    public static final Block SUGAR_CANE_BUNDLE = registerBlock("sugar_cane_bundle",
            new PillarBlock(BlockBuilders.crates()));

    public static final Block STICK_BUNDLE = registerBlock("stick_bundle",
            new PillarBlock(BlockBuilders.crates()));

    public static final Block WHITE_CRYSTAL = registerBlock(
            "white_crystal",
            new CrystalBlock(5.0F, 3.0F, BlockBuilders.crystal()));

    public static final Block WHITE_CRYSTAL_BLOCK = registerBlock("white_crystal_block",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block WHITE_CRYSTAL_BRICKS = registerBlock("white_crystal_bricks",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block CHISELED_WHITE_CRYSTAL_BRICKS = registerBlock("chiseled_white_crystal_bricks",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block WHITE_CRYSTAL_LANTERN = registerBlock("white_crystal_lantern",
            new AmethystBlock(BlockBuilders.crystalLantern()));

    public static final Block RED_CRYSTAL = registerBlock("red_crystal",
            new CrystalBlock(5.0F, 3.0F, BlockBuilders.crystal()));

    public static final Block RED_CRYSTAL_BLOCK = registerBlock("red_crystal_block",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block RED_CRYSTAL_BRICKS = registerBlock("red_crystal_bricks",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block CHISELED_RED_CRYSTAL_BRICKS = registerBlock("chiseled_red_crystal_bricks",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block RED_CRYSTAL_LANTERN = registerBlock("red_crystal_lantern",
            new AmethystBlock(BlockBuilders.crystalLantern()));

    public static final Block ORANGE_CRYSTAL = registerBlock("orange_crystal",
            new CrystalBlock(5.0F, 3.0F, BlockBuilders.crystal()));

    public static final Block ORANGE_CRYSTAL_BLOCK = registerBlock("orange_crystal_block",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block ORANGE_CRYSTAL_BRICKS = registerBlock("orange_crystal_bricks",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block CHISELED_ORANGE_CRYSTAL_BRICKS = registerBlock("chiseled_orange_crystal_bricks",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block ORANGE_CRYSTAL_LANTERN = registerBlock("orange_crystal_lantern",
            new AmethystBlock(BlockBuilders.crystalLantern()));

    public static final Block YELLOW_CRYSTAL = registerBlock("yellow_crystal",
            new CrystalBlock(5.0F, 3.0F, BlockBuilders.crystal()));

    public static final Block YELLOW_CRYSTAL_BLOCK = registerBlock("yellow_crystal_block",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block YELLOW_CRYSTAL_BRICKS = registerBlock("yellow_crystal_bricks",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block CHISELED_YELLOW_CRYSTAL_BRICKS = registerBlock("chiseled_yellow_crystal_bricks",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block YELLOW_CRYSTAL_LANTERN = registerBlock("yellow_crystal_lantern",
            new AmethystBlock(BlockBuilders.crystalLantern()));

    public static final Block GREEN_CRYSTAL = registerBlock("green_crystal",
            new CrystalBlock(5.0F, 3.0F, BlockBuilders.crystal()));

    public static final Block GREEN_CRYSTAL_BLOCK = registerBlock("green_crystal_block",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block GREEN_CRYSTAL_BRICKS = registerBlock("green_crystal_bricks",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block CHISELED_GREEN_CRYSTAL_BRICKS = registerBlock("chiseled_green_crystal_bricks",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block GREEN_CRYSTAL_LANTERN = registerBlock("green_crystal_lantern",
            new AmethystBlock(BlockBuilders.crystalLantern()));

    public static final Block BLUE_CRYSTAL = registerBlock("blue_crystal",
            new CrystalBlock(5.0F, 3.0F, BlockBuilders.crystal()));

    public static final Block BLUE_CRYSTAL_BLOCK = registerBlock("blue_crystal_block",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block BLUE_CRYSTAL_BRICKS = registerBlock("blue_crystal_bricks",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block CHISELED_BLUE_CRYSTAL_BRICKS = registerBlock("chiseled_blue_crystal_bricks",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block BLUE_CRYSTAL_LANTERN = registerBlock("blue_crystal_lantern",
            new AmethystBlock(BlockBuilders.crystalLantern()));

    public static final Block PURPLE_CRYSTAL = registerBlock("purple_crystal",
            new CrystalBlock(5.0F, 3.0F, BlockBuilders.crystal()));

    public static final Block PURPLE_CRYSTAL_BLOCK = registerBlock("purple_crystal_block",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block PURPLE_CRYSTAL_BRICKS = registerBlock("purple_crystal_bricks",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block CHISELED_PURPLE_CRYSTAL_BRICKS = registerBlock("chiseled_purple_crystal_bricks",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block PURPLE_CRYSTAL_LANTERN = registerBlock("purple_crystal_lantern",
            new AmethystBlock(BlockBuilders.crystalBlock()));

    public static final Block PRISM_LANTERN = registerBlock("prism_lantern",
            new PrismLanternBlock(BlockBuilders.crystalBlock()));

    public static final Block SHOJI = registerBlock("shoji",
            new Block(BlockBuilders.shoji()));

    public static final Block SALVAGING_TABLE = registerBlock("salvaging_table",
            new Block(BlockBuilders.table()));

    public static final Block MYCENA_MUSHROOM_STEM = registerBlock("mycena_mushroom_stem",
            new PillarBlock(BlockBuilders.mushroom()));

    public static final Block STRIPPED_MYCENA_MUSHROOM_STEM = registerBlock("stripped_mycena_mushroom_stem",
            new PillarBlock(BlockBuilders.mushroom()));

    public static final Block MYCENA_MUSHROOM_BLOCK = registerBlock("mycena_mushroom_block",
            new Block(BlockBuilders.mushroom()));

    public static final Block RAW_TURKEY_BLOCK = registerBlock("raw_turkey_block",    new RawTurkeyMeatBlock(BlockBuilders.turkey()));
    public static final Block COOKED_TURKEY_BLOCK = registerBlock("cooked_turkey_block", new CookedTurkeyMeatBlock(BlockBuilders.turkey()));
    public static final Block TURKEY_SKELETON = registerBlock("turkey_skeleton", new TurkeySkeletonBlock(BlockBuilders.turkeySkeleton()));
    // endregion

    // region Plants
    public static final Block AMARYLLIS = registerBlock("amaryllis",
            new ModTallPlantBlock(BlockBuilders.plants()));

    public static final Block CATTAIL = registerBlock("cattail",
            new ModTallPlantBlock(BlockBuilders.plants()));

    public static final Block OCULUS_ORCHID = registerBlock("oculus_orchid",
            new ModFlowerBlock(StatusEffects.FIRE_RESISTANCE, 0.35F,BlockBuilders.plants()));

    public static final Block SMALL_LILY =
            Registry.register(Registries.BLOCK, Identifier.of("xenon", "small_lily"), new ModLilyPadBlock(BlockBuilders.smallLily()));

    public static final Block HIBISCUS = registerBlock("hibiscus",
            new ModFlowerBlock(StatusEffects.ABSORPTION, 0.35F,BlockBuilders.plants()));

    public static final Block TALL_BEACH_GRASS = registerBlock(
            "tall_beach_grass", new ModTallPlantBlock(BlockBuilders.plants()));

    public static final Block BEACH_GRASS = registerBlock(
            "beach_grass", new ModShortPlantBlock((BlockBuilders.plants()), () -> (TallPlantBlock) TALL_BEACH_GRASS));

    public static final Block TALL_BRAMBLE = registerBlock(
            "tall_bramble", new TallBrambleBlock(BlockBuilders.bramble()));

    public static final Block BRAMBLE = registerBlock(
            "bramble", new ShortBrambleBlock(BlockBuilders.bramble(), () -> (TallPlantBlock) TALL_BRAMBLE));

    public static final Block TALL_DRY_GRASS = registerBlock(
            "tall_dry_grass", new ModTallPlantBlock(BlockBuilders.plants()));

    public static final Block DRY_GRASS = registerBlock(
            "dry_grass", new ModShortPlantBlock(BlockBuilders.plants(), () -> (TallPlantBlock) TALL_DRY_GRASS));

    public static final Block TALL_DRY_BUSH = registerBlock(
            "tall_dry_bush", new ModTallPlantBlock(BlockBuilders.plants()));

    public static final Block DRY_BUSH = registerBlock(
            "dry_bush", new ModShortPlantBlock(BlockBuilders.plants(), () -> (TallPlantBlock) TALL_DRY_BUSH));


    public static final Block TALL_FROSTED_GRASS = registerBlock(
            "tall_frosted_grass", new ModTallPlantBlock(BlockBuilders.plants()));

    public static final Block FROSTED_GRASS = registerBlock(
            "frosted_grass", new ModShortPlantBlock(BlockBuilders.plants(), () -> (TallPlantBlock) TALL_FROSTED_GRASS));

    public static final Block TALL_GRIMWEED = registerBlock(
            "tall_grimweed", new ModTallPlantBlock(BlockBuilders.plants()));

    public static final Block GRIMWEED = registerBlock(
            "grimweed", new ModShortPlantBlock(BlockBuilders.plants(), () -> (TallPlantBlock) TALL_GRIMWEED));

    public static final Block TALL_PALE_GRIMWEED = registerBlock(
            "tall_pale_grimweed", new ModTallPlantBlock(BlockBuilders.plants()));

    public static final Block PALE_GRIMWEED = registerBlock(
            "pale_grimweed", new ModShortPlantBlock(BlockBuilders.plants(), () -> (TallPlantBlock) TALL_PALE_GRIMWEED));

    public static final Block TALL_HOGWEED = registerBlock(
            "tall_hogweed", new ModTallPlantBlock(BlockBuilders.plants()));

    public static final Block HOGWEED = registerBlock(
            "hogweed", new ModShortPlantBlock(BlockBuilders.plants(), () -> (TallPlantBlock) TALL_HOGWEED));

    public static final Block TALL_ORANGE_MYCENA = registerBlock(
            "tall_orange_mycena", new TallOrangeMycenaBlock(BlockBuilders.plants()));

    public static final Block ORANGE_MYCENA = registerBlock(
            "orange_mycena", new OrangeMycenaBlock(BlockBuilders.plants()));

    public static final Block TALL_SOUL_STALKS = registerBlock(
            "tall_soul_stalks", new ModTallPlantBlock(BlockBuilders.plants()));

    public static final Block SOUL_STALKS = registerBlock(
            "soul_stalks", new ModShortPlantBlock(BlockBuilders.plants(), () -> (TallPlantBlock) TALL_SOUL_STALKS));

    public static final Block CLOVER = registerBlock(
            "clover", new SmallDecorationBlock(BlockBuilders.plants()));

    public static final Block BLUE_AUBRIETA = registerBlock(
            "blue_aubrieta", new SmallDecorationBlock(BlockBuilders.plants()));

    public static final Block PINK_AUBRIETA = registerBlock(
            "pink_aubrieta", new SmallDecorationBlock(BlockBuilders.plants()));

    public static final Block PURPLE_AUBRIETA = registerBlock(
            "purple_aubrieta", new SmallDecorationBlock(BlockBuilders.plants()));

    public static final Block WHITE_AUBRIETA = registerBlock(
            "white_aubrieta", new SmallDecorationBlock(BlockBuilders.plants()));

    public static final Block RED_AUBRIETA = registerBlock(
            "red_aubrieta", new SmallDecorationBlock(BlockBuilders.plants()));

    public static final Block STICK = registerBlock(
            "stick", new PlacedStickBlock(BlockBuilders.stickPlaceable()));

    public static final Block SCULK_VINES =
            registerBlock("sculk_vines",
                    new SculkVinesBlock(BlockBuilders.vines()));

    public static final Block SCULK_VINES_END =
            registerBlock("sculk_vines_end",
                    new SculkVinesEndBlock(BlockBuilders.vines()));

    public static final Block WARPED_VEIL =
            registerBlock("warped_veil",
                    new WarpedVeilBlock(BlockBuilders.vines()));

    public static final Block WARPED_VEIL_BOTTOM =
            registerBlock("warped_veil_bottom",
                    new WarpedVeilEndBlock(BlockBuilders.vines()));

    public static final Block ASH = registerBlock("ash",
            new GroundCoverBlock(BlockBuilders.ash()));

    public static final Block DRIED_LEAF_LITTER = registerBlock("dried_leaf_litter",
            new RandomRotationBlock(BlockBuilders.natural()));

    public static final Block SHELF_FUNGUS = registerBlock("shelf_fungus",
            new RandomRotationBlock(BlockBuilders.naturalMushroom()));

    public static final Block[] PLANT_BLOCKS = {
            STICK,
            OCULUS_ORCHID,
            HIBISCUS,
            BRAMBLE,
            BEACH_GRASS,
            DRY_BUSH,
            DRY_GRASS,
            FROSTED_GRASS,
            GRIMWEED,
            PALE_GRIMWEED,
            HOGWEED,
            ORANGE_MYCENA,
            CLOVER,
            SOUL_STALKS,

    };
    public static final Block GRIMOSS_HANG_BOTTOM = registerBlock("grimoss_hang_bottom",
            new GrimossVineEndBlock(BlockBuilders.mossHang()));
    public static final Block GRIMOSS_HANG = registerBlock("grimoss_hang",
            new GrimossVineBlock(BlockBuilders.mossHang()));
    public static final Block GRIMOSS = registerBlock("grimoss",
            new GrimossBlock(BlockBuilders.mossCover()));
    public static final Block DAMP_MOSS_HANG_BOTTOM = registerBlock("damp_moss_hang_bottom",
            new DampMossVineEndBlock(BlockBuilders.mossHang()));

    public static final Block DAMP_MOSS_HANG = registerBlock("damp_moss_hang",
            new DampMossVineBlock(BlockBuilders.mossHang()));

    public static final Block DAMP_MOSS = registerBlock("damp_moss",
            new DampMossBlock(BlockBuilders.mossCover()));
    // endregion

    public static void registerModBlocks() {
        Xenon.LOGGER.info("Registering Mod Blocks for " + Xenon.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(fabricItemGroupEntries -> {
        });
    }
}
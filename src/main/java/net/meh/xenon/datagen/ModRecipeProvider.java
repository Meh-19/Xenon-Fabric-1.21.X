package net.meh.xenon.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.meh.xenon.block.ModBlockFamilies;
import net.meh.xenon.block.ModBlocks;
import net.meh.xenon.item.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.SlabBlock;
import net.minecraft.data.server.recipe.*;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {

    public ModRecipeProvider(
            FabricDataOutput output,
            CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture
    ) {
        super(output, registriesFuture);
    }

    // ── Wood family helper ────────────────────────────────────────────────

    /** A full wood type with logs that produce planks. */
    private record WoodFamily(
            Block log, Block wood, Block strippedLog, Block strippedWood,
            Block planks, Block stairs, Block slab,
            Block fence, Block fenceGate,
            Block button, Block pressurePlate
    ) {}

    /** A planks-only family (no logs). */
    private record PlankFamily(
            Block planks, Block stairs, Block slab,
            Block fence, Block fenceGate,
            Block button, Block pressurePlate
    ) {}

    // ── generate() ────────────────────────────────────────────────────────

    @Override
    public void generate(RecipeExporter exporter) {
        generateStoneRecipes(exporter);
        generateOreRecipes(exporter);
        generateStorageRecipes(exporter);
        generateToolRecipes(exporter);
        generateArmorRecipes(exporter);
        generateWoodRecipes(exporter);
        generateFoodRecipes(exporter); // ← ADD THIS
    }

    private void generateFoodRecipes(RecipeExporter exporter) {
        offerFoodCooking(exporter, ModItems.RAW_TURKEY, ModItems.COOKED_TURKEY, 0.35f, "turkey");
    }

    private void offerFoodCooking(
            RecipeExporter exporter,
            ItemConvertible input, Item output,
            float xp, String group
    ) {
        String inputPath  = Registries.ITEM.getId(input.asItem()).getPath();
        String outputPath = Registries.ITEM.getId(output).getPath();

        CookingRecipeJsonBuilder.createSmelting(
                        Ingredient.ofItems(input), RecipeCategory.FOOD, output, xp, 200)
                .group(group)
                .criterion("has_raw", conditionsFromItem(input))
                .offerTo(exporter, modId(outputPath + "_from_smelting_" + inputPath));

        CookingRecipeJsonBuilder.createSmoking(
                        Ingredient.ofItems(input), RecipeCategory.FOOD, output, xp, 100)
                .group(group)
                .criterion("has_raw", conditionsFromItem(input))
                .offerTo(exporter, modId(outputPath + "_from_smoking_" + inputPath));

        CookingRecipeJsonBuilder.createCampfireCooking(
                        Ingredient.ofItems(input), RecipeCategory.FOOD, output, xp, 600)
                .group(group)
                .criterion("has_raw", conditionsFromItem(input))
                .offerTo(exporter, modId(outputPath + "_from_campfire_" + inputPath));
    }

    private void generateStoneRecipes(RecipeExporter exporter) {
        for (var family : ModBlockFamilies.STONES) {

            Block stonecutSrc = family.stonecutInput();
            if (stonecutSrc != null) {
                Ingredient stonecutIngredient = Ingredient.ofItems(stonecutSrc);
                for (Block output : family.all()) {
                    if (output == stonecutSrc) continue;
                    int count = (output instanceof SlabBlock) ? 2 : 1;
                    StonecuttingRecipeJsonBuilder
                            .createStonecutting(stonecutIngredient, RecipeCategory.BUILDING_BLOCKS, output, count)
                            .criterion("has_input", conditionsFromItem(stonecutSrc))
                            .offerTo(exporter, suffixedId(stonecutSrc, output));
                }
            }

            offerSet(exporter, family.base(),          family.stairs(),              family.slab(),              family.wall());
            offerSet(exporter, family.polished(),      family.polishedStairs(),      family.polishedSlab(),      family.polishedWall());
            offerSet(exporter, family.bricks(),        family.bricksStairs(),        family.bricksSlab(),        family.bricksWall());
            offerSet(exporter, family.tiles(),         family.tilesStairs(),         family.tilesSlab(),         family.tilesWall());
            offerSet(exporter, family.crackedBricks(), family.crackedBricksStairs(), family.crackedBricksSlab(), family.crackedBricksWall());
            offerSet(exporter, family.mossyBricks(),   family.mossyBricksStairs(),   family.mossyBricksSlab(),   family.mossyBricksWall());
            offerSet(exporter, family.sandyBricks(),   family.sandyBricksStairs(),   family.sandyBricksSlab(),   family.sandyBricksWall());
            offerSet(exporter, family.mossy(),         family.mossyStairs(),         family.mossySlab(),         family.mossyWall());
            offerSet(exporter, family.moltenBricks(),  family.moltenBricksStairs(),  family.moltenBricksSlab(),  family.moltenBricksWall());
            offerSet(exporter, family.cut(),           family.cutStairs(),           family.cutSlab(),           family.cutWall());
            offerSet(exporter, family.cobbled(),       family.cobbledStairs(),       family.cobbledSlab(),       family.cobbledWall());

            offerPolishedConversion(exporter, family.base(),     family.polished());
            offerPolishedConversion(exporter, family.polished(), family.bricks());
            offerPolishedConversion(exporter, family.bricks(),   family.tiles());
            offerCrackedConversion(exporter,  family.bricks(),   family.crackedBricks());
            offerMossyConversion(exporter,    family.bricks(),   family.mossyBricks());
            offerMossyConversion(exporter,    family.base(),     family.mossy());
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // ORE SMELTING & BLASTING
    // ═══════════════════════════════════════════════════════════════════════

    private void generateOreRecipes(RecipeExporter exporter) {
        offerSmeltAndBlast(exporter, ModBlocks.PLATINUM_ORE,           ModItems.PLATINUM, 1.0f, "platinum");
        offerSmeltAndBlast(exporter, ModBlocks.DEEPSLATE_PLATINUM_ORE, ModItems.PLATINUM, 1.0f, "platinum");
        offerSmeltAndBlast(exporter, ModBlocks.RUBY_ORE,               ModItems.RUBY,     1.0f, "ruby");
        offerSmeltAndBlast(exporter, ModBlocks.DEEPSLATE_RUBY_ORE,     ModItems.RUBY,     1.0f, "ruby");
    }

    private void offerSmeltAndBlast(
            RecipeExporter exporter, ItemConvertible input, Item output,
            float xp, String group
    ) {
        String inputPath = Registries.ITEM.getId(input.asItem()).getPath();
        String outputPath = Registries.ITEM.getId(output).getPath();

        CookingRecipeJsonBuilder.createSmelting(
                        Ingredient.ofItems(input), RecipeCategory.MISC, output, xp, 200)
                .group(group)
                .criterion("has_ore", conditionsFromItem(input))
                .offerTo(exporter, modId(outputPath + "_from_smelting_" + inputPath));

        CookingRecipeJsonBuilder.createBlasting(
                        Ingredient.ofItems(input), RecipeCategory.MISC, output, xp, 100)
                .group(group)
                .criterion("has_ore", conditionsFromItem(input))
                .offerTo(exporter, modId(outputPath + "_from_blasting_" + inputPath));
    }

    // ═══════════════════════════════════════════════════════════════════════
    // STORAGE BLOCKS (9 ↔ 1)
    // ═══════════════════════════════════════════════════════════════════════

    private void generateStorageRecipes(RecipeExporter exporter) {
        offerReversibleCompactingRecipes(exporter,
                RecipeCategory.MISC, ModItems.PLATINUM,
                RecipeCategory.BUILDING_BLOCKS, ModBlocks.PLATINUM_BLOCK);

        offerReversibleCompactingRecipes(exporter,
                RecipeCategory.MISC, ModItems.RUBY,
                RecipeCategory.BUILDING_BLOCKS, ModBlocks.RUBY_BLOCK);
    }

    // ═══════════════════════════════════════════════════════════════════════
    // TOOLS
    // ═══════════════════════════════════════════════════════════════════════

    private void generateToolRecipes(RecipeExporter exporter) {
        Item mat = ModItems.PLATINUM;
        Item stick = Items.STICK;

        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.PLATINUM_SWORD)
                .input('M', mat).input('S', stick)
                .pattern("M").pattern("M").pattern("S")
                .criterion("has_platinum", conditionsFromItem(mat))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.PLATINUM_PICKAXE)
                .input('M', mat).input('S', stick)
                .pattern("MMM").pattern(" S ").pattern(" S ")
                .criterion("has_platinum", conditionsFromItem(mat))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.PLATINUM_AXE)
                .input('M', mat).input('S', stick)
                .pattern("MM").pattern("MS").pattern(" S")
                .criterion("has_platinum", conditionsFromItem(mat))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.PLATINUM_SHOVEL)
                .input('M', mat).input('S', stick)
                .pattern("M").pattern("S").pattern("S")
                .criterion("has_platinum", conditionsFromItem(mat))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.PLATINUM_HOE)
                .input('M', mat).input('S', stick)
                .pattern("MM").pattern(" S").pattern(" S")
                .criterion("has_platinum", conditionsFromItem(mat))
                .offerTo(exporter);
    }

    // ═══════════════════════════════════════════════════════════════════════
    // ARMOR
    // ═══════════════════════════════════════════════════════════════════════

    private void generateArmorRecipes(RecipeExporter exporter) {
        Item mat = ModItems.PLATINUM;

        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.PLATINUM_HELMET)
                .input('M', mat)
                .pattern("MMM").pattern("M M")
                .criterion("has_platinum", conditionsFromItem(mat))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.PLATINUM_CHESTPLATE)
                .input('M', mat)
                .pattern("M M").pattern("MMM").pattern("MMM")
                .criterion("has_platinum", conditionsFromItem(mat))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.PLATINUM_LEGGINGS)
                .input('M', mat)
                .pattern("MMM").pattern("M M").pattern("M M")
                .criterion("has_platinum", conditionsFromItem(mat))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.PLATINUM_BOOTS)
                .input('M', mat)
                .pattern("M M").pattern("M M")
                .criterion("has_platinum", conditionsFromItem(mat))
                .offerTo(exporter);
    }

    // ═══════════════════════════════════════════════════════════════════════
    // WOOD
    // ═══════════════════════════════════════════════════════════════════════

    private void generateWoodRecipes(RecipeExporter exporter) {

        // 7 standard wood types with logs
        List<WoodFamily> woods = List.of(
                new WoodFamily(ModBlocks.MAPLE_LOG, ModBlocks.MAPLE_WOOD, ModBlocks.STRIPPED_MAPLE_LOG, ModBlocks.STRIPPED_MAPLE_WOOD,
                        ModBlocks.MAPLE_PLANKS, ModBlocks.MAPLE_STAIRS, ModBlocks.MAPLE_SLAB,
                        ModBlocks.MAPLE_FENCE, ModBlocks.MAPLE_FENCE_GATE, ModBlocks.MAPLE_BUTTON, ModBlocks.MAPLE_PRESSURE_PLATE),

                new WoodFamily(ModBlocks.BLEAK_LOG, ModBlocks.BLEAK_WOOD, ModBlocks.STRIPPED_BLEAK_LOG, ModBlocks.STRIPPED_BLEAK_WOOD,
                        ModBlocks.BLEAK_PLANKS, ModBlocks.BLEAK_STAIRS, ModBlocks.BLEAK_SLAB,
                        ModBlocks.BLEAK_FENCE, ModBlocks.BLEAK_FENCE_GATE, ModBlocks.BLEAK_BUTTON, ModBlocks.BLEAK_PRESSURE_PLATE),

                new WoodFamily(ModBlocks.FIR_LOG, ModBlocks.FIR_WOOD, ModBlocks.STRIPPED_FIR_LOG, ModBlocks.STRIPPED_FIR_WOOD,
                        ModBlocks.FIR_PLANKS, ModBlocks.FIR_STAIRS, ModBlocks.FIR_SLAB,
                        ModBlocks.FIR_FENCE, ModBlocks.FIR_FENCE_GATE, ModBlocks.FIR_BUTTON, ModBlocks.FIR_PRESSURE_PLATE),

                new WoodFamily(ModBlocks.PALM_LOG, ModBlocks.PALM_WOOD, ModBlocks.STRIPPED_PALM_LOG, ModBlocks.STRIPPED_PALM_WOOD,
                        ModBlocks.PALM_PLANKS, ModBlocks.PALM_STAIRS, ModBlocks.PALM_SLAB,
                        ModBlocks.PALM_FENCE, ModBlocks.PALM_FENCE_GATE, ModBlocks.PALM_BUTTON, ModBlocks.PALM_PRESSURE_PLATE),

                new WoodFamily(ModBlocks.BAYOU_LOG, ModBlocks.BAYOU_WOOD, ModBlocks.STRIPPED_BAYOU_LOG, ModBlocks.STRIPPED_BAYOU_WOOD,
                        ModBlocks.BAYOU_PLANKS, ModBlocks.BAYOU_STAIRS, ModBlocks.BAYOU_SLAB,
                        ModBlocks.BAYOU_FENCE, ModBlocks.BAYOU_FENCE_GATE, ModBlocks.BAYOU_BUTTON, ModBlocks.BAYOU_PRESSURE_PLATE),

                new WoodFamily(ModBlocks.WISTERIA_LOG, ModBlocks.WISTERIA_WOOD, ModBlocks.STRIPPED_WISTERIA_LOG, ModBlocks.STRIPPED_WISTERIA_WOOD,
                        ModBlocks.WISTERIA_PLANKS, ModBlocks.WISTERIA_STAIRS, ModBlocks.WISTERIA_SLAB,
                        ModBlocks.WISTERIA_FENCE, ModBlocks.WISTERIA_FENCE_GATE, ModBlocks.WISTERIA_BUTTON, ModBlocks.WISTERIA_PRESSURE_PLATE),

                new WoodFamily(ModBlocks.BAOBAB_LOG, ModBlocks.BAOBAB_WOOD, ModBlocks.STRIPPED_BAOBAB_LOG, ModBlocks.STRIPPED_BAOBAB_WOOD,
                        ModBlocks.BAOBAB_PLANKS, ModBlocks.BAOBAB_STAIRS, ModBlocks.BAOBAB_SLAB,
                        ModBlocks.BAOBAB_FENCE, ModBlocks.BAOBAB_FENCE_GATE, ModBlocks.BAOBAB_BUTTON, ModBlocks.BAOBAB_PRESSURE_PLATE)
        );

        for (WoodFamily w : woods) {
            offerLogToPlanks(exporter, w);
            offerPlankDerivatives(exporter, w.planks, w.stairs, w.slab, w.fence, w.fenceGate, w.button, w.pressurePlate);
        }

        // Base fungal (planks-only, no logs)
        offerPlankDerivatives(exporter,
                ModBlocks.FUNGAL_PLANKS, ModBlocks.FUNGAL_STAIRS, ModBlocks.FUNGAL_SLAB,
                ModBlocks.FUNGAL_FENCE, ModBlocks.FUNGAL_FENCE_GATE, ModBlocks.FUNGAL_BUTTON, ModBlocks.FUNGAL_PRESSURE_PLATE);

        // Colored fungal variants (planks-only)
        List<PlankFamily> coloredFungal = List.of(
                new PlankFamily(ModBlocks.WHITE_FUNGAL_PLANKS, ModBlocks.WHITE_FUNGAL_STAIRS, ModBlocks.WHITE_FUNGAL_SLAB,
                        ModBlocks.WHITE_FUNGAL_FENCE, ModBlocks.WHITE_FUNGAL_FENCE_GATE, ModBlocks.WHITE_FUNGAL_BUTTON, ModBlocks.WHITE_FUNGAL_PRESSURE_PLATE),
                new PlankFamily(ModBlocks.LIGHT_GRAY_FUNGAL_PLANKS, ModBlocks.LIGHT_GRAY_FUNGAL_STAIRS, ModBlocks.LIGHT_GRAY_FUNGAL_SLAB,
                        ModBlocks.LIGHT_GRAY_FUNGAL_FENCE, ModBlocks.LIGHT_GRAY_FUNGAL_FENCE_GATE, ModBlocks.LIGHT_GRAY_FUNGAL_BUTTON, ModBlocks.LIGHT_GRAY_FUNGAL_PRESSURE_PLATE),
                new PlankFamily(ModBlocks.GRAY_FUNGAL_PLANKS, ModBlocks.GRAY_FUNGAL_STAIRS, ModBlocks.GRAY_FUNGAL_SLAB,
                        ModBlocks.GRAY_FUNGAL_FENCE, ModBlocks.GRAY_FUNGAL_FENCE_GATE, ModBlocks.GRAY_FUNGAL_BUTTON, ModBlocks.GRAY_FUNGAL_PRESSURE_PLATE),
                new PlankFamily(ModBlocks.BLACK_FUNGAL_PLANKS, ModBlocks.BLACK_FUNGAL_STAIRS, ModBlocks.BLACK_FUNGAL_SLAB,
                        ModBlocks.BLACK_FUNGAL_FENCE, ModBlocks.BLACK_FUNGAL_FENCE_GATE, ModBlocks.BLACK_FUNGAL_BUTTON, ModBlocks.BLACK_FUNGAL_PRESSURE_PLATE),
                new PlankFamily(ModBlocks.BROWN_FUNGAL_PLANKS, ModBlocks.BROWN_FUNGAL_STAIRS, ModBlocks.BROWN_FUNGAL_SLAB,
                        ModBlocks.BROWN_FUNGAL_FENCE, ModBlocks.BROWN_FUNGAL_FENCE_GATE, ModBlocks.BROWN_FUNGAL_BUTTON, ModBlocks.BROWN_FUNGAL_PRESSURE_PLATE),
                new PlankFamily(ModBlocks.RED_FUNGAL_PLANKS, ModBlocks.RED_FUNGAL_STAIRS, ModBlocks.RED_FUNGAL_SLAB,
                        ModBlocks.RED_FUNGAL_FENCE, ModBlocks.RED_FUNGAL_FENCE_GATE, ModBlocks.RED_FUNGAL_BUTTON, ModBlocks.RED_FUNGAL_PRESSURE_PLATE),
                new PlankFamily(ModBlocks.ORANGE_FUNGAL_PLANKS, ModBlocks.ORANGE_FUNGAL_STAIRS, ModBlocks.ORANGE_FUNGAL_SLAB,
                        ModBlocks.ORANGE_FUNGAL_FENCE, ModBlocks.ORANGE_FUNGAL_FENCE_GATE, ModBlocks.ORANGE_FUNGAL_BUTTON, ModBlocks.ORANGE_FUNGAL_PRESSURE_PLATE),
                new PlankFamily(ModBlocks.YELLOW_FUNGAL_PLANKS, ModBlocks.YELLOW_FUNGAL_STAIRS, ModBlocks.YELLOW_FUNGAL_SLAB,
                        ModBlocks.YELLOW_FUNGAL_FENCE, ModBlocks.YELLOW_FUNGAL_FENCE_GATE, ModBlocks.YELLOW_FUNGAL_BUTTON, ModBlocks.YELLOW_FUNGAL_PRESSURE_PLATE),
                new PlankFamily(ModBlocks.LIME_FUNGAL_PLANKS, ModBlocks.LIME_FUNGAL_STAIRS, ModBlocks.LIME_FUNGAL_SLAB,
                        ModBlocks.LIME_FUNGAL_FENCE, ModBlocks.LIME_FUNGAL_FENCE_GATE, ModBlocks.LIME_FUNGAL_BUTTON, ModBlocks.LIME_FUNGAL_PRESSURE_PLATE),
                new PlankFamily(ModBlocks.GREEN_FUNGAL_PLANKS, ModBlocks.GREEN_FUNGAL_STAIRS, ModBlocks.GREEN_FUNGAL_SLAB,
                        ModBlocks.GREEN_FUNGAL_FENCE, ModBlocks.GREEN_FUNGAL_FENCE_GATE, ModBlocks.GREEN_FUNGAL_BUTTON, ModBlocks.GREEN_FUNGAL_PRESSURE_PLATE),
                new PlankFamily(ModBlocks.CYAN_FUNGAL_PLANKS, ModBlocks.CYAN_FUNGAL_STAIRS, ModBlocks.CYAN_FUNGAL_SLAB,
                        ModBlocks.CYAN_FUNGAL_FENCE, ModBlocks.CYAN_FUNGAL_FENCE_GATE, ModBlocks.CYAN_FUNGAL_BUTTON, ModBlocks.CYAN_FUNGAL_PRESSURE_PLATE),
                new PlankFamily(ModBlocks.LIGHT_BLUE_FUNGAL_PLANKS, ModBlocks.LIGHT_BLUE_FUNGAL_STAIRS, ModBlocks.LIGHT_BLUE_FUNGAL_SLAB,
                        ModBlocks.LIGHT_BLUE_FUNGAL_FENCE, ModBlocks.LIGHT_BLUE_FUNGAL_FENCE_GATE, ModBlocks.LIGHT_BLUE_FUNGAL_BUTTON, ModBlocks.LIGHT_BLUE_FUNGAL_PRESSURE_PLATE),
                new PlankFamily(ModBlocks.BLUE_FUNGAL_PLANKS, ModBlocks.BLUE_FUNGAL_STAIRS, ModBlocks.BLUE_FUNGAL_SLAB,
                        ModBlocks.BLUE_FUNGAL_FENCE, ModBlocks.BLUE_FUNGAL_FENCE_GATE, ModBlocks.BLUE_FUNGAL_BUTTON, ModBlocks.BLUE_FUNGAL_PRESSURE_PLATE),
                new PlankFamily(ModBlocks.PURPLE_FUNGAL_PLANKS, ModBlocks.PURPLE_FUNGAL_STAIRS, ModBlocks.PURPLE_FUNGAL_SLAB,
                        ModBlocks.PURPLE_FUNGAL_FENCE, ModBlocks.PURPLE_FUNGAL_FENCE_GATE, ModBlocks.PURPLE_FUNGAL_BUTTON, ModBlocks.PURPLE_FUNGAL_PRESSURE_PLATE),
                new PlankFamily(ModBlocks.MAGENTA_FUNGAL_PLANKS, ModBlocks.MAGENTA_FUNGAL_STAIRS, ModBlocks.MAGENTA_FUNGAL_SLAB,
                        ModBlocks.MAGENTA_FUNGAL_FENCE, ModBlocks.MAGENTA_FUNGAL_FENCE_GATE, ModBlocks.MAGENTA_FUNGAL_BUTTON, ModBlocks.MAGENTA_FUNGAL_PRESSURE_PLATE),
                new PlankFamily(ModBlocks.PINK_FUNGAL_PLANKS, ModBlocks.PINK_FUNGAL_STAIRS, ModBlocks.PINK_FUNGAL_SLAB,
                        ModBlocks.PINK_FUNGAL_FENCE, ModBlocks.PINK_FUNGAL_FENCE_GATE, ModBlocks.PINK_FUNGAL_BUTTON, ModBlocks.PINK_FUNGAL_PRESSURE_PLATE)
        );

        for (PlankFamily pf : coloredFungal) {
            offerPlankDerivatives(exporter, pf.planks, pf.stairs, pf.slab, pf.fence, pf.fenceGate, pf.button, pf.pressurePlate);
        }
    }

    // ── Wood helpers ──────────────────────────────────────────────────────

    /** 1 log/wood/stripped → 4 planks (4 shapeless recipes). */
    private void offerLogToPlanks(RecipeExporter exporter, WoodFamily w) {
        String planksPath = Registries.BLOCK.getId(w.planks).getPath();

        for (Block logVariant : new Block[]{w.log, w.wood, w.strippedLog, w.strippedWood}) {
            String logPath = Registries.BLOCK.getId(logVariant).getPath();
            ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, w.planks, 4)
                    .input(logVariant)
                    .group(planksPath)
                    .criterion("has_log", conditionsFromItem(logVariant))
                    .offerTo(exporter, modId(planksPath + "_from_" + logPath));
        }
    }

    /** Planks → stairs, slab, fence, fence gate, button, pressure plate. */
    private void offerPlankDerivatives(
            RecipeExporter exporter,
            Block planks, Block stairs, Block slab,
            Block fence, Block fenceGate,
            Block button, Block pressurePlate
    ) {
        Ingredient plankIngredient = Ingredient.ofItems(planks);

        // Stairs
        createStairsRecipe(stairs, plankIngredient)
                .criterion("has_planks", conditionsFromItem(planks))
                .offerTo(exporter);

        // Slab
        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, slab, plankIngredient)
                .criterion("has_planks", conditionsFromItem(planks))
                .offerTo(exporter);

        // Fence
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, fence, 3)
                .input('P', planks).input('S', Items.STICK)
                .pattern("PSP").pattern("PSP")
                .criterion("has_planks", conditionsFromItem(planks))
                .offerTo(exporter);

        // Fence gate
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, fenceGate)
                .input('P', planks).input('S', Items.STICK)
                .pattern("SPS").pattern("SPS")
                .criterion("has_planks", conditionsFromItem(planks))
                .offerTo(exporter);

        // Button
        ShapelessRecipeJsonBuilder.create(RecipeCategory.REDSTONE, button)
                .input(planks)
                .criterion("has_planks", conditionsFromItem(planks))
                .offerTo(exporter);

        // Pressure plate
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, pressurePlate)
                .input('P', planks)
                .pattern("PP")
                .criterion("has_planks", conditionsFromItem(planks))
                .offerTo(exporter);
    }

    // ═══════════════════════════════════════════════════════════════════════
    // SHARED STONE HELPERS (unchanged from original)
    // ═══════════════════════════════════════════════════════════════════════

    private static Identifier suffixedId(Block input, Block output) {
        String outputPath = Registries.BLOCK.getId(output).getPath();
        String inputPath  = Registries.BLOCK.getId(input).getPath();
        return Identifier.of(net.meh.xenon.Xenon.MOD_ID,
                outputPath + "_from_stonecutting_" + inputPath);
    }

    private static Identifier modId(String path) {
        return Identifier.of(net.meh.xenon.Xenon.MOD_ID, path);
    }

    private void offerSet(RecipeExporter exporter, Block base, Block stairs, Block slab, Block wall) {
        if (base == null) return;
        Ingredient ingredient = Ingredient.ofItems(base);

        if (stairs != null) {
            createStairsRecipe(stairs, ingredient)
                    .criterion("has_base", conditionsFromItem(base))
                    .offerTo(exporter);
        }
        if (slab != null) {
            createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, slab, ingredient)
                    .criterion("has_base", conditionsFromItem(base))
                    .offerTo(exporter);
        }
        if (wall != null) {
            ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, wall, 6)
                    .input('#', ingredient)
                    .pattern("###").pattern("###")
                    .criterion("has_base", conditionsFromItem(base))
                    .offerTo(exporter);
        }
    }

    private void offerPolishedConversion(RecipeExporter exporter, Block base, Block polished) {
        if (base == null || polished == null) return;
        StonecuttingRecipeJsonBuilder.createStonecutting(
                        Ingredient.ofItems(base), RecipeCategory.BUILDING_BLOCKS, polished)
                .criterion("has_base", conditionsFromItem(base))
                .offerTo(exporter);
    }

    private void offerCrackedConversion(RecipeExporter exporter, Block bricks, Block cracked) {
        if (bricks == null || cracked == null) return;
        CookingRecipeJsonBuilder.createSmelting(
                        Ingredient.ofItems(bricks), RecipeCategory.BUILDING_BLOCKS, cracked, 0.1f, 200)
                .criterion("has_bricks", conditionsFromItem(bricks))
                .offerTo(exporter);
    }

    private void offerMossyConversion(RecipeExporter exporter, Block base, Block mossy) {
        if (base == null || mossy == null) return;
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, mossy)
                .input(base).input(Items.VINE)
                .criterion("has_base", conditionsFromItem(base))
                .offerTo(exporter);
    }


}
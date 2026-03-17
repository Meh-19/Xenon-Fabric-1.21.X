package net.meh.xenon.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.meh.xenon.Xenon;
import net.meh.xenon.block.ModBlocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    /**
     * "Xenon Items" — plants, crystals, materials, and decorative one-offs.
     * Add new special items here manually as they are introduced in ModItems.
     */
    public static final ItemGroup XENON_ITEMS_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(Xenon.MOD_ID, "xenon_items"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.RUBY))
                    .displayName(Text.translatable("itemgroup.xenon.xenon_items"))
                    .entries((ctx, entries) -> {
                        // Materials & misc
                        entries.add(ModItems.PLATINUM);
                        entries.add(ModItems.RUBY);
                        entries.add(ModItems.BLIGHT_ESSENCE);
                        entries.add(ModItems.DOLOMITE_DUST);

                        // Crystals
                        entries.add(ModBlocks.WHITE_CRYSTAL);
                        entries.add(ModBlocks.RED_CRYSTAL);
                        entries.add(ModBlocks.ORANGE_CRYSTAL);
                        entries.add(ModBlocks.YELLOW_CRYSTAL);
                        entries.add(ModBlocks.GREEN_CRYSTAL);
                        entries.add(ModBlocks.BLUE_CRYSTAL);
                        entries.add(ModBlocks.PURPLE_CRYSTAL);

                        // Plants & flora
                        entries.add(ModBlocks.AMARYLLIS);
                        entries.add(ModBlocks.CATTAIL);
                        entries.add(ModBlocks.OCULUS_ORCHID);
                        entries.add(ModItems.SMALL_LILY);
                        entries.add(ModBlocks.HIBISCUS);
                        entries.add(ModBlocks.BRAMBLE);
                        entries.add(ModBlocks.TALL_BRAMBLE);
                        entries.add(ModBlocks.BEACH_GRASS);
                        entries.add(ModBlocks.TALL_BEACH_GRASS);
                        entries.add(ModBlocks.DRY_BUSH);
                        entries.add(ModBlocks.TALL_DRY_BUSH);
                        entries.add(ModBlocks.DRY_GRASS);
                        entries.add(ModBlocks.TALL_DRY_GRASS);
                        entries.add(ModBlocks.FROSTED_GRASS);
                        entries.add(ModBlocks.TALL_FROSTED_GRASS);
                        entries.add(ModBlocks.GRIMWEED);
                        entries.add(ModBlocks.TALL_GRIMWEED);
                        entries.add(ModBlocks.PALE_GRIMWEED);
                        entries.add(ModBlocks.TALL_PALE_GRIMWEED);
                        entries.add(ModBlocks.HOGWEED);
                        entries.add(ModBlocks.TALL_HOGWEED);
                        entries.add(ModBlocks.ORANGE_MYCENA);
                        entries.add(ModBlocks.TALL_ORANGE_MYCENA);
                        entries.add(ModBlocks.CLOVER);
                        entries.add(ModBlocks.SOUL_STALKS);
                        entries.add(ModBlocks.TALL_SOUL_STALKS);
                        entries.add(ModBlocks.SCULK_VINES);
                        entries.add(ModBlocks.WARPED_VEIL);
                        entries.add(ModBlocks.ASH);
                        entries.add(ModBlocks.ROCK);
                        entries.add(ModBlocks.PEBBLES);
                        entries.add(ModBlocks.STICK);
                    })
                    .build());

    /**
     * "Xenon Blocks" — auto-populated from ModBlocks.getAll().
     * Every block registered through registerBlock() appears here automatically.
     * No manual entry needed when adding new blocks.
     */
    public static final ItemGroup XENON_BLOCKS_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(Xenon.MOD_ID, "xenon_blocks"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModBlocks.PLATINUM_BLOCK))
                    .displayName(Text.translatable("itemgroup.xenon.xenon_blocks"))
                    .entries((ctx, entries) -> ModBlocks.getAll().forEach(entries::add))
                    .build());

    /**
     * "Xenon Tools" — all mod equipment. Add new tools/armor here manually.
     */
    public static final ItemGroup XENON_TOOLS_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(Xenon.MOD_ID, "xenon_tools"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.PLATINUM_SWORD))
                    .displayName(Text.translatable("itemgroup.xenon.xenon_tools"))
                    .entries((ctx, entries) -> {
                        entries.add(ModItems.PLATINUM_SWORD);
                        entries.add(ModItems.PLATINUM_PICKAXE);
                        entries.add(ModItems.PLATINUM_SHOVEL);
                        entries.add(ModItems.PLATINUM_AXE);
                        entries.add(ModItems.PLATINUM_HOE);
                        entries.add(ModItems.PLATINUM_HELMET);
                        entries.add(ModItems.PLATINUM_CHESTPLATE);
                        entries.add(ModItems.PLATINUM_LEGGINGS);
                        entries.add(ModItems.PLATINUM_BOOTS);
                        entries.add(ModItems.ROCKET_BOOTS);
                    })
                    .build());

    public static void registerModItemGroups() {
        Xenon.LOGGER.info("Registering item groups for " + Xenon.MOD_ID);
    }
}
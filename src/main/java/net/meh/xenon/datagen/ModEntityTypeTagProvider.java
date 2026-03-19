package net.meh.xenon.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.meh.xenon.item.custom.CaptureNetItem;
import net.minecraft.entity.EntityType;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;

public class ModEntityTypeTagProvider extends FabricTagProvider.EntityTypeTagProvider {

    public ModEntityTypeTagProvider(FabricDataOutput output,
                                    CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {

        // ═══════════════════════════════════════════════════════════════════
        // CAPTURABLE — can be caught directly with the capture net
        // ═══════════════════════════════════════════════════════════════════

        getOrCreateTagBuilder(CaptureNetItem.CAPTURABLE)

                // ── Vanilla passive / neutral ──
                .add(EntityType.ALLAY)
                .add(EntityType.ARMADILLO)
                .add(EntityType.AXOLOTL)
                .add(EntityType.BAT)
                .add(EntityType.BEE)
                .add(EntityType.CAMEL)
                .add(EntityType.CAT)
                .add(EntityType.CHICKEN)
                .add(EntityType.COD)
                .add(EntityType.COW)
                .add(EntityType.DOLPHIN)
                .add(EntityType.DONKEY)
                .add(EntityType.FOX)
                .add(EntityType.FROG)
                .add(EntityType.GLOW_SQUID)
                .add(EntityType.GOAT)
                .add(EntityType.HOGLIN)
                .add(EntityType.HORSE)
                .add(EntityType.LLAMA)
                .add(EntityType.MOOSHROOM)
                .add(EntityType.MULE)
                .add(EntityType.OCELOT)
                .add(EntityType.PANDA)
                .add(EntityType.PARROT)
                .add(EntityType.PIG)
                .add(EntityType.POLAR_BEAR)
                .add(EntityType.PUFFERFISH)
                .add(EntityType.RABBIT)
                .add(EntityType.SALMON)
                .add(EntityType.SHEEP)
                .add(EntityType.SKELETON_HORSE)
                .add(EntityType.SNIFFER)
                .add(EntityType.SNOW_GOLEM)
                .add(EntityType.SQUID)
                .add(EntityType.STRIDER)
                .add(EntityType.TADPOLE)
                .add(EntityType.TRADER_LLAMA)
                .add(EntityType.TROPICAL_FISH)
                .add(EntityType.TURTLE)
                .add(EntityType.VILLAGER)
                .add(EntityType.WANDERING_TRADER)
                .add(EntityType.WOLF)
                .add(EntityType.ZOMBIE_HORSE)

                // ── Vanilla hostile (regular strength) ──
                .add(EntityType.BLAZE)
                .add(EntityType.CAVE_SPIDER)
                .add(EntityType.CREEPER)
                .add(EntityType.DROWNED)
                .add(EntityType.ENDERMITE)
                .add(EntityType.EVOKER)
                .add(EntityType.GHAST)
                .add(EntityType.HUSK)
                .add(EntityType.ILLUSIONER)
                .add(EntityType.MAGMA_CUBE)
                .add(EntityType.PHANTOM)
                .add(EntityType.PIGLIN)
                .add(EntityType.PILLAGER)
                .add(EntityType.SHULKER)
                .add(EntityType.SILVERFISH)
                .add(EntityType.SKELETON)
                .add(EntityType.SLIME)
                .add(EntityType.SPIDER)
                .add(EntityType.STRAY)
                .add(EntityType.VEX)
                .add(EntityType.VINDICATOR)
                .add(EntityType.WITCH)
                .add(EntityType.WITHER_SKELETON)
                .add(EntityType.ZOGLIN)
                .add(EntityType.ZOMBIE)
                .add(EntityType.ZOMBIE_VILLAGER)
                .add(EntityType.ZOMBIFIED_PIGLIN);

                // ── Xenon mobs ──
//                .addOptional(id("xenon", "butterfly"))
//                .addOptional(id("xenon", "cockatrice"))
//                .addOptional(id("xenon", "copper_golem"))
//                .addOptional(id("xenon", "crab"))
//                .addOptional(id("xenon", "crocodile"))
//                .addOptional(id("xenon", "dragonfly"))
//                .addOptional(id("xenon", "dust_devil"))
//                .addOptional(id("xenon", "eel"))
//                .addOptional(id("xenon", "fish"))
//                .addOptional(id("xenon", "glare"))
//                .addOptional(id("xenon", "imp"))
//                .addOptional(id("xenon", "lasso_bandit"))
//                .addOptional(id("xenon", "moobloom"))
//                .addOptional(id("xenon", "mummy"))
//                .addOptional(id("xenon", "penguin"))
//                .addOptional(id("xenon", "poacher"))
//                .addOptional(id("xenon", "pumpkin_spirit"))
//                .addOptional(id("xenon", "py"))
//                .addOptional(id("xenon", "pyro_bandit"))
//                .addOptional(id("xenon", "rascal"))
//                .addOptional(id("xenon", "rat"))
//                .addOptional(id("xenon", "snail"))
//                .addOptional(id("xenon", "songbird"))
//                .addOptional(id("xenon", "tombed"))
//                .addOptional(id("xenon", "toxic_sporent"))
//                .addOptional(id("xenon", "tuff_golem"))
//                .addOptional(id("xenon", "turkey"))
//                .addOptional(id("xenon", "wraith"))
//                .addOptional(id("xenon", "zebra"))
//
//                // ── Argon mobs ──
//                .addOptional(id("argon", "aerbunny"))
//                .addOptional(id("argon", "aerwhale"))
//                .addOptional(id("argon", "blitz"))
//                .addOptional(id("argon", "moa"))
//                .addOptional(id("argon", "phyg"))
//                .addOptional(id("argon", "sheepuff"))
//                .addOptional(id("argon", "skyak"))
//                .addOptional(id("argon", "swet"))
//                .addOptional(id("argon", "zephyr"));

        // ═══════════════════════════════════════════════════════════════════
        // CAPTURABLE WHEN WEAKENED — need weakness potion splash first
        // ═══════════════════════════════════════════════════════════════════

        getOrCreateTagBuilder(CaptureNetItem.CAPTURABLE_WHEN_WEAKENED)

                // ── Vanilla strong mobs ──
                .add(EntityType.ELDER_GUARDIAN)
                .add(EntityType.ENDERMAN)
                .add(EntityType.GUARDIAN)
                .add(EntityType.IRON_GOLEM)
                .add(EntityType.PIGLIN_BRUTE)
                .add(EntityType.RAVAGER)
                .add(EntityType.WARDEN)
                .add(EntityType.WITHER)
                .add(EntityType.ENDER_DRAGON)
                .add(EntityType.BREEZE)
                .addOptional(id("xenon", "grizzly_bear"));
//                .addOptional(id("xenon", "elder_pumpkin_spirit"))
//                .addOptional(id("xenon", "grim"))
//                .addOptional(id("xenon", "gullet"))
//                .addOptional(id("xenon", "iceologer"))
//                .addOptional(id("xenon", "mangler"))
//                .addOptional(id("xenon", "mimic"))
//                .addOptional(id("xenon", "mistral"))
//                .addOptional(id("xenon", "mistral_devil"))
//                .addOptional(id("xenon", "scalder"))
//                .addOptional(id("xenon", "scarab_army"))
//                .addOptional(id("xenon", "scoria_golem"))
//                .addOptional(id("xenon", "strata_golem"));
    }

    private static Identifier id(String namespace, String path) {
        return Identifier.of(namespace, path);
    }
}
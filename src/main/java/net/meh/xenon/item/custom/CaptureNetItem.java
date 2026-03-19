package net.meh.xenon.item.custom;

import net.meh.xenon.Xenon;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.CustomModelDataComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class CaptureNetItem extends Item {

    public static final TagKey<EntityType<?>> CAPTURABLE =
            TagKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(Xenon.MOD_ID, "capturable"));
    public static final TagKey<EntityType<?>> CAPTURABLE_WHEN_WEAKENED =
            TagKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(Xenon.MOD_ID, "capturable_when_weakened"));

    // ── Mob → model index map ──────────────────────────────────────────────────
    // Each index corresponds to a model override in capture_net.json.
    // The model file at capture_net_mob/{name}.json shows that mob's overlay texture.
    // 999 = fallback for mobs not in this map.
    private static final Map<String, Integer> MOB_INDEX_MAP = new HashMap<>();

    static {
        String[] mobs = {
                "aerbunny", "aerwhale", "allay", "armadillo", "axolotl",
                "bat", "bee", "blaze", "blitz", "butterfly",
                "camel", "cat", "cave_spider", "chicken", "cockatrice",
                "cod", "copper_golem", "cow", "crab", "creeper",
                "crocodile", "dolphin", "donkey", "dragonfly", "drowned",
                "dust_devil", "eel", "elder_guardian", "elder_pumpkin_spirit", "enderman",
                "endermite", "evoker", "fish", "fox", "frog",
                "ghast", "glare", "glow_squid", "goat", "grim",
                "grizzly_bear", "guardian", "gullet", "hoglin", "horse",
                "husk", "iceologer", "illusioner", "imp", "lasso_bandit",
                "llama", "magma_cube", "mangler", "mimic", "mistral",
                "mistral_devil", "moa", "moobloom", "mooshroom", "mule",
                "mummy", "ocelot", "panda", "parrot", "penguin",
                "phantom", "phyg", "pig", "piglin", "piglin_brute",
                "pillager", "poacher", "polar_bear", "pufferfish", "pumpkin_spirit",
                "py", "pyro_bandit", "rabbit", "rascal", "rat",
                "ravager", "salmon", "scalder", "scarab_army", "scoria_golem",
                "sheep", "sheepuff", "shulker", "silverfish", "skeleton",
                "skeleton_horse", "skyak", "slime", "snail", "sniffer",
                "songbird", "spider", "squid", "strata_golem", "stray",
                "strider", "swet", "tadpole", "tombed", "toxic_sporent",
                "trader_llama", "tropical_fish", "tuff_golem", "turkey", "turtle",
                "unknown", "vex", "villager", "vindicator", "wandering_trader",
                "warden", "witch", "wither_skeleton", "wolf", "wraith",
                "zebra", "zephyr", "zoglin", "zombie", "zombie_horse",
                "zombie_villager", "zombified_piglin"
        };
        for (int i = 0; i < mobs.length; i++) {
            MOB_INDEX_MAP.put(mobs[i], i + 1);  // 1-indexed
        }
    }

    /**
     * Returns the model index for a given entity type ID.
     * Used by the model predicate on the client to pick the right overlay texture.
     */
    public static int getMobModelIndex(String entityTypeId) {
        // Extract the path part: "minecraft:cow" → "cow", "xenon:turkey" → "turkey"
        String path = entityTypeId;
        int colon = entityTypeId.indexOf(':');
        if (colon >= 0) path = entityTypeId.substring(colon + 1);

        return MOB_INDEX_MAP.getOrDefault(path, 999);  // 999 = generic fallback
    }

    public CaptureNetItem(Settings settings) {
        super(settings.maxDamage(3));
    }

    // ── Right-click entity: capture ────────────────────────────────────────────

    @Override
    public ActionResult useOnEntity(ItemStack stack, PlayerEntity player, LivingEntity target, Hand hand) {
        if (player.getWorld().isClient()) return ActionResult.PASS;

        if (hasCapturedMob(stack)) return ActionResult.PASS;

        EntityType<?> type = target.getType();
        boolean directlyCapturable = type.isIn(CAPTURABLE);
        boolean strongMob = type.isIn(CAPTURABLE_WHEN_WEAKENED);

        if (!directlyCapturable && !strongMob) return ActionResult.PASS;

        if (strongMob && !directlyCapturable) {
            if (!target.hasStatusEffect(StatusEffects.WEAKNESS)) {
                player.sendMessage(
                        Text.literal("This mob must be weakened in order to be captured!")
                                .formatted(Formatting.RED),
                        true
                );
                return ActionResult.FAIL;
            }
        }

        // Save full entity data
        NbtCompound entityNbt = new NbtCompound();
        target.saveSelfNbt(entityNbt);
        entityNbt.remove("Pos");
        entityNbt.remove("Motion");
        entityNbt.remove("UUID");

        // Build net data
        String typeId = EntityType.getId(type).toString();
        NbtCompound netNbt = new NbtCompound();
        netNbt.put("EntityData", entityNbt);
        netNbt.putString("EntityType", typeId);
        netNbt.putString("EntityName", target.getName().getString());
        netNbt.putInt("MobModelIndex", getMobModelIndex(typeId));

        // Store on item
        ItemStack netStack = player.getStackInHand(hand);
        netStack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(netNbt));

        // Set custom model data for the item model override
        netStack.set(DataComponentTypes.CUSTOM_MODEL_DATA,
                new CustomModelDataComponent(getMobModelIndex(typeId)));

        target.discard();

        // Sweep effect — sound + particles at the mob's last position
        player.getWorld().playSound(null, target.getX(), target.getY(), target.getZ(),
                SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, player.getSoundCategory(), 1.0F, 1.0F);
        ((ServerWorld) player.getWorld()).spawnParticles(
                ParticleTypes.SWEEP_ATTACK,
                target.getX(), target.getY() + target.getHeight() * 0.5, target.getZ(),
                1, 0.0, 0.0, 0.0, 0.0);

        player.swingHand(hand);

        return ActionResult.SUCCESS;
    }

    // ── Right-click block: release ─────────────────────────────────────────────

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        if (world.isClient()) return ActionResult.PASS;

        PlayerEntity player = context.getPlayer();
        ItemStack stack = context.getStack();
        if (player == null) return ActionResult.PASS;

        if (!hasCapturedMob(stack)) return ActionResult.PASS;

        NbtComponent component = stack.get(DataComponentTypes.CUSTOM_DATA);
        if (component == null) return ActionResult.PASS;
        NbtCompound netNbt = component.copyNbt();

        // Spawn position on the clicked face
        BlockPos clickedPos = context.getBlockPos();
        Direction side = context.getSide();
        BlockPos spawnPos = clickedPos.offset(side);

        double x = spawnPos.getX() + 0.5;
        double y = spawnPos.getY();
        double z = spawnPos.getZ() + 0.5;

        if (side == Direction.UP) {
            y = clickedPos.getY() + 1.0;
        } else if (side == Direction.DOWN) {
            y = clickedPos.getY() - 1.0;
        }

        // Recreate entity from saved NBT
        NbtCompound entityNbt = netNbt.getCompound("EntityData");
        ServerWorld serverWorld = (ServerWorld) world;

        Optional<Entity> optEntity = EntityType.getEntityFromNbt(entityNbt, serverWorld);
        if (optEntity.isEmpty()) return ActionResult.FAIL;

        Entity entity = optEntity.get();
        float yaw = player.getYaw() + 180F;
        entity.refreshPositionAndAngles(x, y, z, yaw, 0F);
        serverWorld.spawnEntity(entity);

        // Sweep effect — sound + particles at the spawn position
        world.playSound(null, x, y, z,
                SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, player.getSoundCategory(), 1.0F, 1.0F);
        serverWorld.spawnParticles(
                ParticleTypes.SWEEP_ATTACK,
                x, y + entity.getHeight() * 0.5, z,
                1, 0.0, 0.0, 0.0, 0.0);

        // Clear net
        clearCapturedMob(stack);

        // Damage on release only
        EquipmentSlot slot = (context.getHand() == Hand.MAIN_HAND)
                ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
        stack.damage(1, player, slot);

        player.swingHand(context.getHand());
        return ActionResult.SUCCESS;
    }

    // ── NBT helpers ────────────────────────────────────────────────────────────

    public static boolean hasCapturedMob(ItemStack stack) {
        NbtComponent component = stack.get(DataComponentTypes.CUSTOM_DATA);
        if (component == null) return false;
        return component.copyNbt().contains("EntityData");
    }

    public static String getCapturedTypeId(ItemStack stack) {
        NbtComponent component = stack.get(DataComponentTypes.CUSTOM_DATA);
        if (component == null) return "";
        return component.copyNbt().getString("EntityType");
    }

    public static String getCapturedName(ItemStack stack) {
        NbtComponent component = stack.get(DataComponentTypes.CUSTOM_DATA);
        if (component == null) return "";
        return component.copyNbt().getString("EntityName");
    }

    private static void clearCapturedMob(ItemStack stack) {
        stack.remove(DataComponentTypes.CUSTOM_DATA);
        stack.remove(DataComponentTypes.CUSTOM_MODEL_DATA);
    }

    // ── Tooltip ────────────────────────────────────────────────────────────────

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        if (hasCapturedMob(stack)) {
            String name = getCapturedName(stack);
            tooltip.add(Text.literal("Mob: ")
                    .formatted(Formatting.GRAY)
                    .append(Text.literal(name).formatted(Formatting.WHITE)));
        }

        tooltip.add(Text.empty());
        tooltip.add(Text.literal("Collect and drop off")
                .formatted(Formatting.GRAY));
        tooltip.add(Text.literal("mobs where you please")
                .formatted(Formatting.GRAY));
    }

}
package net.meh.xenon.event;

import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.meh.xenon.item.custom.CaptureNetItem;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

/**
 * Intercepts entity interactions BEFORE the entity processes them.
 * This ensures the capture net works on villagers, horses, llamas, pigs,
 * and any other entity that has its own right-click behavior (trade, mount, etc.).
 *
 * Register in your mod initializer:
 *   CaptureNetEventHandler.register();
 */
public class CaptureNetEventHandler {

    public static void register() {
        UseEntityCallback.EVENT.register(CaptureNetEventHandler::onUseEntity);
    }

    private static ActionResult onUseEntity(PlayerEntity player, World world,
                                            Hand hand, Entity entity,
                                            @Nullable EntityHitResult hitResult) {
        ItemStack stack = player.getStackInHand(hand);

        // Only intercept when holding a capture net
        if (!(stack.getItem() instanceof CaptureNetItem)) return ActionResult.PASS;

        // Must be a living entity
        if (!(entity instanceof LivingEntity target)) return ActionResult.PASS;

        // Let the item handle the actual logic (checks tags, weakness, saves NBT, etc.)
        // This fires BEFORE entity.interact(), so villager trades / horse mounting never happens.
        ActionResult result = stack.getItem().useOnEntity(stack, player, target, hand);

        // If capture succeeded or failed with a message, consume the interaction
        // so the entity's own behavior (trade screen, mount, etc.) doesn't fire.
        if (result != ActionResult.PASS) {
            return result;
        }

        return ActionResult.PASS;
    }
}
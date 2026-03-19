package net.meh.xenon.item.custom;

import net.meh.xenon.block.ModBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Cooked turkey — can be eaten directly (better restore) OR placed as a block.
 * When placed becomes TurkeyMeatBlock(cooked) at BITES=0.
 */
public class CookedTurkeyItem extends Item {

    public CookedTurkeyItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext ctx) {
        World world = ctx.getWorld();
        BlockPos pos = ctx.getBlockPos().offset(ctx.getSide());
        PlayerEntity player = ctx.getPlayer();

        if (player == null) return ActionResult.PASS;

        BlockState below = world.getBlockState(pos.down());
        if (!below.isSolid()) return ActionResult.FAIL;
        if (!world.getBlockState(pos).isAir()) return ActionResult.FAIL;

        if (!world.isClient()) {
            world.setBlockState(pos,
                    ModBlocks.COOKED_TURKEY_BLOCK.getDefaultState(),
                    net.minecraft.block.Block.NOTIFY_ALL);
            world.playSound(null, pos,
                    SoundEvents.BLOCK_GRASS_PLACE,
                    SoundCategory.BLOCKS, 1.0f, 1.0f);
            if (!player.getAbilities().creativeMode) {
                ctx.getStack().decrement(1);
            }
        }

        return ActionResult.success(world.isClient());
    }
}
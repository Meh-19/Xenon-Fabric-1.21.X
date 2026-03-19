package net.meh.xenon.item.custom;

import net.meh.xenon.block.ModBlocks;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Raw turkey — can be eaten directly (small restore, chance of food poisoning)
 * OR placed as a block (raw_turkey_block at BITES=0).
 */
public class RawTurkeyItem extends Item {

    /** 30% chance of food poisoning when eaten raw — same odds as raw chicken. */
    private static final float POISON_CHANCE = 0.30f;

    public RawTurkeyItem(Settings settings) {
        super(settings);
    }


    @Override
    public ActionResult useOnBlock(ItemUsageContext ctx) {
        World world     = ctx.getWorld();
        BlockPos pos    = ctx.getBlockPos().offset(ctx.getSide());
        PlayerEntity player = ctx.getPlayer();

        if (player == null) return ActionResult.PASS;
        if (!world.getBlockState(pos.down()).isSolid()) return ActionResult.FAIL;
        if (!world.getBlockState(pos).isAir()) return ActionResult.FAIL;

        if (!world.isClient()) {
            world.setBlockState(pos,
                    ModBlocks.RAW_TURKEY_BLOCK.getDefaultState(),
                    net.minecraft.block.Block.NOTIFY_ALL);
            world.playSound(null, pos,
                    SoundEvents.BLOCK_GRASS_PLACE,
                    SoundCategory.BLOCKS, 1.0f, 1.0f);
            if (!player.getAbilities().creativeMode) ctx.getStack().decrement(1);
        }

        return ActionResult.success(world.isClient());
    }
}
package net.meh.xenon.block.custom;

import net.meh.xenon.item.ModItems;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;

public class RawTurkeyMeatBlock extends TurkeyMeatBlock {

    public RawTurkeyMeatBlock(Settings settings) {
        super(settings, false);
    }

    @Override
    public ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state) {
        return new ItemStack(ModItems.RAW_TURKEY);
    }
}
package net.meh.xenon.block.custom;

import net.meh.xenon.item.ModItems;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;

public class CookedTurkeyMeatBlock extends TurkeyMeatBlock {

    public CookedTurkeyMeatBlock(Settings settings) {
        super(settings, true);
    }

    @Override
    public ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state) {
        return new ItemStack(ModItems.COOKED_TURKEY);
    }
}
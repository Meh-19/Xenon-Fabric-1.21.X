package net.meh.xenon.block.custom.vines;

import com.mojang.serialization.MapCodec;
import net.meh.xenon.block.ModBlocks;
import net.minecraft.block.AbstractPlantStemBlock;
import net.minecraft.block.Block;

public class WarpedVeilBlock extends AbstractModVineStem {

    public static final MapCodec<WarpedVeilBlock> CODEC = createCodec(WarpedVeilBlock::new);

    public WarpedVeilBlock(Settings settings) { super(settings); }

    @Override
    protected Block getEndBlock() { return ModBlocks.WARPED_VEIL_BOTTOM; }

    @Override
    protected MapCodec<? extends AbstractPlantStemBlock> getCodec() { return CODEC; }
}
package net.meh.xenon.block.custom.vines;

import com.mojang.serialization.MapCodec;
import net.meh.xenon.block.ModBlocks;
import net.minecraft.block.AbstractPlantBlock;
import net.minecraft.block.Block;

public class WarpedVeilEndBlock extends AbstractModVineEnd {

    public static final MapCodec<WarpedVeilEndBlock> CODEC = createCodec(WarpedVeilEndBlock::new);

    public WarpedVeilEndBlock(Settings settings) { super(settings); }

    @Override
    protected Block getStemBlock() { return ModBlocks.WARPED_VEIL; }

    @Override
    protected MapCodec<? extends AbstractPlantBlock> getCodec() { return CODEC; }
}
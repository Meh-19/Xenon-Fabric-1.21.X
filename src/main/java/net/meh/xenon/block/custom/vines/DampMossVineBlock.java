package net.meh.xenon.block.custom.vines;

import com.mojang.serialization.MapCodec;
import net.meh.xenon.block.ModBlocks;
import net.minecraft.block.AbstractPlantStemBlock;
import net.minecraft.block.Block;

public class DampMossVineBlock extends AbstractModVineStem {

    public static final MapCodec<DampMossVineBlock> CODEC = createCodec(DampMossVineBlock::new);

    public DampMossVineBlock(Settings settings) { super(settings); }

    @Override
    protected Block getEndBlock() { return ModBlocks.DAMP_MOSS_HANG_BOTTOM; }

    @Override
    protected MapCodec<? extends AbstractPlantStemBlock> getCodec() { return CODEC; }
}
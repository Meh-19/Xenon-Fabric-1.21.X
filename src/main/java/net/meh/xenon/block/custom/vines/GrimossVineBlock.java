package net.meh.xenon.block.custom.vines;

import com.mojang.serialization.MapCodec;
import net.meh.xenon.block.ModBlocks;
import net.minecraft.block.AbstractPlantStemBlock;
import net.minecraft.block.Block;

public class GrimossVineBlock extends AbstractModVineStem {

    public static final MapCodec<GrimossVineBlock> CODEC = createCodec(GrimossVineBlock::new);

    public GrimossVineBlock(Settings settings) { super(settings); }

    @Override
    protected Block getEndBlock() { return ModBlocks.GRIMOSS_HANG_BOTTOM; }

    @Override
    protected MapCodec<? extends AbstractPlantStemBlock> getCodec() { return CODEC; }
}
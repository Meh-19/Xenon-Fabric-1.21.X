package net.meh.xenon.block.custom.vines;

import com.mojang.serialization.MapCodec;
import net.meh.xenon.block.ModBlocks;
import net.minecraft.block.AbstractPlantBlock;
import net.minecraft.block.Block;

public class GrimossVineEndBlock extends AbstractModVineEnd {

    public static final MapCodec<GrimossVineEndBlock> CODEC = createCodec(GrimossVineEndBlock::new);

    public GrimossVineEndBlock(Settings settings) { super(settings); }

    @Override
    protected Block getStemBlock() { return ModBlocks.GRIMOSS_HANG; }

    @Override
    protected MapCodec<? extends AbstractPlantBlock> getCodec() { return CODEC; }
}
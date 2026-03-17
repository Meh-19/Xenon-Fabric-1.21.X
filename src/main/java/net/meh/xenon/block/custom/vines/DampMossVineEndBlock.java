package net.meh.xenon.block.custom.vines;

import com.mojang.serialization.MapCodec;
import net.meh.xenon.block.ModBlocks;
import net.minecraft.block.AbstractPlantBlock;
import net.minecraft.block.Block;

public class DampMossVineEndBlock extends AbstractModVineEnd {

    public static final MapCodec<DampMossVineEndBlock> CODEC = createCodec(DampMossVineEndBlock::new);

    public DampMossVineEndBlock(Settings settings) { super(settings); }

    @Override
    protected Block getStemBlock() { return ModBlocks.DAMP_MOSS_HANG; }

    @Override
    protected MapCodec<? extends AbstractPlantBlock> getCodec() { return CODEC; }
}
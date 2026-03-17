package net.meh.xenon.block.custom.vines;

import com.mojang.serialization.MapCodec;
import net.meh.xenon.block.ModBlocks;
import net.minecraft.block.AbstractPlantStemBlock;
import net.minecraft.block.Block;

public class SculkVinesBlock extends AbstractModVineStem {

    public static final MapCodec<SculkVinesBlock> CODEC = createCodec(SculkVinesBlock::new);

    public SculkVinesBlock(Settings settings) { super(settings); }

    @Override
    protected Block getEndBlock() { return ModBlocks.SCULK_VINES_END; }

    @Override
    protected MapCodec<? extends AbstractPlantStemBlock> getCodec() { return CODEC; }
}
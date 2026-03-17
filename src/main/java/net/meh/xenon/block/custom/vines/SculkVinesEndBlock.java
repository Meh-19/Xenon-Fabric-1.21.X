package net.meh.xenon.block.custom.vines;

import com.mojang.serialization.MapCodec;
import net.meh.xenon.block.ModBlocks;
import net.minecraft.block.AbstractPlantBlock;
import net.minecraft.block.Block;

public class SculkVinesEndBlock extends AbstractModVineEnd {

    public static final MapCodec<SculkVinesEndBlock> CODEC = createCodec(SculkVinesEndBlock::new);

    public SculkVinesEndBlock(Settings settings) { super(settings); }

    @Override
    protected Block getStemBlock() { return ModBlocks.SCULK_VINES; }

    @Override
    protected MapCodec<? extends AbstractPlantBlock> getCodec() { return CODEC; }
}
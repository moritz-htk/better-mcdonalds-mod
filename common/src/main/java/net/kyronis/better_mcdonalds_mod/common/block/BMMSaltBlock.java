package net.kyronis.better_mcdonalds_mod.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class BMMSaltBlock extends FallingBlock {
    public BMMSaltBlock(Properties properties) {
        super(properties.mapColor(MapColor.DYE_TO_DEFAULT_COLOR.white()).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(BlockSoundSets.SAND));
    }

    @Override
    public int getDustColor(BlockState state, BlockGetter level, BlockPos pos) {
        return 0;
    }
}
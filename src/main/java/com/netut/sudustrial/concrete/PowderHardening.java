package com.netut.sudustrial.concrete;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

/* Общее для всех форм порошка: когда он должен стать бетоном. */
final class PowderHardening {
    private PowderHardening() {}

    static boolean touchesWater(BlockGetter level, BlockPos pos, BlockState state) {
        if (state.hasProperty(BlockStateProperties.WATERLOGGED) && state.getValue(BlockStateProperties.WATERLOGGED)) {
            return true;
        }

        for (Direction direction : Direction.values()) {
            if (direction != Direction.DOWN) {
                FluidState fluidState = level.getFluidState(pos.relative(direction));
                if (fluidState.is(Fluids.WATER) || fluidState.is(Fluids.FLOWING_WATER)) {
                    return true;
                }
            }
        }
        return false;
    }
}

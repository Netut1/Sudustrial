package com.netut.sudustrial.concrete;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.jspecify.annotations.NonNull;

public class ConcretePowderStairBlock extends StairBlock implements PowderShape {
    private final Block concreteStairs;

    public ConcretePowderStairBlock(Block concreteStairs, BlockState baseState, Properties properties) {
        super(baseState, properties);
        this.concreteStairs = concreteStairs;
    }

    @Override
    public @NonNull BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockGetter level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = super.getStateForPlacement(context);

        if (state != null && PowderHardening.touchesWater(level, pos, state)) {
            return hardened(state);
        }

        return state;
    }

    @Override
    protected @NonNull BlockState updateShape(@NonNull BlockState state, @NonNull LevelReader level, @NonNull ScheduledTickAccess ticks, @NonNull BlockPos pos, @NonNull Direction directionToNeighbour, @NonNull BlockPos neighbourPos, @NonNull BlockState neighbourState, @NonNull RandomSource random) {
        if (PowderHardening.touchesWater(level, pos, state)) {
            return hardened(state);
        }
        ticks.scheduleTick(pos, this, FALL_DELAY);
        return super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
    }

    @Override
    protected void onPlace(@NonNull BlockState state, @NonNull Level level, @NonNull BlockPos pos,
                           @NonNull BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        level.scheduleTick(pos, this, FALL_DELAY);
    }

    @Override
    protected void tick(@NonNull BlockState state, @NonNull ServerLevel level, @NonNull BlockPos pos,
                        @NonNull RandomSource random) {
        PowderShape.tryFall(level, pos, state);
    }

    // Вода из ведра: порошок затвердевает сразу, а не после обновления соседа
    @Override
    public boolean placeLiquid(@NonNull LevelAccessor level, @NonNull BlockPos pos, @NonNull BlockState state,
                               @NonNull FluidState fluidState) {
        if (!super.placeLiquid(level, pos, state, fluidState)) {
            return false;
        }
        if (!level.isClientSide()) {
            level.setBlock(pos, hardened(state).setValue(WATERLOGGED, true), Block.UPDATE_ALL);
        }
        return true;
    }

    // Та же форма из бетона: положение и водонаполненность сохраняются
    @Override
    public @NonNull BlockState hardened(@NonNull BlockState state) {
        return this.concreteStairs.defaultBlockState()
                .setValue(FACING, state.getValue(FACING))
                .setValue(HALF, state.getValue(HALF))
                .setValue(SHAPE, state.getValue(SHAPE))
                .setValue(WATERLOGGED, state.getValue(WATERLOGGED));
    }
}

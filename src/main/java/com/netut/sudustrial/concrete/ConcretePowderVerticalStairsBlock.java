package com.netut.sudustrial.concrete;

import com.netut.sudustrial.decorative.block.standart.variant.DecorVerticalStairsBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

/* Вертикальные ступени из цементного порошка: при контакте с водой становится такой же из бетона. */
public class ConcretePowderVerticalStairsBlock extends DecorVerticalStairsBlock implements PowderShape {
    private final Block concrete;

    public ConcretePowderVerticalStairsBlock(Block concrete, Properties properties) {
        super(properties);
        this.concrete = concrete;
    }

    @Override
    public @Nullable BlockState getStateForPlacement(@NonNull BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);

        if (state != null && PowderHardening.touchesWater(context.getLevel(), context.getClickedPos(), state)) {
            return hardened(state);
        }
        return state;
    }

    @Override
    protected @NonNull BlockState updateShape(@NonNull BlockState state, @NonNull LevelReader level,
                                              @NonNull ScheduledTickAccess ticks, @NonNull BlockPos pos,
                                              @NonNull Direction directionToNeighbour, @NonNull BlockPos neighbourPos,
                                              @NonNull BlockState neighbourState, @NonNull RandomSource random) {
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
        return this.concrete.defaultBlockState()
                .setValue(CORNER, state.getValue(CORNER))
                .setValue(WATERLOGGED, state.getValue(WATERLOGGED));
    }
}

package com.netut.sudustrial.concrete;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Fallable;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.NonNull;

/*
 * Общее для форм из порошка: без опоры падают, от воды становятся бетоном.
 * onPlace, tick и updateShape объявлены в самих классах: интерфейс не может переопределять методы Block.
 */
interface PowderShape extends Fallable {
    int FALL_DELAY = 2; // задержка перед падением, как у ванильного песка

    /* Та же форма из бетона, с сохранением положения. */
    BlockState hardened(BlockState state);

    static void tryFall(ServerLevel level, BlockPos pos, BlockState state) {
        if (pos.getY() >= level.getMinY() && FallingBlock.isFree(level.getBlockState(pos.below()))) {
            FallingBlockEntity.fall(level, pos, state);
        }
    }

    // Упавший блок мог оказаться в воде
    @Override
    default void onLand(@NonNull Level level, @NonNull BlockPos pos, @NonNull BlockState state,
                        @NonNull BlockState replacedBlock, @NonNull FallingBlockEntity entity) {
        if (PowderHardening.touchesWater(level, pos, state)) {
            level.setBlock(pos, hardened(state), Block.UPDATE_ALL);
        }
    }
}

package com.netut.sudustrial.decorative.block.standart.rotation;

import java.util.EnumSet;
import java.util.Set;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

/*
 * Простой куб с направлением. Свойство одно (как у ПО-2): HORIZONTAL_FACING, 4 значения.
 * Какие повороты разрешены при установке, задаёт DecorProperties.rotations(...).
 * Блокстейт датагенератор делает для всех 4 значений, лишние просто никогда не появляются.
 */
public class DecorRotatedBlock extends Block {
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;

    private final Set<DecorRotation> allowed;

    public DecorRotatedBlock(Properties properties, Set<DecorRotation> allowed) {
        super(properties);
        if (allowed.isEmpty()) {
            throw new IllegalArgumentException("DecorRotatedBlock needs at least one rotation");
        }
        this.allowed = EnumSet.copyOf(allowed);

        // allowed используется только здесь и при установке, но НЕ в createBlockStateDefinition:
        // тот вызывается из конструктора Block, когда поля этого класса ещё не заданы.
        registerDefaultState(stateDefinition.any().setValue(FACING, this.allowed.iterator().next().facing()));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.@NonNull Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }

    /*
     * «Перед» блока (north на текстурах) смотрит туда же, куда смотрит игрок: стрелка указывает по ходу взгляда.
     * Чтобы перед смотрел НА игрока, как у ПО-2, добавить .getOpposite().
     */
    @Override
    public @Nullable BlockState getStateForPlacement(@NonNull BlockPlaceContext context) {
        Direction facing = context.getHorizontalDirection();
        return defaultBlockState().setValue(FACING, DecorRotation.pick(allowed, facing).facing());
    }

    // Поворот и отражение структур
    @Override
    protected @NonNull BlockState rotate(@NonNull BlockState state, @NonNull Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected @NonNull BlockState mirror(@NonNull BlockState state, @NonNull Mirror mirror) {
        return state.setValue(FACING, mirror.mirror(state.getValue(FACING)));
    }
}

package com.netut.sudustrial.decorative.block.standart.wallpaper;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

/*
 * Блок с плинтусом. Плинтус появляется сам, когда блок стоит на целом непрозрачном блоке
 * (не на других обоях), и пропадает, когда опоры нет.
 */
public interface DecorBaseboard {
    BooleanProperty HAS_BASEBOARD = BooleanProperty.create("has_baseboard");

    static BlockState withBaseboard(BlockState state, BlockGetter level, BlockPos pos) {
        BlockState below = level.getBlockState(pos.below());
        return state.setValue(HAS_BASEBOARD, below.isSolidRender() && !(below.getBlock() instanceof DecorBaseboard));
    }
}

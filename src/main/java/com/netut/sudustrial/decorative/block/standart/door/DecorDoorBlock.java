package com.netut.sudustrial.decorative.block.standart.door;

import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;

/* Обычная дверь: свой класс нужен только ради открытого конструктора. */
public class DecorDoorBlock extends DoorBlock {
    public DecorDoorBlock(BlockSetType type, Properties properties) {
        super(type, properties);
    }
}

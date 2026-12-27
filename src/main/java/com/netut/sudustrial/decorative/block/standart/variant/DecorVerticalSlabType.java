package com.netut.sudustrial.decorative.block.standart.variant;

import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.Nullable;

public enum DecorVerticalSlabType implements StringRepresentable {
    NORTH("north", Direction.NORTH),
    EAST("east", Direction.EAST),
    SOUTH("south", Direction.SOUTH),
    WEST("west", Direction.WEST),
    DOUBLE("double", null);

    private final String name;
    private final @Nullable Direction direction;

    DecorVerticalSlabType(String name, @Nullable Direction direction) {
        this.name = name;
        this.direction = direction;
    }

    public @Nullable Direction direction() {
        return direction;
    }

    public int quarterTurns() {
        if (this == DOUBLE) {
            throw new IllegalStateException("DOUBLE has no rotation");
        }
        return ordinal();
    }

    public static DecorVerticalSlabType of(Direction direction) {
        for (DecorVerticalSlabType type : values()) {
            if (type.direction == direction) {
                return type;
            }
        }
        throw new IllegalArgumentException("Not a horizontal direction: " + direction);
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}

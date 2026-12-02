package com.netut.sudustrial.decorative.standart.variant;

import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;

public enum DecorVerticalStairsCorner implements StringRepresentable {
    NORTH_EAST("north_east"),
    SOUTH_EAST("south_east"),
    SOUTH_WEST("south_west"),
    NORTH_WEST("north_west");

    private final String name;

    DecorVerticalStairsCorner(String name) {
        this.name = name;
    }

    public int quarterTurns() {
        return ordinal();
    }

    public static DecorVerticalStairsCorner of(Direction a, Direction b) {
        boolean north = a == Direction.NORTH || b == Direction.NORTH;
        boolean south = a == Direction.SOUTH || b == Direction.SOUTH;
        boolean east = a == Direction.EAST || b == Direction.EAST;
        boolean west = a == Direction.WEST || b == Direction.WEST;

        if (north && east) return NORTH_EAST;
        if (south && east) return SOUTH_EAST;
        if (south && west) return SOUTH_WEST;
        if (north && west) return NORTH_WEST;
        throw new IllegalArgumentException("Need one north/south and one east/west direction: " + a + ", " + b);
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}

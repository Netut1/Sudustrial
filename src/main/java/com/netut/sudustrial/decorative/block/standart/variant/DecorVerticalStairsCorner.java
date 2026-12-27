package com.netut.sudustrial.decorative.block.standart.variant;

import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import org.jspecify.annotations.NonNull;

public enum DecorVerticalStairsCorner implements StringRepresentable {
    NORTH_EAST("north_east", Direction.NORTH, Direction.EAST),
    SOUTH_EAST("south_east", Direction.SOUTH, Direction.EAST),
    SOUTH_WEST("south_west", Direction.SOUTH, Direction.WEST),
    NORTH_WEST("north_west", Direction.NORTH, Direction.WEST);

    private final String name;
    private final Direction first;
    private final Direction second;

    DecorVerticalStairsCorner(String name, Direction first, Direction second) {
        this.name = name;
        this.first = first;
        this.second = second;
    }

    public DecorVerticalStairsCorner rotate(Rotation rotation) {
        return of(rotation.rotate(first), rotation.rotate(second));
    }

    public DecorVerticalStairsCorner mirror(Mirror mirror) {
        return of(mirror.mirror(first), mirror.mirror(second));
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
    public @NonNull String getSerializedName() {
        return name;
    }
}

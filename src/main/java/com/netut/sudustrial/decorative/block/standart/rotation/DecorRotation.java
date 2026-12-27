package com.netut.sudustrial.decorative.block.standart.rotation;

import net.minecraft.core.Direction;

import java.util.Set;

/* Поворот вокруг вертикальной оси по часовой стрелке (как y: 0/90/180/270 в blockstate). */
public enum DecorRotation {
    R0(Direction.NORTH),
    R90(Direction.EAST),
    R180(Direction.SOUTH),
    R270(Direction.WEST);

    private final Direction facing;

    DecorRotation(Direction facing) {
        this.facing = facing;
    }

    public int degrees() {
        return ordinal() * 90;
    }

    public Direction facing() {
        return facing;
    }

    public DecorRotation opposite() {
        return values()[(ordinal() + 2) % 4];
    }

    public static DecorRotation of(Direction facing) {
        for (DecorRotation rotation : values()) {
            if (rotation.facing == facing) {
                return rotation;
            }
        }
        throw new IllegalArgumentException("Not a horizontal direction: " + facing);
    }

    /*
     * Ближайший к направлению игрока разрешённый поворот.
     * Если среди разрешённых нет пары противоположных (например, только 0° и 90°),
     * текстура считается симметричной на 180°: 180° приравнивается к 0°, 270° к 90°.
     */
    public static DecorRotation pick(Set<DecorRotation> allowed, Direction playerFacing) {
        int wanted = of(playerFacing).degrees();
        boolean fold = allowed.stream().noneMatch(rotation -> allowed.contains(rotation.opposite()));

        DecorRotation best = null;
        int bestDistance = Integer.MAX_VALUE;
        for (DecorRotation rotation : allowed) {
            int distance = Math.abs(rotation.degrees() - wanted) % 360;
            distance = Math.min(distance, 360 - distance);
            if (fold) {
                distance = Math.min(distance, 180 - distance);
            }
            if (distance < bestDistance) {
                best = rotation;
                bestDistance = distance;
            }
        }
        if (best == null) {
            throw new IllegalArgumentException("No allowed rotations");
        }
        return best;
    }
}

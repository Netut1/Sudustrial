package com.netut.sudustrial.decorative.block.standart.texture;

/*
 * Шесть граней. Имя без ':' = текстура мода textures/block/<имя>.png,
 * с ':' = как есть (например "minecraft:block/stone").
 * У блока с направлением грани заданы для поворота 0° (north = «перед»), при повороте они едут вместе с блоком.
 */
public record DecorFaces(String bottom, String top, String north, String east, String south, String west) {
    public static DecorFaces all(String texture) {
        return new DecorFaces(texture, texture, texture, texture, texture, texture);
    }

    public static DecorFaces column(String ends, String side) {
        return new DecorFaces(ends, ends, side, side, side, side);
    }

    public static DecorFaces onlyTop(String top, String side) {
        return new DecorFaces(side, top, side, side, side, side);
    }

    public static DecorFaces topBottomSide(String top, String bottom, String side) {
        return new DecorFaces(bottom, top, side, side, side, side);
    }

    public static DecorFaces of(String bottom, String top, String north, String east, String south, String west) {
        return new DecorFaces(bottom, top, north, east, south, west);
    }

    public boolean uniformSides() {
        return north.equals(east) && east.equals(south) && south.equals(west);
    }
}

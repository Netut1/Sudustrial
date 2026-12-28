package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;

// Плитка, мозаика, терраццо. Только плиты: обычные и вертикальные.
public enum TileDecorBlock implements DecorEntry {
    AQUAMARINE_TILES(tile()),
    BIG_DIORITE_TILES(tile()),
    BIG_GRANITE_TILES(tile()),
    BIG_GREEN_TILES(tile()),
    BIG_GREEN_TILES_CRACKED(tile().randomLooks(3)),
    BIG_SAND_TILES(tile()),
    BIG_TUFF_TILES(tile()),
    BLUE_MOSAIC_FLOOR(tile()),
    BRICK_TILES(tile()),
    BROWN_GLAZED_TILE(tile()),
    BROWN_MOSAIC_FLOOR(tile()),
    CALCITE_TILES(tile()),
    CRACKED_AQUAMARINE_TILES(tile()),
    CRACKED_BRICK_TILES(tile()),
    CRACKED_CALCITE_TILES(tile()),
    CRACKED_DARK_BRICK_TILES(tile()),
    CRACKED_DEEPSLATE_TILES(tile()),
    CRACKED_DRIPSTONE_TILES(tile()),
    CRACKED_GLAZED_AQUAMARINE_TILES(tile()),
    CRACKED_GLAZED_BRICK_TILES(tile()),
    CRACKED_GLAZED_LIGHT_BLUE_TILES(tile()),
    CRACKED_GLAZED_TEAL_TILES(tile()),
    CRACKED_GLAZED_WHITE_TILES(tile()),
    CRACKED_GREEN_WHITE_TILES(tile()),
    CRACKED_LIGHT_BLUE_TILES(tile()),
    CRACKED_LONG_BLUE_TILES(tile()),
    CRACKED_SAND_TILES(tile()),
    CRACKED_TEAL_TILES(tile()),
    CRACKED_TUFF_TILES(tile()),
    CRACKED_WHITE_TILES(tile()),
    CROSS_SAND_TILES(tile()),
    DARK_BRICK_TILES(tile()),
    DEEPSLATE_TILES(tile()),
    DIAGONAL_CALCITE_TILES(tile()),
    DIAGONAL_DEEPSLATE_TILES(tile()),
    DIRTY_AQUAMARINE_TILES(tile()),
    DIRTY_BRICK_TILES(tile()),
    DIRTY_DARK_BRICK_TILES(tile()),
    DRIPSTONE_TILES(tile()),
    GLAZED_AQUAMARINE_TILES(tile()),
    GLAZED_BRICK_TILES(tile()),
    GLAZED_LIGHT_BLUE_TILES(tile()),
    GLAZED_TEAL_TILES(tile()),
    GLAZED_WHITE_TILES(tile()),
    GREEN_WHITE_TILES(tile()),
    HERRINGBONE_SAND_TILES(tile()),
    LIGHT_BLUE_TILES(tile()),
    LONG_BLUE_TILES(tile()),
    MOSSY_AQUAMARINE_TILES(tile()),
    MOSSY_BRICK_TILES(tile()),
    MOSSY_CALCITE_TILES(tile()),
    MOSSY_DARK_BRICK_TILES(tile()),
    MOSSY_DEEPSLATE_TILES(tile()),
    MOSSY_DRIPSTONE_TILES(tile()),
    MOSSY_GREEN_WHITE_TILES(tile()),
    MOSSY_LIGHT_BLUE_TILES(tile()),
    MOSSY_SAND_TILES(tile()),
    MOSSY_TEAL_TILES(tile()),
    MOSSY_TUFF_TILES(tile()),
    MOSSY_WHITE_TILES(tile()),
    MUSTARD_SOVIET_TILE(tile()),
    SAND_TILES(tile()),
    SMALL_AQUAMARINE_TILES(tile()),
    SMALL_CRACKED_AQUAMARINE_TILES(tile()),
    SMALL_CRACKED_DEEPSLATE_TILES(tile()),
    SMALL_CRACKED_DIORITE_TILES(tile()),
    SMALL_CRACKED_GRANITE_TILES(tile()),
    SMALL_CRACKED_LIGHT_BLUE_TILES(tile()),
    SMALL_CRACKED_SAND_TILES(tile()),
    SMALL_CRACKED_TEAL_TILES(tile()),
    SMALL_CRACKED_WHITE_TILES(tile()),
    SMALL_CRACKED_YELLOW_TILES(tile()),
    SMALL_DEEPSLATE_TILES(tile()),
    SMALL_DIORITE_TILES(tile()),
    SMALL_GRANITE_TILES(tile()),
    SMALL_LIGHT_BLUE_TILES(tile()),
    SMALL_SAND_TILES(tile()),
    SMALL_TEAL_TILES(tile()),
    SMALL_WHITE_TILES(tile()),
    SMALL_YELLOW_TILES(tile()),
    TEAL_TILES(tile()),
    TERRAZZO_FLOOR(tile()),
    TUFF_TILES(tile()),
    VARIATED_LIGHT_BLUE_TILES(tile()),
    VARIATED_TEAL_TILES(tile()),
    VARIATED_WHITE_TILES(tile()),
    WHITE_TILES(tile());

    private final DecorProperties properties;

    TileDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    private static DecorProperties tile() {
        return DecorMaterial.STONE.props().allSlabs();
    }
}

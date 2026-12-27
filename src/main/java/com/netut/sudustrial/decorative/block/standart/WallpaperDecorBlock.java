package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;

// Обои: только вертикальные формы.
public enum WallpaperDecorBlock implements DecorEntry {
    BEIGE_FLORAL_WALLPAPER(wallpaper()),
    BEIGE_GREEN_WALLPAPER(wallpaper()),
    BEIGE_WALLPAPER(wallpaper()),
    BLUE_FLORAL_WALLPAPER(wallpaper()),
    BROWN_GREEN_WALLPAPER(wallpaper()),
    BROWN_WALLPAPER(wallpaper()),
    CREAM_GEOMETRIC_WALLPAPER(wallpaper()),
    DARK_BLUE_WALLPAPER(wallpaper()),
    DARK_BROWN_WALLPAPER(wallpaper()),
    DARK_GREEN_WALLPAPER(wallpaper()),
    GREEN_STRIPED_WALLPAPER(wallpaper()),
    GREEN_WALLPAPER(wallpaper()),
    LIGHT_BEIGE_WALLPAPER(wallpaper()),
    LIGHT_BLUE_WALLPAPER(wallpaper()),
    ORANGE_WALLPAPER(wallpaper()),
    PINK_GREEN_WALLPAPER(wallpaper()),
    RED_GREEN_WALLPAPER(wallpaper()),
    RED_ORNAMENT_WALLPAPER(wallpaper()),
    YELLOW_GREEN_WALLPAPER(wallpaper()),
    YELLOW_WALLPAPER(wallpaper())
    ;

    private final DecorProperties properties;

    WallpaperDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    private static DecorProperties wallpaper() {
        return DecorMaterial.WOOL.props().verticalSlab().verticalStairs();
    }
}

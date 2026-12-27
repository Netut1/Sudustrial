package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.block.standart.texture.DecorFaces;

// Линолеум: плиты и ступени.
public enum LinoleumDecorBlock implements DecorEntry {
    BEIGE_LINOLEUM(linoleum()),
    BLUE_LINOLEUM(linoleum()),
    BROWN_LINOLEUM(linoleum()),
    BROWN_LINOLEUM_TILES(linoleum().faces(DecorFaces.topBottomSide("brown_linoleum_tiles", "brown_linoleum_tiles", "brown_linoleum_tiles_side"))),
    CROSS_BROWN_LINOLEUM(linoleum()),
    CROSS_ORANGE_LINOLEUM(linoleum()),
    CYAN_LINOLEUM(linoleum()),
    GRAY_LINOLEUM(linoleum()),
    GREEN_LINOLEUM(linoleum()),
    ORANGE_LINOLEUM(linoleum()),
    RED_LINOLEUM(linoleum()),
    YELLOW_RED_LINOLEUM(linoleum())
    ;

    private final DecorProperties properties;

    LinoleumDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    private static DecorProperties linoleum() {
        return DecorMaterial.WOOL.props().stairs().slab();
    }
}

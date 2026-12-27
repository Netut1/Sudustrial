package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;

// Горные породы и кирпич из них. Все формы.
public enum StoneDecorBlock implements DecorEntry {
    BLACK_GRANITE(stone()),
    BLACK_GRANITE_BRICKS(stone()),
    BLUESCHIST(stone()),
    BLUESCHIST_BRICKS(stone()),
    CHERT(stone()),
    DACITE(stone()),
    DACITE_BRICKS(stone()),
    DOLOMITE(stone()),
    GNEISS(stone()),
    GNEISS_BRICKS(stone()),
    GREENSCHIST(stone()),
    GREENSCHIST_BRICKS(stone()),
    KOMATIITE(stone()),
    KOMATIITE_BRICKS(stone()),
    MARBLE(stone()),
    MARBLE_BRICKS(stone()),
    MIGMATITE(stone()),
    MIGMATITE_BRICKS(stone()),
    QUARZITE(stone()),
    QUARZITE_BRICKS(stone()),
    RED_GRANITE(stone()),
    RED_GRANITE_BRICKS(stone()),
    RHYOLITE(stone()),
    RHYOLITE_BRICKS(stone()),
    SOAPSTONE(stone()),
    SOAPSTONE_BRICKS(stone());

    private final DecorProperties properties;

    StoneDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    private static DecorProperties stone() {
        return DecorMaterial.STONE.props().allVariants();
    }
}

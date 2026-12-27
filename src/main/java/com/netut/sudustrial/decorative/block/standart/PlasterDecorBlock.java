package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;

// Штукатурка и побелка. Все формы.
public enum PlasterDecorBlock implements DecorEntry {
    BEIGE_PLASTER(plaster()),
    CRACKED_WHITEWASH(plaster()),
    GREY_PLASTER(plaster()),
    VERY_CRACKED_WHITEWASH(plaster()),
    WHITE_PLASTER(plaster()),
    WHITEWASH(plaster())
    ;

    private final DecorProperties properties;

    PlasterDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    private static DecorProperties plaster() {
        return DecorMaterial.CONCRETE.props().allVariants();
    }
}

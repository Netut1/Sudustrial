package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;

// Металл: все формы. Полосы: ступени и вертикальные формы.
public enum IndustrialDecorBlock implements DecorEntry {
    BLUE_WARNING(warning()),
    CYAN_WARNING(warning()),
    GARAGE_METAL(metal()),
    GRAY_WARNING(warning()),
    GREEN_WARNING(warning()),
    INDUSTRIAL_WARNING(warning()),
    LIGHT_BLUE_WARNING(warning()),
    LIME_WARNING(warning()),
    MAGENTA_WARNING(warning()),
    METAL_PLATING(metal()),
    ORANGE_WARNING(warning()),
    PURPLE_WARNING(warning()),
    RED_WARNING(warning()),
    RUSTY_METAL(metal()),
    YELLOW_WARNING(warning())
    ;

    private final DecorProperties properties;

    IndustrialDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    private static DecorProperties metal() {
        return DecorMaterial.METAL.props().allVariants();
    }

    private static DecorProperties warning() {
        return DecorMaterial.CONCRETE.props().stairs().verticalSlab().verticalStairs();
    }
}

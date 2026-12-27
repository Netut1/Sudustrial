package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;

// Состаренный бетон и стены НИИ. Все формы.
public enum WornConcreteDecorBlock implements DecorEntry {
    CONCRETE(concrete()),
    CONCRETE_PANEL(concrete()),
    CONCRETE_TILES(concrete()),
    CRACKED_CONCRETE(concrete()),
    CRACKED_CONCRETE_TILES(concrete()),
    CRACKED_NII_WALL_1(concrete()),
    CRACKED_WEATHERED_BEIGE_CONCRETE(concrete()),
    CRACKED_WEATHERED_BLUE_CONCRETE(concrete()),
    CRACKED_WEATHERED_DARK_GREEN_CONCRETE(concrete()),
    CRACKED_WEATHERED_GREEN_CONCRETE(concrete()),
    CRACKED_WEATHERED_ORANGE_CONCRETE(concrete()),
    CRACKED_WEATHERED_RED_CONCRETE(concrete()),
    CRACKED_WEATHERED_WHITE_CONCRETE(concrete()),
    CRACKED_WEATHERED_YELLOW_CONCRETE(concrete()),
    DIVIDED_CONCRETE(concrete()),
    MOSSY_CONCRETE_TILES(concrete()),
    NII_FLOOR(concrete()),
    NII_WALL_1(concrete()),
    NII_WALL_2(concrete()),
    NII_WALL_3(concrete()),
    RIBBED_CONCRETE_PANEL(concrete()),
    SEPARATED_CONCRETE_CROSS(concrete()),
    WEATHERED_BEIGE_CONCRETE(concrete()),
    WEATHERED_BLUE_CONCRETE(concrete()),
    WEATHERED_DARK_GREEN_CONCRETE(concrete()),
    WEATHERED_GREEN_CONCRETE(concrete()),
    WEATHERED_ORANGE_CONCRETE(concrete()),
    WEATHERED_RED_CONCRETE(concrete()),
    WEATHERED_WHITE_CONCRETE(concrete()),
    WEATHERED_YELLOW_CONCRETE(concrete())
    ;

    private final DecorProperties properties;

    WornConcreteDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    private static DecorProperties concrete() {
        return DecorMaterial.CONCRETE.props().allVariants();
    }
}

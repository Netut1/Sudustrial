package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import com.netut.sudustrial.decorative.item.standart.MaterialItem;
import com.netut.sudustrial.register.item.decorative.RegisterDecorItems;

import static com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks.block;

// Горные породы и кирпич из них. Все формы.
public enum StoneDecorBlock implements DecorEntry {
    BLACK_GRANITE(from(MaterialItem.BLACK_GRANITE_POWDER)),
    BLACK_GRANITE_BRICKS(cutFrom(BLACK_GRANITE)),
    BLUESCHIST(from(MaterialItem.BLUESCHIST_POWDER)),
    BLUESCHIST_BRICKS(cutFrom(BLUESCHIST)),
    CHERT(from(MaterialItem.CHERT_POWDER)),
    DACITE(from(MaterialItem.DACITE_POWDER)),
    DACITE_BRICKS(cutFrom(DACITE)),
    DOLOMITE(from(MaterialItem.DOLOMITE_POWDER)),
    GNEISS(from(MaterialItem.GNEISS_POWDER)),
    GNEISS_BRICKS(cutFrom(GNEISS)),
    GREENSCHIST(from(MaterialItem.GREENSCHIST_POWDER)),
    GREENSCHIST_BRICKS(cutFrom(GREENSCHIST)),
    KOMATIITE(from(MaterialItem.KOMATIITE_POWDER)),
    KOMATIITE_BRICKS(cutFrom(KOMATIITE)),
    MARBLE(from(MaterialItem.MARBLE_POWDER)),
    MARBLE_BRICKS(cutFrom(MARBLE)),
    MIGMATITE(from(MaterialItem.MIGMATITE_POWDER)),
    MIGMATITE_BRICKS(cutFrom(MIGMATITE)),
    QUARZITE(from(MaterialItem.QUARZITE_POWDER)),
    QUARZITE_BRICKS(cutFrom(QUARZITE)),
    RED_GRANITE(from(MaterialItem.RED_GRANITE_POWDER)),
    RED_GRANITE_BRICKS(cutFrom(RED_GRANITE)),
    RHYOLITE(from(MaterialItem.RHYOLITE_POWDER)),
    RHYOLITE_BRICKS(cutFrom(RHYOLITE)),
    SOAPSTONE(from(MaterialItem.SOAPSTONE_POWDER)),
    SOAPSTONE_BRICKS(cutFrom(SOAPSTONE));

    private final DecorProperties properties;

    StoneDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    // Порода: 2×2 из своего порошка
    private static DecorProperties from(MaterialItem powder) {
        return stone().recipe(() -> DecorRecipe.square(RegisterDecorItems.get(powder)));
    }

    // Кирпич из породы: камнерез
    private static DecorProperties cutFrom(StoneDecorBlock rock) {
        return stone().recipe(() -> DecorRecipe.stonecutting(block(rock), 1));
    }

    private static DecorProperties stone() {
        return DecorMaterial.STONE.props().allVariants();
    }
}

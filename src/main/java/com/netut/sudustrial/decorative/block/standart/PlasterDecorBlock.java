package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import net.minecraft.world.level.block.Block;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;
import static com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks.block;

// Штукатурка и побелка. Все формы.
public enum PlasterDecorBlock implements DecorEntry {
    BEIGE_PLASTER(plaster()
            .recipe(() -> DecorRecipe.ring(own("WHITE_PLASTER"), Items.DYE.yellow()))),
    CRACKED_WHITEWASH(plaster().crackedFrom(() -> own("WHITEWASH"))),
    GREY_PLASTER(plaster()
            .recipe(() -> DecorRecipe.ring(own("WHITE_PLASTER"), Items.DYE.gray()))),
    VERY_CRACKED_WHITEWASH(plaster().crackedFrom(() -> own("CRACKED_WHITEWASH"))),
    WHITE_PLASTER(plaster()
            .recipe(() -> DecorRecipe.shapeless(2, Blocks.CALCITE, Blocks.SAND, Items.CLAY_BALL))),
    WHITEWASH(plaster().recipe(() -> DecorRecipe.shapeless(1, Blocks.CALCITE, Items.DYE.white())));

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

    // Блок из этого же перечисления по имени: напрямую Java не даёт сослаться на константу, объявленную ниже
    private static Block own(String name) {
        return block(valueOf(name));
    }
}

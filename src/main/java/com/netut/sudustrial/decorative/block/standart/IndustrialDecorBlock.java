package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import net.minecraft.world.level.block.Block;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;
import static com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks.block;

// Металл: все формы. Полосы: ступени и вертикальные формы.
public enum IndustrialDecorBlock implements DecorEntry {
    BLUE_WARNING(warning()
            .recipe(() -> DecorRecipe.ring(own("INDUSTRIAL_WARNING"), Items.DYE.blue()))),
    CYAN_WARNING(warning()
            .recipe(() -> DecorRecipe.ring(own("INDUSTRIAL_WARNING"), Items.DYE.cyan()))),
    GARAGE_METAL(metal().cutFrom(() -> Blocks.IRON_BLOCK, 4)),
    GRAY_WARNING(warning()
            .recipe(() -> DecorRecipe.ring(own("INDUSTRIAL_WARNING"), Items.DYE.gray()))),
    GREEN_WARNING(warning()
            .recipe(() -> DecorRecipe.ring(own("INDUSTRIAL_WARNING"), Items.DYE.green()))),
    INDUSTRIAL_WARNING(warning()
            .recipe(() -> DecorRecipe.shapeless(2, Items.IRON_INGOT, Items.DYE.yellow(), Items.DYE.black()))),
    LIGHT_BLUE_WARNING(warning()
            .recipe(() -> DecorRecipe.ring(own("INDUSTRIAL_WARNING"), Items.DYE.lightBlue()))),
    LIME_WARNING(warning()
            .recipe(() -> DecorRecipe.ring(own("INDUSTRIAL_WARNING"), Items.DYE.lime()))),
    MAGENTA_WARNING(warning()
            .recipe(() -> DecorRecipe.ring(own("INDUSTRIAL_WARNING"), Items.DYE.magenta()))),
    METAL_PLATING(metal().cutFrom(() -> Blocks.IRON_BLOCK, 4)),
    ORANGE_WARNING(warning()
            .recipe(() -> DecorRecipe.ring(own("INDUSTRIAL_WARNING"), Items.DYE.orange()))),
    PURPLE_WARNING(warning()
            .recipe(() -> DecorRecipe.ring(own("INDUSTRIAL_WARNING"), Items.DYE.purple()))),
    RED_WARNING(warning()
            .recipe(() -> DecorRecipe.ring(own("INDUSTRIAL_WARNING"), Items.DYE.red()))),
    RUSTY_METAL(metal()
            .recipe(() -> DecorRecipe.shapeless(1, own("METAL_PLATING"), Items.DYE.brown()))),
    YELLOW_WARNING(warning()
            .recipe(() -> DecorRecipe.ring(own("INDUSTRIAL_WARNING"), Items.DYE.yellow())));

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

    // Блок из этого же перечисления по имени: напрямую Java не даёт сослаться на константу, объявленную ниже
    private static Block own(String name) {
        return block(valueOf(name));
    }
}

package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import net.minecraft.world.level.block.Block;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.DyeColor;
import static com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks.block;
import static com.netut.sudustrial.action.GetVanillaColorfulBlocks.getVanillaConcrete;

// Состаренный бетон и стены НИИ. Все формы.
public enum WornConcreteDecorBlock implements DecorEntry {
    CONCRETE(concrete().cutFrom(() -> getVanillaConcrete(DyeColor.LIGHT_GRAY))),
    CONCRETE_PANEL(concrete().cutFrom(() -> own("CONCRETE"))),
    CONCRETE_TILES(concrete().cutFrom(() -> own("CONCRETE"))),
    CRACKED_CONCRETE(concrete().crackedFrom(() -> own("CONCRETE"))),
    CRACKED_CONCRETE_TILES(concrete()
            .crackedFrom(() -> own("CONCRETE_TILES"))),
    CRACKED_NII_WALL_1(concrete().crackedFrom(() -> own("NII_WALL_1"))),
    CRACKED_WEATHERED_BEIGE_CONCRETE(concrete()
            .crackedFrom(() -> own("WEATHERED_BEIGE_CONCRETE"))),
    CRACKED_WEATHERED_BLUE_CONCRETE(concrete()
            .crackedFrom(() -> own("WEATHERED_BLUE_CONCRETE"))),
    CRACKED_WEATHERED_DARK_GREEN_CONCRETE(concrete()
            .crackedFrom(() -> own("WEATHERED_DARK_GREEN_CONCRETE"))),
    CRACKED_WEATHERED_GREEN_CONCRETE(concrete()
            .crackedFrom(() -> own("WEATHERED_GREEN_CONCRETE"))),
    CRACKED_WEATHERED_ORANGE_CONCRETE(concrete()
            .crackedFrom(() -> own("WEATHERED_ORANGE_CONCRETE"))),
    CRACKED_WEATHERED_RED_CONCRETE(concrete()
            .crackedFrom(() -> own("WEATHERED_RED_CONCRETE"))),
    CRACKED_WEATHERED_WHITE_CONCRETE(concrete()
            .crackedFrom(() -> own("WEATHERED_WHITE_CONCRETE"))),
    CRACKED_WEATHERED_YELLOW_CONCRETE(concrete()
            .crackedFrom(() -> own("WEATHERED_YELLOW_CONCRETE"))),
    DIVIDED_CONCRETE(concrete()
            .pillar("divided_concrete_vertical")
            .cutFrom(() -> own("CONCRETE"))),
    MOSSY_CONCRETE_TILES(concrete().mossyFrom(() -> own("CONCRETE_TILES"))),
    NII_FLOOR(concrete().recipe(() -> DecorRecipe.shapeless(2, Blocks.GRAVEL, Blocks.GRANITE))),
    NII_WALL_1(concrete()
            .recipe(() -> DecorRecipe.ring(own("CONCRETE"), Items.DYE.white()))),
    NII_WALL_2(concrete().cutFrom(() -> own("CONCRETE"))),
    NII_WALL_3(concrete().cutFrom(() -> own("CONCRETE"))),
    RIBBED_CONCRETE_PANEL(concrete().cutFrom(() -> own("CONCRETE"))),
    SEPARATED_CONCRETE_CROSS(concrete().cutFrom(() -> own("CONCRETE"))),
    WEATHERED_BEIGE_CONCRETE(concrete()
            .recipe(() -> DecorRecipe.shapeless(2,
                    getVanillaConcrete(DyeColor.LIGHT_GRAY), Blocks.GRAVEL))),
    WEATHERED_BLUE_CONCRETE(concrete()
            .recipe(() -> DecorRecipe.shapeless(2,
                    getVanillaConcrete(DyeColor.BLUE), Blocks.GRAVEL))),
    WEATHERED_DARK_GREEN_CONCRETE(concrete()
            .recipe(() -> DecorRecipe.shapeless(2,
                    getVanillaConcrete(DyeColor.GREEN), Blocks.GRAVEL))),
    WEATHERED_GREEN_CONCRETE(concrete()
            .recipe(() -> DecorRecipe.shapeless(2,
                    getVanillaConcrete(DyeColor.LIME), Blocks.GRAVEL))),
    WEATHERED_ORANGE_CONCRETE(concrete()
            .recipe(() -> DecorRecipe.shapeless(2,
                    getVanillaConcrete(DyeColor.ORANGE), Blocks.GRAVEL))),
    WEATHERED_RED_CONCRETE(concrete()
            .recipe(() -> DecorRecipe.shapeless(2,
                    getVanillaConcrete(DyeColor.RED), Blocks.GRAVEL))),
    WEATHERED_WHITE_CONCRETE(concrete()
            .recipe(() -> DecorRecipe.shapeless(2,
                    getVanillaConcrete(DyeColor.WHITE), Blocks.GRAVEL))),
    WEATHERED_YELLOW_CONCRETE(concrete()
            .recipe(() -> DecorRecipe.shapeless(2,
                    getVanillaConcrete(DyeColor.YELLOW), Blocks.GRAVEL)));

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

    // Блок из этого же перечисления по имени: напрямую Java не даёт сослаться на константу, объявленную ниже
    private static Block own(String name) {
        return block(valueOf(name));
    }
}

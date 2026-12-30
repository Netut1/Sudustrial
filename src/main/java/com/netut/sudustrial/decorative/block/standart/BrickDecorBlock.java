package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import net.minecraft.world.level.block.Block;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import com.netut.sudustrial.decorative.item.standart.MaterialItem;
import com.netut.sudustrial.register.item.decorative.RegisterDecorItems;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import static com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks.block;

// Кирпич и брусчатка. Все формы.
public enum BrickDecorBlock implements DecorEntry {

    RED_SOVIET_BRICKS(DecorMaterial.BRICKS.props().allVariants()
            .recipe(() -> DecorRecipe.shapeless(1, Blocks.BRICKS, Items.DYE.red()))),
    AGED_RED_BRICKS(DecorMaterial.BRICKS.props().allVariants()
            .recipe(() -> DecorRecipe.stonecutting(block(RED_SOVIET_BRICKS), 1))),

    BIG_SAND_BRICKS(brick().cutFrom(() -> Blocks.SANDSTONE)),
    BLUE_BRICKS(from(MaterialItem.BLUE_BRICK)),
    CRACKED_BLUE_BRICKS(brick().randomLooks(3).crackedFrom(() -> own("BLUE_BRICKS"))),
    CRACKED_DIORITE_BRICKS(brick().crackedFrom(() -> own("DIORITE_BRICKS"))),
    CRACKED_GREEN_BRICKS_MIXED(brick().crackedFrom(() -> own("GREEN_BRICKS_MIXED"))),
    CRACKED_LIGHT_BLUE_BRICKS(brick().randomLooks(3)
            .crackedFrom(() -> own("LIGHT_BLUE_BRICKS"))),
    CRACKED_PALE_YELLOW_BRICKS(brick().crackedFrom(() -> own("PALE_YELLOW_BRICKS"))),
    CRACKED_RED_BRICKS(brick().crackedFrom(() -> own("RED_SOVIET_BRICKS"))),
    CRACKED_SAND_BRICKS(brick().crackedFrom(() -> own("SAND_BRICKS"))),
    CRACKED_TUFF_BRICKS(brick().crackedFrom(() -> own("TUFF_BRICKS"))),
    CREAM_SILICATE_BRICKS(from(MaterialItem.CREAM_SILICATE_BRICK)),
    DARK_BRICKS(from(MaterialItem.DARK_BRICK)),
    DIORITE_BRICKS(brick().cutFrom(() -> Blocks.DIORITE)),
    DRIPSTONE_BRICKS(brick().cutFrom(() -> Blocks.DRIPSTONE_BLOCK)),
    GREEN_BRICKS(from(MaterialItem.GREEN_BRICK)),
    GREEN_BRICKS_MIXED(brick().cutFrom(() -> own("GREEN_BRICKS"))),
    LIGHT_BLUE_BRICKS(from(MaterialItem.LIGHT_BLUE_BRICK)),
    MOSSY_BLUE_BRICKS(brick().mossyFrom(() -> own("BLUE_BRICKS"))),
    MOSSY_DIORITE_BRICKS(brick().mossyFrom(() -> own("DIORITE_BRICKS"))),
    MOSSY_GREEN_BRICKS(brick().mossyFrom(() -> own("GREEN_BRICKS"))),
    MOSSY_GREEN_BRICKS_MIXED(brick().mossyFrom(() -> own("GREEN_BRICKS_MIXED"))),
    MOSSY_LIGHT_BLUE_BRICKS(brick().mossyFrom(() -> own("LIGHT_BLUE_BRICKS"))),
    MOSSY_PALE_YELLOW_BRICKS(brick().mossyFrom(() -> own("PALE_YELLOW_BRICKS"))),
    MOSSY_RED_BRICKS(brick().mossyFrom(() -> own("RED_SOVIET_BRICKS"))),
    MOSSY_SAND_BRICKS(brick().mossyFrom(() -> own("SAND_BRICKS"))),
    MOSSY_TUFF_BRICKS(brick().mossyFrom(() -> own("TUFF_BRICKS"))),
    OCHRE_BRICKS(from(MaterialItem.OCHRE_BRICK)),
    PALE_YELLOW_BRICKS(from(MaterialItem.PALE_YELLOW_BRICK)),
    PAVING_STONE(brick().cutFrom(() -> Blocks.COBBLESTONE)),
    SAND_BRICKS(brick().cutFrom(() -> Blocks.SANDSTONE)),
    TUFF_BRICKS(brick().cutFrom(() -> Blocks.TUFF)),
    WHITE_SOVIET_BRICKS(from(MaterialItem.WHITE_SILICATE_BRICK)),
    WHITEWASHED_BRICKS(brick()
            .recipe(() -> DecorRecipe.shapeless(1, own("RED_SOVIET_BRICKS"), Blocks.CALCITE)));

    private final DecorProperties properties;

    BrickDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    // Главный блок цвета: 2×2 из цветных кирпичиков
    private static DecorProperties from(MaterialItem item) {
        return brick().recipe(() -> DecorRecipe.square(RegisterDecorItems.get(item)));
    }

    private static DecorProperties brick() {
        return DecorMaterial.BRICKS.props().allVariants();
    }

    // Блок из этого же перечисления по имени: напрямую Java не даёт сослаться на константу, объявленную ниже
    private static Block own(String name) {
        return block(valueOf(name));
    }
}

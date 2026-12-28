package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import static com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks.block;

// Кирпич и брусчатка. Все формы.
public enum BrickDecorBlock implements DecorEntry {

    RED_SOVIET_BRICKS(DecorMaterial.BRICKS.props().allVariants()
            .recipe(() -> DecorRecipe.shapeless(1, Blocks.BRICKS, Items.DYE.red()))),
    AGED_RED_BRICKS(DecorMaterial.BRICKS.props().allVariants()
            .recipe(() -> DecorRecipe.stonecutting(block(RED_SOVIET_BRICKS), 1))),

    BIG_SAND_BRICKS(brick()),
    BLUE_BRICKS(brick()),
    CRACKED_BLUE_BRICKS(brick().randomLooks(3)),
    CRACKED_DIORITE_BRICKS(brick()),
    CRACKED_GREEN_BRICKS_MIXED(brick()),
    CRACKED_LIGHT_BLUE_BRICKS(brick().randomLooks(3)),
    CRACKED_PALE_YELLOW_BRICKS(brick()),
    CRACKED_RED_BRICKS(brick()),
    CRACKED_SAND_BRICKS(brick()),
    CRACKED_TUFF_BRICKS(brick()),
    CREAM_SILICATE_BRICKS(brick()),
    DARK_BRICKS(brick()),
    DIORITE_BRICKS(brick()),
    DRIPSTONE_BRICKS(brick()),
    GREEN_BRICKS(brick()),
    GREEN_BRICKS_MIXED(brick()),
    LIGHT_BLUE_BRICKS(brick()),
    MOSSY_BLUE_BRICKS(brick()),
    MOSSY_DIORITE_BRICKS(brick()),
    MOSSY_GREEN_BRICKS(brick()),
    MOSSY_GREEN_BRICKS_MIXED(brick()),
    MOSSY_LIGHT_BLUE_BRICKS(brick()),
    MOSSY_PALE_YELLOW_BRICKS(brick()),
    MOSSY_RED_BRICKS(brick()),
    MOSSY_SAND_BRICKS(brick()),
    MOSSY_TUFF_BRICKS(brick()),
    OCHRE_BRICKS(brick()),
    PALE_YELLOW_BRICKS(brick()),
    PAVING_STONE(brick()),
    SAND_BRICKS(brick()),
    TUFF_BRICKS(brick()),
    WHITE_SOVIET_BRICKS(brick()),
    WHITEWASHED_BRICKS(brick());

    private final DecorProperties properties;

    BrickDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    private static DecorProperties brick() {
        return DecorMaterial.BRICKS.props().allVariants();
    }
}

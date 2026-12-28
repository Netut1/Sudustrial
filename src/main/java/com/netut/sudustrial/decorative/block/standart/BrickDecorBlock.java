package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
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

    BIG_SAND_BRICKS(brick()),
    BLUE_BRICKS(from(MaterialItem.BLUE_BRICK)),
    CRACKED_BLUE_BRICKS(brick().randomLooks(3)),
    CRACKED_DIORITE_BRICKS(brick()),
    CRACKED_GREEN_BRICKS_MIXED(brick()),
    CRACKED_LIGHT_BLUE_BRICKS(brick().randomLooks(3)),
    CRACKED_PALE_YELLOW_BRICKS(brick()),
    CRACKED_RED_BRICKS(brick()),
    CRACKED_SAND_BRICKS(brick()),
    CRACKED_TUFF_BRICKS(brick()),
    CREAM_SILICATE_BRICKS(from(MaterialItem.CREAM_SILICATE_BRICK)),
    DARK_BRICKS(from(MaterialItem.DARK_BRICK)),
    DIORITE_BRICKS(brick()),
    DRIPSTONE_BRICKS(brick()),
    GREEN_BRICKS(from(MaterialItem.GREEN_BRICK)),
    GREEN_BRICKS_MIXED(brick()),
    LIGHT_BLUE_BRICKS(from(MaterialItem.LIGHT_BLUE_BRICK)),
    MOSSY_BLUE_BRICKS(brick()),
    MOSSY_DIORITE_BRICKS(brick()),
    MOSSY_GREEN_BRICKS(brick()),
    MOSSY_GREEN_BRICKS_MIXED(brick()),
    MOSSY_LIGHT_BLUE_BRICKS(brick()),
    MOSSY_PALE_YELLOW_BRICKS(brick()),
    MOSSY_RED_BRICKS(brick()),
    MOSSY_SAND_BRICKS(brick()),
    MOSSY_TUFF_BRICKS(brick()),
    OCHRE_BRICKS(from(MaterialItem.OCHRE_BRICK)),
    PALE_YELLOW_BRICKS(from(MaterialItem.PALE_YELLOW_BRICK)),
    PAVING_STONE(brick()),
    SAND_BRICKS(brick()),
    TUFF_BRICKS(brick()),
    WHITE_SOVIET_BRICKS(from(MaterialItem.WHITE_SILICATE_BRICK)),
    WHITEWASHED_BRICKS(brick());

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
}

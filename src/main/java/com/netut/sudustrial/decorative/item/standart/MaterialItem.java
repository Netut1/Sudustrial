package com.netut.sudustrial.decorative.item.standart;

import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import com.netut.sudustrial.decorative.item.ItemEntry;
import com.netut.sudustrial.decorative.item.ItemProps;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;

import static com.netut.sudustrial.decorative.item.ItemProps.item;
import static com.netut.sudustrial.register.item.decorative.RegisterDecorItems.get;

// Материалы: цветные кирпичики и порошки горных пород. Вкладка «Материалы».
public enum MaterialItem implements ItemEntry {

    // Цветные кирпичики: 8 кирпичей вокруг красителя
    BLUE_BRICK(dyedBrick(Items.DYE.blue())),
    LIGHT_BLUE_BRICK(dyedBrick(Items.DYE.lightBlue())),
    GREEN_BRICK(dyedBrick(Items.DYE.green())),
    OCHRE_BRICK(dyedBrick(Items.DYE.orange())),
    PALE_YELLOW_BRICK(dyedBrick(Items.DYE.yellow())),

    // Белый силикатный: песок и кальцит. Кремовый: силикатные вокруг жёлтого красителя
    WHITE_SILICATE_BRICK(brick().recipe(() -> DecorRecipe.shapeless(4, Blocks.SAND, Blocks.CALCITE))),
    CREAM_SILICATE_BRICK(brick().recipe(() -> ring(get(WHITE_SILICATE_BRICK), Items.DYE.yellow()))),

    // Тёмный: обычный кирпич ещё раз в печь
    DARK_BRICK(brick().recipe(() -> DecorRecipe.furnace(Items.BRICK, 0.3F))),

    // Порошки пород: два ингредиента дают 16, из 4 порошков получается блок
    BLACK_GRANITE_POWDER(powder(Blocks.GRANITE, Blocks.BLACKSTONE)),
    BLUESCHIST_POWDER(powder(Blocks.STONE, Items.LAPIS_LAZULI)),
    CHERT_POWDER(powder(Items.FLINT, Items.QUARTZ)),
    DACITE_POWDER(powder(Blocks.ANDESITE, Blocks.DIORITE)),
    DOLOMITE_POWDER(powder(Blocks.CALCITE, Blocks.STONE)),
    GNEISS_POWDER(powder(Blocks.GRANITE, Blocks.DIORITE)),
    GREENSCHIST_POWDER(powder(Blocks.STONE, Blocks.MOSS_BLOCK)),
    KOMATIITE_POWDER(powder(Blocks.BASALT, Blocks.SANDSTONE)),
    MARBLE_POWDER(powder(Blocks.CALCITE, Items.QUARTZ)),
    MIGMATITE_POWDER(powder(Blocks.GRANITE, Blocks.ANDESITE)),
    QUARZITE_POWDER(powder(Blocks.SANDSTONE, Items.QUARTZ)),
    RED_GRANITE_POWDER(powder(Blocks.GRANITE, Items.REDSTONE)),
    RHYOLITE_POWDER(powder(Blocks.TUFF, Items.QUARTZ)),
    SOAPSTONE_POWDER(powder(Blocks.CALCITE, Items.CLAY_BALL));

    private final ItemProps properties;

    MaterialItem(ItemProps properties) {
        this.properties = properties;
    }

    @Override
    public ItemProps properties() {
        return properties;
    }

    private static ItemProps brick() {
        return item().group("colored_brick_items");
    }

    private static ItemProps dyedBrick(ItemLike dye) {
        return brick().recipe(() -> ring(Items.BRICK, dye));
    }

    private static ItemProps powder(ItemLike first, ItemLike second) {
        return item().group("rock_powders")
                .recipe(() -> DecorRecipe.shapeless(16, first, second));
    }

    // 8 штук material вокруг dye = 8 штук результата
    private static DecorRecipe ring(ItemLike material, ItemLike dye) {
        return DecorRecipe.crafting(8,
                material, material, material,
                material, dye, material,
                material, material, material);
    }
}

package com.netut.sudustrial.decorative.item.standart;

import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import com.netut.sudustrial.decorative.item.ItemEntry;
import com.netut.sudustrial.decorative.item.ItemProps;
import com.netut.sudustrial.fox_girl.item.BerryJuiceItem;
import com.netut.sudustrial.tnt.item.NuclearAntidoteItem;
import net.minecraft.world.item.Items;

import static com.netut.sudustrial.decorative.item.ItemProps.item;

// Еда и зелья. Вкладка «Зелья и еда».
public enum FoodItem implements ItemEntry {
    // Рецепт антидота остаётся в NuclearAntidoteFeature: ему нужно зелье как ингредиент
    NUCLEAR_ANTIDOTE(item().food(0, 0.0F).alwaysEdible().behavior(NuclearAntidoteItem::new)),
    SWEET_BERRIES_JUICE(item().behavior(BerryJuiceItem::new).recipe(() -> DecorRecipe.furnace(Items.SWEET_BERRIES, 0.1F)));

    private final ItemProps properties;

    FoodItem(ItemProps properties) {
        this.properties = properties;
    }

    @Override
    public ItemProps properties() {
        return properties;
    }
}

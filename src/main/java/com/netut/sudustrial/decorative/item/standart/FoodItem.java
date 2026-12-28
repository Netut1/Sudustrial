package com.netut.sudustrial.decorative.item.standart;

import com.netut.sudustrial.decorative.item.ItemEntry;
import com.netut.sudustrial.decorative.item.ItemProps;
import com.netut.sudustrial.tnt.item.NuclearAntidoteItem;

import static com.netut.sudustrial.decorative.item.ItemProps.item;

// Еда и зелья. Вкладка «Зелья и еда».
public enum FoodItem implements ItemEntry {
    // Рецепт антидота остаётся в NuclearAntidoteFeature: ему нужно зелье как ингредиент
    NUCLEAR_ANTIDOTE(item().food(0, 0.0F).alwaysEdible().behavior(NuclearAntidoteItem::new));

    private final ItemProps properties;

    FoodItem(ItemProps properties) {
        this.properties = properties;
    }

    @Override
    public ItemProps properties() {
        return properties;
    }
}

package com.netut.sudustrial.decorative.item.standart;

import com.netut.sudustrial.decorative.item.ItemEntry;
import com.netut.sudustrial.decorative.item.ItemProps;

import static com.netut.sudustrial.decorative.item.ItemProps.item;

// Деньги. Пока только в креативе, задел на будущее. Вкладка «Вещи».
public enum MoneyItem implements ItemEntry {
    KOPEK_1(item()),
    KOPEK_3(item()),
    KOPEK_5(item()),
    KOPEK_10(item()),
    KOPEK_20(item()),
    KOPEK_50(item()),
    RUB_1(item()),
    RUB_3(item()),
    RUB_5(item()),
    RUB_10(item()),
    RUB_25(item()),
    RUB_50(item()),
    RUB_100(item()),
    RUB_200(item()),
    RUB_500(item()),
    RUB_1000(item()),
    RUB_5000(item());

    private final ItemProps properties;

    MoneyItem(ItemProps properties) {
        this.properties = properties;
    }

    @Override
    public ItemProps properties() {
        return properties;
    }
}

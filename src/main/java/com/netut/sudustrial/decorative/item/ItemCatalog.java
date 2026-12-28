package com.netut.sudustrial.decorative.item;

import com.netut.sudustrial.decorative.item.standart.FoodItem;
import com.netut.sudustrial.decorative.item.standart.MaterialItem;
import com.netut.sudustrial.decorative.item.standart.MoneyItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Список всех предметов комбайна. Новое перечисление добавляется сюда.
public final class ItemCatalog {
    private static final List<ItemEntry> ALL;

    static {
        List<ItemEntry> entries = new ArrayList<>();
        Collections.addAll(entries, FoodItem.values());
        Collections.addAll(entries, MaterialItem.values());
        Collections.addAll(entries, MoneyItem.values());
        ALL = Collections.unmodifiableList(entries);
    }

    private ItemCatalog() {
    }

    public static List<ItemEntry> all() {
        return ALL;
    }
}

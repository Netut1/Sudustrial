package com.netut.sudustrial.decorative.item;

import java.util.Locale;

// Общий интерфейс всех перечислений с предметами. ID предмета = имя константы в нижнем регистре.
public interface ItemEntry {
    String name();

    ItemProps properties();

    default String id() {
        return name().toLowerCase(Locale.ROOT);
    }
}

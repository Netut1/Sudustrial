package com.netut.sudustrial.fox_girl.entity;

import java.util.Locale;

// Расцветка лисы: рыжая из RED, зимняя из SNOW
public enum FoxGirlVariant {
    CLASSIC,
    WINTER;

    public String id() {
        return name().toLowerCase(Locale.ROOT);
    }

    public static FoxGirlVariant byId(String id) {
        for (FoxGirlVariant variant : values()) {
            if (variant.id().equals(id)) {
                return variant;
            }
        }
        return CLASSIC;
    }
}

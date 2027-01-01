package com.netut.sudustrial.fox_girl.entity;

import java.util.Locale;

// Режимы поведения. Защита и добыча добавятся следующими этапами.
public enum FoxGirlMode {
    WANDER,
    FOLLOW,
    SIT;

    public String id() {
        return name().toLowerCase(Locale.ROOT);
    }

    public FoxGirlMode next() {
        return values()[(ordinal() + 1) % values().length];
    }

    public static FoxGirlMode byId(String id) {
        for (FoxGirlMode mode : values()) {
            if (mode.id().equals(id)) {
                return mode;
            }
        }
        return WANDER;
    }
}

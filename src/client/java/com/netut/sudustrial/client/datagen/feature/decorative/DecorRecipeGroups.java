package com.netut.sudustrial.client.datagen.feature.decorative;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.standart.variant.DecorVariant;

import java.util.Locale;

final class DecorRecipeGroups {
    enum Kind {
        BLOCKS("blocks"),
        SLABS("slabs"),
        STAIRS("stairs"),
        VERTICAL_SLABS("vertical_slabs"),
        VERTICAL_STAIRS("vertical_stairs");

        private final String suffix;

        Kind(String suffix) {
            this.suffix = suffix;
        }

        static Kind of(DecorVariant variant) {
            return switch (variant) {
                case STAIRS -> STAIRS;
                case SLAB -> SLABS;
                case VERTICAL_SLAB -> VERTICAL_SLABS;
                case VERTICAL_STAIRS -> VERTICAL_STAIRS;
            };
        }
    }

    private DecorRecipeGroups() {}

    static String of(DecorEntry entry, Kind kind) {
        return prefix(entry) + "_" + kind.suffix;
    }

    static String of(DecorEntry entry, DecorVariant variant) {
        return of(entry, Kind.of(variant));
    }

    private static String prefix(DecorEntry entry) {
        Class<?> type = entry instanceof Enum<?> constant ? constant.getDeclaringClass() : entry.getClass();
        return type.getSimpleName()
                .replaceAll("([a-z0-9])([A-Z])", "$1_$2")
                .toLowerCase(Locale.ROOT);
    }
}

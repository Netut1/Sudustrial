package com.netut.sudustrial.decorative;

import com.netut.sudustrial.decorative.standart.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DecorCatalog {
    private static final List<DecorEntry> ALL;

    static {
        List<DecorEntry> entries = new ArrayList<>();
        Collections.addAll(entries, ConcreteDecorBlock.values());
        Collections.addAll(entries, SovietDecorBlock.values());
        ALL = Collections.unmodifiableList(entries);
    }

    private DecorCatalog() {}

    public static List<DecorEntry> all() {
        return ALL;
    }
}

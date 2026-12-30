package com.netut.sudustrial.decorative.block;

import com.netut.sudustrial.decorative.block.standart.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DecorCatalog {
    private static final List<DecorEntry> ALL;

    static {
        List<DecorEntry> entries = new ArrayList<>();
        Collections.addAll(entries, ConcreteDecorBlock.values());
        Collections.addAll(entries, BrickDecorBlock.values());
        Collections.addAll(entries, RoadDecorBlock.values());
        Collections.addAll(entries, TileDecorBlock.values());
        Collections.addAll(entries, WoodDecorBlock.values());
        Collections.addAll(entries, LinoleumDecorBlock.values());
        Collections.addAll(entries, WallpaperDecorBlock.values());
        Collections.addAll(entries, PlasterDecorBlock.values());
        Collections.addAll(entries, IndustrialDecorBlock.values());
        Collections.addAll(entries, StoneDecorBlock.values());
        Collections.addAll(entries, WornConcreteDecorBlock.values());
        Collections.addAll(entries, DoorDecorBlock.values());
        ALL = Collections.unmodifiableList(entries);
    }

    private DecorCatalog() {}

    public static List<DecorEntry> all() {
        return ALL;
    }
}

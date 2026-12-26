package com.netut.sudustrial.client.datagen.core.recipe;

import java.util.List;

public enum ShapeRecipe {
    STAIRS(4, 1, "#  ", "## ", "###"),
    SLAB(6, 2, "###"),
    VERTICAL_SLAB(6, 2, "#", "#", "#"),
    VERTICAL_STAIRS(4, 1, "###", "## ", "#  ");

    private final int craftCount;
    private final int stonecutCount;
    private final List<String> pattern;

    ShapeRecipe(int craftCount, int stonecutCount, String... pattern) {
        this.craftCount = craftCount;
        this.stonecutCount = stonecutCount;
        this.pattern = List.of(pattern);
    }

    public int craftCount() {
        return craftCount;
    }

    public int stonecutCount() {
        return stonecutCount;
    }

    public List<String> pattern() {
        return pattern;
    }
}

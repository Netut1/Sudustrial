package com.netut.sudustrial.client.datagen.core.block;

import com.netut.sudustrial.client.datagen.core.recipe.ShapeRecipe;

// Ванильные формы: какой тип модели и какой рецепт.
public enum BlockVariant {
    STAIRS(BlockModelType.STAIRS, ShapeRecipe.STAIRS),
    SLAB(BlockModelType.SLAB, ShapeRecipe.SLAB);

    private final BlockModelType modelType;
    private final ShapeRecipe recipe;

    BlockVariant(BlockModelType modelType, ShapeRecipe recipe) {
        this.modelType = modelType;
        this.recipe = recipe;
    }

    public BlockModelType modelType() {
        return modelType;
    }

    public ShapeRecipe recipe() {
        return recipe;
    }
}

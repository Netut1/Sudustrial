package com.netut.sudustrial.client.datagen.feature.decorative;

import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.netut.sudustrial.client.datagen.core.DatagenUtils.has;
import static com.netut.sudustrial.client.datagen.core.DatagenUtils.id;
import static com.netut.sudustrial.client.datagen.core.DatagenUtils.path;

final class DecorRecipes {
    private DecorRecipes() {}

    // category: BUILDING_BLOCKS для блоков, MISC для предметов
    static void generate(RecipeProvider provider, RecipeOutput output, ItemLike resultItem, DecorRecipe recipe,
                         String group, RecipeCategory category) {
        Item result = resultItem.asItem();
        switch (recipe) {
            case DecorRecipe.Grid grid -> grid(provider, output, result, grid, group, category);
            case DecorRecipe.Shapeless shapeless -> shapeless(provider, output, result, shapeless, group, category);
            case DecorRecipe.Cooking cooking -> cooking(output, result, cooking, group, category);
            case DecorRecipe.Stonecutting cut -> provider.stonecutterResultFromBase(category, result, cut.input().asItem(), cut.count());
        }
    }

    private static void grid(RecipeProvider provider, RecipeOutput output, Item result, DecorRecipe.Grid grid, String group, RecipeCategory category) {
        List<ItemLike> cells = grid.cells();

        int minRow = 3, maxRow = -1, minCol = 3, maxCol = -1;
        for (int i = 0; i < 9; i++) {
            if (cells.get(i) == null) continue;
            int row = i / 3;
            int col = i % 3;
            minRow = Math.min(minRow, row);
            maxRow = Math.max(maxRow, row);
            minCol = Math.min(minCol, col);
            maxCol = Math.max(maxCol, col);
        }

        Map<Item, Character> keys = new LinkedHashMap<>();
        List<String> rows = new ArrayList<>();
        for (int row = minRow; row <= maxRow; row++) {
            StringBuilder line = new StringBuilder();
            for (int col = minCol; col <= maxCol; col++) {
                ItemLike cell = cells.get(row * 3 + col);
                if (cell == null) {
                    line.append(' ');
                    continue;
                }
                Item item = cell.asItem();
                Character key = keys.get(item);
                if (key == null) {
                    key = (char) ('A' + keys.size());
                    keys.put(item, key);
                }
                line.append(key.charValue());
            }
            rows.add(line.toString());
        }

        var builder = provider.shaped(category, result, grid.count());
        builder.group(group);
        for (String row : rows) {
            builder.pattern(row);
        }
        for (Map.Entry<Item, Character> entry : keys.entrySet()) {
            builder.define(entry.getValue(), entry.getKey());
            builder.unlockedBy("has_" + path(entry.getKey()), has(entry.getKey()));
        }
        builder.save(output);
    }

    private static void shapeless(RecipeProvider provider, RecipeOutput output, Item result, DecorRecipe.Shapeless recipe, String group, RecipeCategory category) {
        var builder = provider.shapeless(category, result, recipe.count());
        builder.group(group);
        Set<Item> unlockers = new LinkedHashSet<>();

        for (ItemLike ingredient : recipe.ingredients()) {
            builder.requires(ingredient);
            unlockers.add(ingredient.asItem());
        }
        for (Item item : unlockers) {
            builder.unlockedBy("has_" + path(item), has(item));
        }
        builder.save(output, key(path(result) + "_" + recipe.idSuffix()));
    }

    private static void cooking(RecipeOutput output, Item result, DecorRecipe.Cooking recipe, String group, RecipeCategory category) {
        Item input = recipe.input().asItem();
        Ingredient ingredient = Ingredient.of(input);
        float xp = recipe.experience();
        int ticks = recipe.ticks();

        CookingBookCategory book = category == RecipeCategory.MISC ? CookingBookCategory.MISC : CookingBookCategory.BLOCKS;
        SimpleCookingRecipeBuilder builder;
        String suffix;
        switch (recipe.cooker()) {
            case FURNACE -> {
                builder = SimpleCookingRecipeBuilder.smelting(ingredient, category, book, result, xp, ticks);
                suffix = "smelting";
            }
            case BLAST_FURNACE -> {
                builder = SimpleCookingRecipeBuilder.blasting(ingredient, category, book, result, xp, ticks);
                suffix = "blasting";
            }
            case SMOKER -> {
                builder = SimpleCookingRecipeBuilder.smoking(ingredient, category, result, xp, ticks);
                suffix = "smoking";
            }
            default -> throw new IllegalStateException("Unknown cooker " + recipe.cooker());
        }

        builder.group(group)
                .unlockedBy("has_" + path(input), has(input))
                .save(output, key(path(result) + "_from_" + path(input) + "_" + suffix));
    }

    private static ResourceKey<Recipe<?>> key(String name) {
        return ResourceKey.create(Registries.RECIPE, id(name));
    }
}

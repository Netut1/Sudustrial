package com.netut.sudustrial.decorative.block.standart.recipe;

import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/*
 * Описание рецепта блока. Создаётся фабриками ниже, в рецепт превращает DecorRecipes (датагенератор).
 * Название фабрики = где крафтится:
 *   crafting(...)      верстак, сетка 3×3 (9 ячеек: предмет или null)
 *   shapeless(...)     верстак, без формы
 *   furnace(...)       печь
 *   blastFurnace(...)  плавильная печь
 *   smoker(...)        коптильня
 *   stonecutting(...)  камнерез
 * Рецептов у блока может быть несколько (в DecorProperties.recipe(...) вызывается по разу на каждый).
 */
public sealed interface DecorRecipe {

    enum Cooker {
        FURNACE,
        BLAST_FURNACE,
        SMOKER
    }

    record Grid(int count, List<ItemLike> cells) implements DecorRecipe {}

    record Shapeless(int count, List<ItemLike> ingredients, String idSuffix) implements DecorRecipe {}

    record Cooking(Cooker cooker, ItemLike input, float experience, int ticks) implements DecorRecipe {}

    record Stonecutting(ItemLike input, int count) implements DecorRecipe {}

    /*
     * Верстак, 3×3 слева направо, сверху вниз; null = пустая ячейка.
     * Пример (кольцо из камня вокруг красителя, 8 штук):
     *   crafting(8, STONE, STONE, STONE,
     *               STONE, DYE, STONE,
     *               STONE, STONE, STONE)
     * Пустые края отрезаются сами: рецепт из одной верхней строки станет рецептом 1×N.
     */
    static Grid crafting(int count, ItemLike... cells) {
        requirePositive(count);
        if (cells.length != 9) {
            throw new IllegalArgumentException("crafting(): нужно ровно 9 ячеек (3×3, null = пусто), передано " + cells.length);
        }
        if (Arrays.stream(cells).allMatch(Objects::isNull)) {
            throw new IllegalArgumentException("crafting(): все 9 ячеек пустые");
        }
        return new Grid(count, Collections.unmodifiableList(new ArrayList<>(Arrays.asList(cells))));
    }

    /* Верстак 2×2 из одного предмета, 1 штука. */
    static Grid square(ItemLike input) {
        return crafting(1,
                input, input, null,
                input, input, null,
                null, null, null);
    }

    /* 8 штук around вокруг center = 8 штук результата. */
    static Grid ring(ItemLike around, ItemLike center) {
        return crafting(8,
                around, around, around,
                around, center, around,
                around, around, around);
    }

    /* Верстак без формы: порядок и расположение не важны. */
    static Shapeless shapeless(int count, ItemLike... ingredients) {
        return shapelessNamed("shapeless", count, ingredients);
    }

    /* То же со своим окончанием id: нужно, когда у блока несколько рецептов без формы. */
    static Shapeless shapelessNamed(String idSuffix, int count, ItemLike... ingredients) {
        requirePositive(count);
        if (ingredients.length < 1 || ingredients.length > 9) {
            throw new IllegalArgumentException("shapeless(): ингредиентов должно быть от 1 до 9, передано " + ingredients.length);
        }
        for (ItemLike ingredient : ingredients) {
            Objects.requireNonNull(ingredient, "shapeless(): ингредиент не может быть null");
        }
        return new Shapeless(count, List.of(ingredients), idSuffix);
    }

    /* Печь, 200 тиков. */
    static Cooking furnace(ItemLike input, float experience) {
        return furnace(input, experience, 200);
    }

    static Cooking furnace(ItemLike input, float experience, int ticks) {
        return cooking(Cooker.FURNACE, input, experience, ticks);
    }

    /* Плавильная печь, 100 тиков. */
    static Cooking blastFurnace(ItemLike input, float experience) {
        return blastFurnace(input, experience, 100);
    }

    static Cooking blastFurnace(ItemLike input, float experience, int ticks) {
        return cooking(Cooker.BLAST_FURNACE, input, experience, ticks);
    }

    /* Коптильня, 100 тиков. */
    static Cooking smoker(ItemLike input, float experience) {
        return smoker(input, experience, 100);
    }

    static Cooking smoker(ItemLike input, float experience, int ticks) {
        return cooking(Cooker.SMOKER, input, experience, ticks);
    }

    /* Камнерез: count штук блока из одного input. */
    static Stonecutting stonecutting(ItemLike input, int count) {
        requirePositive(count);
        return new Stonecutting(Objects.requireNonNull(input, "stonecutting(): input"), count);
    }

    private static Cooking cooking(Cooker cooker, ItemLike input, float experience, int ticks) {
        Objects.requireNonNull(input, cooker + ": input");
        if (ticks < 1) {
            throw new IllegalArgumentException(cooker + ": время должно быть положительным");
        }
        return new Cooking(cooker, input, experience, ticks);
    }

    private static void requirePositive(int count) {
        if (count < 1) {
            throw new IllegalArgumentException("Количество в рецепте должно быть положительным: " + count);
        }
    }
}

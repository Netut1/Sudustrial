package com.netut.sudustrial.decorative.item;

import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemLore;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

/*
 * Свойства предмета, задаются цепочкой:
 *   item()
 *       .stacksTo(16)                     // размер стака (по умолчанию 64)
 *       .rarity(Rarity.EPIC)              // редкость (цвет названия)
 *       .food(5, 1.0F)                    // еда: сытость и насыщение
 *       .alwaysEdible()                   // можно есть на полный голод (только вместе с food)
 *       .handheld()                       // держится в руке как инструмент
 *       .tooltip()                        // подсказка, текст в lang: item.sudustrial.<id>.tooltip
 *       .behavior(MyItem::new)            // свой класс предмета
 *       .components(p -> p.fireResistant()) // любые другие свойства Item.Properties
 *       .group("...")                     // группа в книге рецептов
 *       .recipe(() -> DecorRecipe....)    // рецепты, можно несколько
 */
public final class ItemProps {
    private int stackSize = 64;
    private @Nullable Rarity rarity;
    private boolean food;
    private int nutrition;
    private float saturation;
    private boolean alwaysEdible;
    private boolean handheld;
    private boolean tooltip;
    private String group = "";
    private Function<Item.Properties, ? extends Item> behavior = Item::new;
    private UnaryOperator<Item.Properties> components = UnaryOperator.identity();
    private final List<Supplier<DecorRecipe>> recipes = new ArrayList<>();

    private ItemProps() {
    }

    public static ItemProps item() {
        return new ItemProps();
    }

    public ItemProps stacksTo(int stackSize) {
        this.stackSize = stackSize;
        return this;
    }

    public ItemProps rarity(Rarity rarity) {
        this.rarity = rarity;
        return this;
    }

    public ItemProps food(int nutrition, float saturation) {
        this.food = true;
        this.nutrition = nutrition;
        this.saturation = saturation;
        return this;
    }

    public ItemProps alwaysEdible() {
        this.alwaysEdible = true;
        return this;
    }

    public ItemProps handheld() {
        this.handheld = true;
        return this;
    }

    public ItemProps tooltip() {
        this.tooltip = true;
        return this;
    }

    public ItemProps behavior(Function<Item.Properties, ? extends Item> behavior) {
        this.behavior = behavior;
        return this;
    }

    public ItemProps components(UnaryOperator<Item.Properties> components) {
        this.components = components;
        return this;
    }

    public ItemProps group(String group) {
        this.group = group;
        return this;
    }

    public ItemProps recipe(Supplier<DecorRecipe> recipe) {
        recipes.add(recipe);
        return this;
    }

    public boolean isHandheld() {
        return handheld;
    }

    public String group() {
        return group;
    }

    public List<DecorRecipe> recipes() {
        List<DecorRecipe> result = new ArrayList<>();
        for (Supplier<DecorRecipe> recipe : recipes) {
            result.add(recipe.get());
        }
        return result;
    }

    // Создаёт предмет. properties уже должны содержать setId(...)
    public Item create(ItemEntry entry, Item.Properties properties) {
        if (alwaysEdible && !food) {
            throw new IllegalStateException(entry.name() + ": alwaysEdible() без food(...)");
        }
        properties.stacksTo(stackSize);
        if (rarity != null) {
            properties.rarity(rarity);
        }
        if (food) {
            FoodProperties.Builder builder = new FoodProperties.Builder()
                    .nutrition(nutrition)
                    .saturationModifier(saturation);
            if (alwaysEdible) {
                builder.alwaysEdible();
            }
            properties.food(builder.build());
        }
        if (tooltip) {
            Component line = Component.translatable("item.sudustrial." + entry.id() + ".tooltip");
            properties.component(DataComponents.LORE, new ItemLore(List.of(line)));
        }
        return behavior.apply(components.apply(properties));
    }
}

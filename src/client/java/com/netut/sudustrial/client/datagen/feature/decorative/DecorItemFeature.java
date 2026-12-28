package com.netut.sudustrial.client.datagen.feature.decorative;

import com.netut.sudustrial.client.datagen.core.item.ItemDefinition;
import com.netut.sudustrial.client.datagen.core.item.ItemModelType;
import com.netut.sudustrial.client.datagen.feature.DefinitionFeature;
import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import com.netut.sudustrial.decorative.item.ItemCatalog;
import com.netut.sudustrial.decorative.item.ItemEntry;
import com.netut.sudustrial.register.item.decorative.RegisterDecorItems;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;

import java.util.ArrayList;
import java.util.List;

// Модели и рецепты предметов из комбайна (decorative/item)
public final class DecorItemFeature extends DefinitionFeature {

    @Override
    protected List<ItemDefinition> items() {
        List<ItemDefinition> result = new ArrayList<>();
        for (ItemEntry entry : ItemCatalog.all()) {
            ItemModelType type = entry.properties().isHandheld() ? ItemModelType.HANDHELD : ItemModelType.FLAT;
            result.add(new ItemDefinition(RegisterDecorItems.get(entry), type));
        }
        return result;
    }

    @Override
    public void recipes(RecipeProvider provider, RecipeOutput output) {
        for (ItemEntry entry : ItemCatalog.all()) {
            for (DecorRecipe recipe : entry.properties().recipes()) {
                DecorRecipes.generate(provider, output, RegisterDecorItems.get(entry), recipe,
                        entry.properties().group(), RecipeCategory.MISC);
            }
        }
    }
}

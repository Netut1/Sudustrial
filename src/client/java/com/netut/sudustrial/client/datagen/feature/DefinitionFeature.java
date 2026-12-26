package com.netut.sudustrial.client.datagen.feature;

import com.netut.sudustrial.client.datagen.core.block.*;
import com.netut.sudustrial.client.datagen.core.item.ItemDefinition;
import com.netut.sudustrial.client.datagen.core.item.ItemModelGenerator;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;

import java.util.List;

public abstract class DefinitionFeature implements DatagenFeature {
    protected List<BlockDefinition> blocks() {
        return List.of();
    }
    protected List<ItemDefinition> items() {
        return List.of();
    }

    @Override
    public void blockModels(BlockModelGenerators generator) {
        for (BlockDefinition definition : blocks()) {
            BlockModelGenerator.generate(generator, definition);
        }
    }

    @Override
    public void itemModels(ItemModelGenerators generator) {
        for (ItemDefinition definition : items()) {
            ItemModelGenerator.generate(generator, definition);
        }
    }

    @Override
    public void loot(LootSink loot) {
        for (BlockDefinition definition : blocks()) {
            if (!definition.hasItem()) continue;
            if (definition.type() == BlockModelType.SLAB) loot.dropSlab(definition.block());
            else loot.dropSelf(definition.block());
        }
    }
}

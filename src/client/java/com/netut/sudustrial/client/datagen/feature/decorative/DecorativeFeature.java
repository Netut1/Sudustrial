package com.netut.sudustrial.client.datagen.feature.decorative;

import com.netut.sudustrial.client.datagen.core.DatagenUtils;
import com.netut.sudustrial.client.datagen.core.block.BlockDefinition;
import com.netut.sudustrial.client.datagen.core.block.BlockModelType;
import com.netut.sudustrial.client.datagen.core.block.BlockSet;
import com.netut.sudustrial.client.datagen.core.block.BlockSetRecipes;
import com.netut.sudustrial.client.datagen.core.block.BlockTextures;
import com.netut.sudustrial.client.datagen.core.block.BlockVariant;
import com.netut.sudustrial.client.datagen.core.recipe.RecipeVariants;
import com.netut.sudustrial.client.datagen.feature.DefinitionFeature;
import com.netut.sudustrial.decorative.DecorCatalog;
import com.netut.sudustrial.decorative.DecorEntry;
import com.netut.sudustrial.decorative.DecorProperties;
import com.netut.sudustrial.decorative.standart.recipe.DecorRecipe;
import com.netut.sudustrial.decorative.standart.tool.DecorTool;
import com.netut.sudustrial.decorative.standart.tool.DecorToolLevel;
import com.netut.sudustrial.decorative.standart.variant.DecorVariant;
import com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class DecorativeFeature extends DefinitionFeature {
    @Override
    protected List<BlockDefinition> blocks() {
        List<BlockDefinition> result = new ArrayList<>();

        for (DecorEntry entry : DecorCatalog.all()) {
            DecorProperties properties = entry.properties();
            BlockTextures textures = DecorTextures.of(entry.faces());
            Block base = RegisterDecorBlocks.block(entry);

            if (properties.isRotatable()) {
                result.add(new BlockDefinition(base, BlockModelType.ROTATED_FULL_BLOCK, textures));
            } else {
                BlockDefinition cube = BlockDefinition.fullBlock(base, textures);
                result.add(properties.isTranslucent() ? cube.asTranslucent() : cube);
            }

            for (DecorVariant variant : properties.variants()) {
                Block block = RegisterDecorBlocks.variant(entry, variant);
                BlockDefinition definition = switch (variant) {
                    case STAIRS -> new BlockDefinition(block, BlockModelType.STAIRS, textures);
                    case SLAB -> new BlockDefinition(block, BlockModelType.SLAB, textures, DatagenUtils.blockId(base));
                    case VERTICAL_SLAB, VERTICAL_STAIRS -> null;
                };
                if (definition != null) {
                    result.add(definition);
                }
            }
        }
        return result;
    }

    @Override
    public void blockModels(BlockModelGenerators generator) {
        super.blockModels(generator);
        VerticalSlabModels.generate(generator);
        VerticalStairsModels.generate(generator);
    }

    @Override
    public void loot(LootSink loot) {
        super.loot(loot);

        for (DecorEntry entry : DecorCatalog.all()) {
            if (entry.has(DecorVariant.VERTICAL_SLAB)) {
                loot.dropSlab(RegisterDecorBlocks.verticalSlab(entry));
            }
            if (entry.has(DecorVariant.VERTICAL_STAIRS)) {
                loot.dropSelf(RegisterDecorBlocks.verticalStairs(entry));
            }
        }
    }

    @Override
    public void recipes(RecipeProvider provider, RecipeOutput output) {
        super.recipes(provider, output);

        RecipeVariants variantRecipes = new RecipeVariants(provider, output, RecipeCategory.BUILDING_BLOCKS);

        for (DecorEntry entry : DecorCatalog.all()) {
            DecorProperties properties = entry.properties();
            Block base = RegisterDecorBlocks.block(entry);
            Item source = base.asItem();

            for (DecorVariant variant : properties.variants()) {
                Item result = RegisterDecorBlocks.variant(entry, variant).asItem();
                VariantRecipe recipe = variantRecipe(variant);
                String group = DecorRecipeGroups.of(entry, variant);

                variantRecipes.shaped(group, result, recipe.craftCount(), source, recipe.pattern());
                variantRecipes.stonecut(result, source, recipe.stonecutCount());
            }

            // Рецепты самого куба, заданные в enum. Группа: <enum>_blocks
            String blocksGroup = DecorRecipeGroups.of(entry, DecorRecipeGroups.Kind.BLOCKS);
            for (DecorRecipe recipe : properties.recipes()) {
                DecorRecipes.generate(provider, output, base, recipe, blocksGroup);
            }
        }
    }

    private static VariantRecipe variantRecipe(DecorVariant variant) {
        return switch (variant) {
            case STAIRS -> VariantRecipe.of(BlockVariant.STAIRS);
            case SLAB -> VariantRecipe.of(BlockVariant.SLAB);
            case VERTICAL_SLAB -> new VariantRecipe(6, List.of("#", "#", "#"), 2);      // 3 куба в столбик -> 6
            case VERTICAL_STAIRS -> new VariantRecipe(4, List.of("##", "# "), 1);       // 3 куба уголком -> 4
        };
    }

    private record VariantRecipe(int craftCount, List<String> pattern, int stonecutCount) {
        static VariantRecipe of(BlockVariant variant) {
            return new VariantRecipe(variant.craftCount(), variant.pattern(), variant.stonecutCount());
        }
    }

    @Override
    public void blockTags(TagSink tags) {
        for (DecorEntry entry : DecorCatalog.all()) {
            DecorProperties properties = entry.properties();
            TagKey<Block> toolTag = toolTag(properties.tool());
            TagKey<Block> levelTag = levelTag(properties.level());

            for (Block block : RegisterDecorBlocks.all(entry)) {
                if (toolTag != null) {
                    tags.add(toolTag, block);
                }
                if (levelTag != null) {
                    tags.add(levelTag, block);
                }
            }
        }
    }

    private static @Nullable TagKey<Block> toolTag(DecorTool tool) {
        return switch (tool) {
            case PICKAXE -> BlockTags.MINEABLE_WITH_PICKAXE;
            case AXE -> BlockTags.MINEABLE_WITH_AXE;
            case SHOVEL -> BlockTags.MINEABLE_WITH_SHOVEL;
            case HOE -> BlockTags.MINEABLE_WITH_HOE;
            case NONE -> null;
        };
    }

    private static @Nullable TagKey<Block> levelTag(DecorToolLevel level) {
        return switch (level) {
            case STONE -> BlockTags.NEEDS_STONE_TOOL;
            case IRON -> BlockTags.NEEDS_IRON_TOOL;
            case DIAMOND -> BlockTags.NEEDS_DIAMOND_TOOL;
            case NONE -> null;
        };
    }
}

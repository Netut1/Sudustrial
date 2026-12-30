package com.netut.sudustrial.client.datagen.feature.decorative;

import com.netut.sudustrial.client.datagen.core.DatagenUtils;
import com.netut.sudustrial.client.datagen.core.block.BlockDefinition;
import com.netut.sudustrial.client.datagen.core.block.BlockModelType;
import com.netut.sudustrial.client.datagen.core.block.BlockTextures;
import com.netut.sudustrial.client.datagen.core.block.BlockVariant;
import com.netut.sudustrial.client.datagen.core.recipe.RecipeVariants;
import com.netut.sudustrial.client.datagen.core.recipe.ShapeRecipe;
import com.netut.sudustrial.client.datagen.feature.DefinitionFeature;
import com.netut.sudustrial.decorative.block.DecorCatalog;
import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import com.netut.sudustrial.decorative.block.standart.tool.DecorTool;
import com.netut.sudustrial.decorative.block.standart.tool.DecorToolLevel;
import com.netut.sudustrial.decorative.block.standart.variant.DecorVariant;
import com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public final class DecorativeFeature extends DefinitionFeature {
    @Override
    protected List<BlockDefinition> blocks() {
        List<BlockDefinition> result = new ArrayList<>();

        for (DecorEntry entry : DecorCatalog.all()) {
            DecorProperties properties = entry.properties();
            BlockTextures textures = DecorTextures.of(entry.faces());
            Block base = RegisterDecorBlocks.block(entry);

            if (properties.vanillaBase() != null) {
                // Куб ванильный: ни модели, ни предмета, ни лута для него не генерируем
            } else if (properties.isDoor() || DecorCubeModels.handles(entry)) {
                // Дверь, плинтус, случайный вид или ось: модель в blockModels(), лут в loot()
            } else if (properties.isRotatable()) {
                result.add(new BlockDefinition(base, BlockModelType.ROTATED_FULL_BLOCK, textures));
            } else {
                BlockDefinition cube = BlockDefinition.fullBlock(base, textures);
                result.add(properties.isTranslucent() ? cube.asTranslucent() : cube);
            }

            for (DecorVariant variant : properties.variants()) {
                Block block = RegisterDecorBlocks.variant(entry, variant);
                BlockDefinition definition = switch (variant) {
                    case STAIRS -> vanillaShape(block, BlockVariant.STAIRS, textures, base);
                    case SLAB -> vanillaShape(block, BlockVariant.SLAB, textures, base);
                    case VERTICAL_SLAB, VERTICAL_STAIRS -> null; // Свои модели, см. blockModels()
                };
                if (definition != null) {
                    result.add(definition);
                }
            }
        }
        return result;
    }

    private static BlockDefinition vanillaShape(Block block, BlockVariant variant, BlockTextures textures, Block base) {
        BlockModelType type = variant.modelType();
        Identifier fullModel = type.requiresBaseModel() ? DatagenUtils.blockId(base) : null;
        return new BlockDefinition(block, type, textures, fullModel);
    }

    @Override
    public void blockModels(BlockModelGenerators generator) {
        super.blockModels(generator);
        DecorCubeModels.generate(generator);
        VerticalSlabModels.generate(generator);
        VerticalStairsModels.generate(generator);

        for (DecorEntry entry : DecorCatalog.all()) {
            if (entry.properties().isDoor()) {
                generator.createDoor(RegisterDecorBlocks.block(entry));
            }
        }
    }

    @Override
    public void loot(LootSink loot) {
        super.loot(loot);

        for (DecorEntry entry : DecorCatalog.all()) {
            if (DecorCubeModels.handles(entry)) {
                loot.dropSelf(RegisterDecorBlocks.block(entry));
            }
            if (entry.properties().isDoor()) {
                loot.dropDoor(RegisterDecorBlocks.block(entry));
            }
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
        RecipeVariants variantRecipes = new RecipeVariants(provider, output, RecipeCategory.BUILDING_BLOCKS);

        for (DecorEntry entry : DecorCatalog.all()) {
            DecorProperties properties = entry.properties();
            Block base = RegisterDecorBlocks.block(entry);
            Item source = base.asItem();

            for (DecorVariant variant : properties.variants()) {
                Item result = RegisterDecorBlocks.variant(entry, variant).asItem();
                ShapeRecipe recipe = shapeRecipe(variant);
                String group = DecorRecipeGroups.of(entry, variant);

                variantRecipes.shaped(group, result, recipe.craftCount(), source, recipe.pattern());
                variantRecipes.stonecut(result, source, recipe.stonecutCount());
            }

            // Рецепты самого куба, заданные в enum. Группа: <enum>_blocks
            String blocksGroup = DecorRecipeGroups.of(entry, DecorRecipeGroups.Kind.BLOCKS);
            for (DecorRecipe recipe : properties.recipes()) {
                DecorRecipes.generate(provider, output, base, recipe, blocksGroup, RecipeCategory.BUILDING_BLOCKS);
            }
        }
    }

    private static ShapeRecipe shapeRecipe(DecorVariant variant) {
        return switch (variant) {
            case STAIRS -> BlockVariant.STAIRS.recipe();
            case SLAB -> BlockVariant.SLAB.recipe();
            case VERTICAL_SLAB -> ShapeRecipe.VERTICAL_SLAB;
            case VERTICAL_STAIRS -> ShapeRecipe.VERTICAL_STAIRS;
        };
    }

    @Override
    public void blockTags(TagSink tags) {
        for (DecorEntry entry : DecorCatalog.all()) {
            DecorProperties properties = entry.properties();
            TagKey<Block> toolTag = toolTag(properties.tool());
            TagKey<Block> levelTag = levelTag(properties.level());

            for (Block block : RegisterDecorBlocks.all(entry)) {
                if (properties.isDoor()) {
                    tags.add(BlockTags.WOODEN_DOORS, block);
                }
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

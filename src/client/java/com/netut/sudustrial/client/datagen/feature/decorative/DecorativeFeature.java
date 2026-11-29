package com.netut.sudustrial.client.datagen.feature.decorative;

import com.netut.sudustrial.client.datagen.core.DatagenUtils;
import com.netut.sudustrial.client.datagen.core.block.BlockDefinition;
import com.netut.sudustrial.client.datagen.core.block.BlockModelType;
import com.netut.sudustrial.client.datagen.core.block.BlockSet;
import com.netut.sudustrial.client.datagen.core.block.BlockSetRecipes;
import com.netut.sudustrial.client.datagen.core.block.BlockTextures;
import com.netut.sudustrial.client.datagen.core.block.BlockVariant;
import com.netut.sudustrial.client.datagen.feature.DefinitionFeature;
import com.netut.sudustrial.decorative.DecorCatalog;
import com.netut.sudustrial.decorative.DecorEntry;
import com.netut.sudustrial.decorative.DecorProperties;
import com.netut.sudustrial.decorative.standart.recipe.DecorRecipe;
import com.netut.sudustrial.decorative.standart.texture.DecorFaces;
import com.netut.sudustrial.decorative.standart.tool.DecorTool;
import com.netut.sudustrial.decorative.standart.tool.DecorToolLevel;
import com.netut.sudustrial.decorative.standart.variant.DecorVariant;
import com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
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
            BlockTextures textures = textures(entry.faces());
            Block base = RegisterDecorBlocks.block(entry);

            if (properties.isRotatable()) {
                result.add(new BlockDefinition(base, BlockModelType.ROTATED_FULL_BLOCK, textures));
            } else {
                BlockDefinition cube = BlockDefinition.fullBlock(base, textures);
                result.add(properties.isTranslucent() ? cube.asTranslucent() : cube);
            }

            for (DecorVariant variant : properties.variants()) {
                Block block = RegisterDecorBlocks.variant(entry, variant);
                result.add(switch (variant) {
                    case STAIRS -> new BlockDefinition(block, BlockModelType.STAIRS, textures);
                    case SLAB -> new BlockDefinition(block, BlockModelType.SLAB, textures, DatagenUtils.blockId(base));
                });
            }
        }
        return result;
    }

    @Override
    public void recipes(RecipeProvider provider, RecipeOutput output) {
        super.recipes(provider, output);

        for (DecorEntry entry : DecorCatalog.all()) {
            DecorProperties properties = entry.properties();

            Map<BlockVariant, Block> variants = new EnumMap<>(BlockVariant.class);
            for (DecorVariant variant : properties.variants()) {
                BlockVariant coreVariant = switch (variant) {
                    case STAIRS -> BlockVariant.STAIRS;
                    case SLAB -> BlockVariant.SLAB;
                };
                variants.put(coreVariant, RegisterDecorBlocks.variant(entry, variant));
            }
            if (!variants.isEmpty()) {
                BlockSetRecipes.generate(provider, output, new BlockSet(RegisterDecorBlocks.block(entry), variants));
            }

            for (DecorRecipe recipe : properties.recipes()) {
                DecorRecipes.generate(provider, output, RegisterDecorBlocks.block(entry), recipe);
            }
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

    private static BlockTextures textures(DecorFaces faces) {
        Identifier north = texture(faces.north());
        return new BlockTextures(texture(faces.bottom()), texture(faces.top()), north,
                texture(faces.east()), texture(faces.south()), texture(faces.west()), north, null);
    }

    private static Identifier texture(String name) {
        int colon = name.indexOf(':');
        if (colon < 0) {
            return DatagenUtils.blockId(name);
        }
        return Identifier.fromNamespaceAndPath(name.substring(0, colon), name.substring(colon + 1));
    }
}

package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import net.minecraft.world.level.block.Block;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.DyeColor;
import static com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks.block;
import static com.netut.sudustrial.action.GetVanillaColorfulBlocks.getVanillaDyedTerracotta;

// Плитка, мозаика, терраццо. Только плиты: обычные и вертикальные.
public enum TileDecorBlock implements DecorEntry {
    AQUAMARINE_TILES(tile().cutFrom(() -> getVanillaDyedTerracotta(DyeColor.LIGHT_BLUE))),
    BIG_DIORITE_TILES(tile().cutFrom(() -> Blocks.DIORITE)),
    BIG_GRANITE_TILES(tile().cutFrom(() -> Blocks.GRANITE)),
    BIG_GREEN_TILES(tile().cutFrom(() -> getVanillaDyedTerracotta(DyeColor.GREEN))),
    BIG_GREEN_TILES_CRACKED(tile().randomLooks(3)
            .crackedFrom(() -> own("BIG_GREEN_TILES"))),
    BIG_SAND_TILES(tile().cutFrom(() -> own("SAND_TILES"))),
    BIG_TUFF_TILES(tile().cutFrom(() -> own("TUFF_TILES"))),
    BLUE_MOSAIC_FLOOR(tile().cutFrom(() -> getVanillaDyedTerracotta(DyeColor.BLUE))),
    BRICK_TILES(tile().cutFrom(() -> Blocks.BRICKS)),
    BROWN_GLAZED_TILE(tile().cutFrom(() -> getVanillaDyedTerracotta(DyeColor.BROWN))),
    BROWN_MOSAIC_FLOOR(tile().cutFrom(() -> getVanillaDyedTerracotta(DyeColor.BROWN))),
    CALCITE_TILES(tile().cutFrom(() -> Blocks.CALCITE)),
    CRACKED_AQUAMARINE_TILES(tile().crackedFrom(() -> own("AQUAMARINE_TILES"))),
    CRACKED_BRICK_TILES(tile().crackedFrom(() -> own("BRICK_TILES"))),
    CRACKED_CALCITE_TILES(tile().crackedFrom(() -> own("CALCITE_TILES"))),
    CRACKED_DARK_BRICK_TILES(tile().crackedFrom(() -> own("DARK_BRICK_TILES"))),
    CRACKED_DEEPSLATE_TILES(tile().crackedFrom(() -> own("DEEPSLATE_TILES"))),
    CRACKED_DRIPSTONE_TILES(tile().crackedFrom(() -> own("DRIPSTONE_TILES"))),
    CRACKED_GLAZED_AQUAMARINE_TILES(tile()
            .crackedFrom(() -> own("GLAZED_AQUAMARINE_TILES"))),
    CRACKED_GLAZED_BRICK_TILES(tile().crackedFrom(() -> own("GLAZED_BRICK_TILES"))),
    CRACKED_GLAZED_LIGHT_BLUE_TILES(tile()
            .crackedFrom(() -> own("GLAZED_LIGHT_BLUE_TILES"))),
    CRACKED_GLAZED_TEAL_TILES(tile().crackedFrom(() -> own("GLAZED_TEAL_TILES"))),
    CRACKED_GLAZED_WHITE_TILES(tile().crackedFrom(() -> own("GLAZED_WHITE_TILES"))),
    CRACKED_GREEN_WHITE_TILES(tile().crackedFrom(() -> own("GREEN_WHITE_TILES"))),
    CRACKED_LIGHT_BLUE_TILES(tile().crackedFrom(() -> own("LIGHT_BLUE_TILES"))),
    CRACKED_LONG_BLUE_TILES(tile().crackedFrom(() -> own("LONG_BLUE_TILES"))),
    CRACKED_SAND_TILES(tile().crackedFrom(() -> own("SAND_TILES"))),
    CRACKED_TEAL_TILES(tile().crackedFrom(() -> own("TEAL_TILES"))),
    CRACKED_TUFF_TILES(tile().crackedFrom(() -> own("TUFF_TILES"))),
    CRACKED_WHITE_TILES(tile().crackedFrom(() -> own("WHITE_TILES"))),
    CROSS_SAND_TILES(tile().cutFrom(() -> own("SAND_TILES"))),
    DARK_BRICK_TILES(tile().cutFrom(() -> block(BrickDecorBlock.DARK_BRICKS))),
    DEEPSLATE_TILES(tile().cutFrom(() -> Blocks.DEEPSLATE)),
    DIAGONAL_CALCITE_TILES(tile().cutFrom(() -> own("CALCITE_TILES"))),
    DIAGONAL_DEEPSLATE_TILES(tile().cutFrom(() -> own("DEEPSLATE_TILES"))),
    DIRTY_AQUAMARINE_TILES(tile()
            .recipe(() -> DecorRecipe.shapeless(1, own("AQUAMARINE_TILES"), Blocks.DIRT))),
    DIRTY_BRICK_TILES(tile()
            .recipe(() -> DecorRecipe.shapeless(1, own("BRICK_TILES"), Blocks.DIRT))),
    DIRTY_DARK_BRICK_TILES(tile()
            .recipe(() -> DecorRecipe.shapeless(1, own("DARK_BRICK_TILES"), Blocks.DIRT))),
    DRIPSTONE_TILES(tile().cutFrom(() -> Blocks.DRIPSTONE_BLOCK)),
    GLAZED_AQUAMARINE_TILES(tile()
            .recipe(() -> DecorRecipe.ring(own("AQUAMARINE_TILES"), Blocks.GLASS))),
    GLAZED_BRICK_TILES(tile()
            .recipe(() -> DecorRecipe.ring(own("BRICK_TILES"), Blocks.GLASS))),
    GLAZED_LIGHT_BLUE_TILES(tile()
            .recipe(() -> DecorRecipe.ring(own("LIGHT_BLUE_TILES"), Blocks.GLASS))),
    GLAZED_TEAL_TILES(tile()
            .recipe(() -> DecorRecipe.ring(own("TEAL_TILES"), Blocks.GLASS))),
    GLAZED_WHITE_TILES(tile()
            .recipe(() -> DecorRecipe.ring(own("WHITE_TILES"), Blocks.GLASS))),
    GREEN_WHITE_TILES(tile()
            .recipe(() -> DecorRecipe.crafting(4,
                    own("BIG_GREEN_TILES"), own("WHITE_TILES"), null,
                    own("WHITE_TILES"), own("BIG_GREEN_TILES"), null,
                    null, null, null))),
    HERRINGBONE_SAND_TILES(tile().cutFrom(() -> own("SAND_TILES"))),
    LIGHT_BLUE_TILES(tile().cutFrom(() -> getVanillaDyedTerracotta(DyeColor.LIGHT_BLUE))),
    LONG_BLUE_TILES(tile().cutFrom(() -> getVanillaDyedTerracotta(DyeColor.BLUE))),
    MOSSY_AQUAMARINE_TILES(tile().mossyFrom(() -> own("AQUAMARINE_TILES"))),
    MOSSY_BRICK_TILES(tile().mossyFrom(() -> own("BRICK_TILES"))),
    MOSSY_CALCITE_TILES(tile().mossyFrom(() -> own("CALCITE_TILES"))),
    MOSSY_DARK_BRICK_TILES(tile().mossyFrom(() -> own("DARK_BRICK_TILES"))),
    MOSSY_DEEPSLATE_TILES(tile().mossyFrom(() -> own("DEEPSLATE_TILES"))),
    MOSSY_DRIPSTONE_TILES(tile().mossyFrom(() -> own("DRIPSTONE_TILES"))),
    MOSSY_GREEN_WHITE_TILES(tile().mossyFrom(() -> own("GREEN_WHITE_TILES"))),
    MOSSY_LIGHT_BLUE_TILES(tile().mossyFrom(() -> own("LIGHT_BLUE_TILES"))),
    MOSSY_SAND_TILES(tile().mossyFrom(() -> own("SAND_TILES"))),
    MOSSY_TEAL_TILES(tile().mossyFrom(() -> own("TEAL_TILES"))),
    MOSSY_TUFF_TILES(tile().mossyFrom(() -> own("TUFF_TILES"))),
    MOSSY_WHITE_TILES(tile().mossyFrom(() -> own("WHITE_TILES"))),
    MUSTARD_SOVIET_TILE(tile().cutFrom(() -> getVanillaDyedTerracotta(DyeColor.YELLOW))),
    SAND_TILES(tile().cutFrom(() -> Blocks.SANDSTONE)),
    SMALL_AQUAMARINE_TILES(tile().cutFrom(() -> own("AQUAMARINE_TILES"))),
    SMALL_CRACKED_AQUAMARINE_TILES(tile()
            .crackedFrom(() -> own("SMALL_AQUAMARINE_TILES"))),
    SMALL_CRACKED_DEEPSLATE_TILES(tile()
            .crackedFrom(() -> own("SMALL_DEEPSLATE_TILES"))),
    SMALL_CRACKED_DIORITE_TILES(tile().crackedFrom(() -> own("SMALL_DIORITE_TILES"))),
    SMALL_CRACKED_GRANITE_TILES(tile().crackedFrom(() -> own("SMALL_GRANITE_TILES"))),
    SMALL_CRACKED_LIGHT_BLUE_TILES(tile()
            .crackedFrom(() -> own("SMALL_LIGHT_BLUE_TILES"))),
    SMALL_CRACKED_SAND_TILES(tile().crackedFrom(() -> own("SMALL_SAND_TILES"))),
    SMALL_CRACKED_TEAL_TILES(tile().crackedFrom(() -> own("SMALL_TEAL_TILES"))),
    SMALL_CRACKED_WHITE_TILES(tile().crackedFrom(() -> own("SMALL_WHITE_TILES"))),
    SMALL_CRACKED_YELLOW_TILES(tile().crackedFrom(() -> own("SMALL_YELLOW_TILES"))),
    SMALL_DEEPSLATE_TILES(tile().cutFrom(() -> own("DEEPSLATE_TILES"))),
    SMALL_DIORITE_TILES(tile().cutFrom(() -> Blocks.DIORITE)),
    SMALL_GRANITE_TILES(tile().cutFrom(() -> Blocks.GRANITE)),
    SMALL_LIGHT_BLUE_TILES(tile().cutFrom(() -> own("LIGHT_BLUE_TILES"))),
    SMALL_SAND_TILES(tile().cutFrom(() -> own("SAND_TILES"))),
    SMALL_TEAL_TILES(tile().cutFrom(() -> own("TEAL_TILES"))),
    SMALL_WHITE_TILES(tile().cutFrom(() -> own("WHITE_TILES"))),
    SMALL_YELLOW_TILES(tile().cutFrom(() -> getVanillaDyedTerracotta(DyeColor.YELLOW))),
    TEAL_TILES(tile().cutFrom(() -> getVanillaDyedTerracotta(DyeColor.CYAN))),
    TERRAZZO_FLOOR(tile().recipe(() -> DecorRecipe.shapeless(2, Blocks.CALCITE, Blocks.GRAVEL))),
    TUFF_TILES(tile().cutFrom(() -> Blocks.TUFF)),
    VARIATED_LIGHT_BLUE_TILES(tile().cutFrom(() -> own("LIGHT_BLUE_TILES"))),
    VARIATED_TEAL_TILES(tile().cutFrom(() -> own("TEAL_TILES"))),
    VARIATED_WHITE_TILES(tile().cutFrom(() -> own("WHITE_TILES"))),
    WHITE_TILES(tile().cutFrom(() -> getVanillaDyedTerracotta(DyeColor.WHITE)));

    private final DecorProperties properties;

    TileDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    private static DecorProperties tile() {
        return DecorMaterial.STONE.props().allSlabs();
    }

    // Блок из этого же перечисления по имени: напрямую Java не даёт сослаться на константу, объявленную ниже
    private static Block own(String name) {
        return block(valueOf(name));
    }
}

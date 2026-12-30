package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.block.standart.texture.DecorFaces;
import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

// Дерево: все формы. Паркет и доски: без вертикальных.
public enum WoodDecorBlock implements DecorEntry {
    BIRCH_PARQUET(parquet().faces(DecorFaces.topBottomSide("birch_parquet", "birch_parquet", "birch_parquet_side"))
            .cutFrom(() -> Blocks.BIRCH_PLANKS)),
    CROSS_ACACIA_PLANKS(parquet().cutFrom(() -> Blocks.ACACIA_PLANKS)),
    CROSS_BIRCH_PLANKS(parquet().cutFrom(() -> Blocks.BIRCH_PLANKS)),
    CROSS_CHERRY_PLANKS(parquet().cutFrom(() -> Blocks.CHERRY_PLANKS)),
    CROSS_CRIMSON_PLANKS(parquet().cutFrom(() -> Blocks.CRIMSON_PLANKS)),
    CROSS_DARK_OAK_PLANKS(parquet().cutFrom(() -> Blocks.DARK_OAK_PLANKS)),
    CROSS_JUNGLE_PLANKS(parquet().cutFrom(() -> Blocks.JUNGLE_PLANKS)),
    CROSS_MANGROVE_PLANKS(parquet().cutFrom(() -> Blocks.MANGROVE_PLANKS)),
    CROSS_OAK_PLANKS(parquet().cutFrom(() -> Blocks.OAK_PLANKS)),
    CROSS_SPRUCE_PLANKS(parquet().cutFrom(() -> Blocks.SPRUCE_PLANKS)),
    CROSS_WARPED_PLANKS(parquet().cutFrom(() -> Blocks.WARPED_PLANKS)),
    DARK_OAK_PARQUET(parquet().faces(DecorFaces.topBottomSide("dark_oak_parquet", "dark_oak_parquet", "dark_oak_parquet_side"))
            .cutFrom(() -> Blocks.DARK_OAK_PLANKS)),
    DARK_OAK_SPRUCE_CARVED_PARQUET(parquet()
            .recipe(() -> checker(Blocks.DARK_OAK_PLANKS, Blocks.SPRUCE_PLANKS))),
    HERRINGBONE_ACACIA_PLANKS(parquet().cutFrom(() -> Blocks.ACACIA_PLANKS)),
    HERRINGBONE_BAMBOO_PLANKS(parquet().cutFrom(() -> Blocks.BAMBOO_PLANKS)),
    HERRINGBONE_BIRCH_PLANKS(parquet().cutFrom(() -> Blocks.BIRCH_PLANKS)),
    HERRINGBONE_CHERRY_PLANKS(parquet().cutFrom(() -> Blocks.CHERRY_PLANKS)),
    HERRINGBONE_CRIMSON_PLANKS(parquet().cutFrom(() -> Blocks.CRIMSON_PLANKS)),
    HERRINGBONE_DARK_OAK_PARQUET(parquet().cutFrom(() -> Blocks.DARK_OAK_PLANKS)),
    HERRINGBONE_DARK_OAK_PLANKS(parquet().cutFrom(() -> Blocks.DARK_OAK_PLANKS)),
    HERRINGBONE_JUNGLE_PLANKS(parquet().cutFrom(() -> Blocks.JUNGLE_PLANKS)),
    HERRINGBONE_MANGROVE_PLANKS(parquet().cutFrom(() -> Blocks.MANGROVE_PLANKS)),
    HERRINGBONE_OAK_PLANKS(parquet().cutFrom(() -> Blocks.OAK_PLANKS)),
    HERRINGBONE_SPRUCE_PARQUET(parquet().cutFrom(() -> Blocks.SPRUCE_PLANKS)),
    HERRINGBONE_SPRUCE_PLANKS(parquet().cutFrom(() -> Blocks.SPRUCE_PLANKS)),
    HERRINGBONE_WARPED_PLANKS(parquet().cutFrom(() -> Blocks.WARPED_PLANKS)),
    OAK_PARQUET(parquet().faces(DecorFaces.topBottomSide("oak_parquet", "oak_parquet", "oak_parquet_side"))
            .cutFrom(() -> Blocks.OAK_PLANKS)),
    OLD_FLOORBOARDS(parquet().faces(DecorFaces.topBottomSide("old_floorboards", "old_floorboards", "old_floorboards_side"))
            .recipe(() -> DecorRecipe.shapeless(1, Blocks.OAK_PLANKS, Blocks.DIRT))),
    PAINTED_BLUE_WOOD(wood().recipe(() -> DecorRecipe.ring(Blocks.OAK_PLANKS, Items.DYE.blue()))),
    PAINTED_GREEN_WOOD(wood().recipe(() -> DecorRecipe.ring(Blocks.OAK_PLANKS, Items.DYE.green()))),
    PINE_FLOORBOARDS(parquet().faces(DecorFaces.topBottomSide("pine_floorboards", "pine_floorboards", "pine_floorboards_side"))
            .cutFrom(() -> Blocks.SPRUCE_PLANKS)),
    SEPARATED_OAK_PARQUET(parquet().cutFrom(() -> Blocks.OAK_PLANKS)),
    SMOOTH_WOOD(wood().cutFrom(() -> Blocks.OAK_PLANKS)),
    SPRUCE_JUNGLE_CARVED_PARQUET(parquet()
            .recipe(() -> checker(Blocks.SPRUCE_PLANKS, Blocks.JUNGLE_PLANKS)));

    private final DecorProperties properties;

    WoodDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    private static DecorProperties wood() {
        return DecorMaterial.WOOD.props().allVariants();
    }

    private static DecorProperties parquet() {
        return DecorMaterial.WOOD.props().stairs().slab();
    }

    // Две породы досок шахматкой 3×3
    private static DecorRecipe checker(ItemLike first, ItemLike second) {
        return DecorRecipe.crafting(9,
                first, second, first,
                second, first, second,
                first, second, first);
    }
}

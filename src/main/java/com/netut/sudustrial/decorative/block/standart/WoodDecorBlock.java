package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.block.standart.texture.DecorFaces;

// Дерево: все формы. Паркет и доски: без вертикальных.
public enum WoodDecorBlock implements DecorEntry {
    BIRCH_PARQUET(parquet().faces(DecorFaces.topBottomSide("birch_parquet", "birch_parquet", "birch_parquet_side"))),
    CROSS_ACACIA_PLANKS(parquet()),
    CROSS_BIRCH_PLANKS(parquet()),
    CROSS_CHERRY_PLANKS(parquet()),
    CROSS_CRIMSON_PLANKS(parquet()),
    CROSS_DARK_OAK_PLANKS(parquet()),
    CROSS_JUNGLE_PLANKS(parquet()),
    CROSS_MANGROVE_PLANKS(parquet()),
    CROSS_OAK_PLANKS(parquet()),
    CROSS_SPRUCE_PLANKS(parquet()),
    CROSS_WARPED_PLANKS(parquet()),
    DARK_OAK_PARQUET(parquet().faces(DecorFaces.topBottomSide("dark_oak_parquet", "dark_oak_parquet", "dark_oak_parquet_side"))),
    DARK_OAK_SPRUCE_CARVED_PARQUET(parquet()),
    HERRINGBONE_ACACIA_PLANKS(parquet()),
    HERRINGBONE_BAMBOO_PLANKS(parquet()),
    HERRINGBONE_BIRCH_PLANKS(parquet()),
    HERRINGBONE_CHERRY_PLANKS(parquet()),
    HERRINGBONE_CRIMSON_PLANKS(parquet()),
    HERRINGBONE_DARK_OAK_PARQUET(parquet()),
    HERRINGBONE_DARK_OAK_PLANKS(parquet()),
    HERRINGBONE_JUNGLE_PLANKS(parquet()),
    HERRINGBONE_MANGROVE_PLANKS(parquet()),
    HERRINGBONE_OAK_PLANKS(parquet()),
    HERRINGBONE_SPRUCE_PARQUET(parquet()),
    HERRINGBONE_SPRUCE_PLANKS(parquet()),
    HERRINGBONE_WARPED_PLANKS(parquet()),
    OAK_PARQUET(parquet().faces(DecorFaces.topBottomSide("oak_parquet", "oak_parquet", "oak_parquet_side"))),
    OLD_FLOORBOARDS(parquet().faces(DecorFaces.topBottomSide("old_floorboards", "old_floorboards", "old_floorboards_side"))),
    PAINTED_BLUE_WOOD(wood()),
    PAINTED_GREEN_WOOD(wood()),
    PINE_FLOORBOARDS(parquet().faces(DecorFaces.topBottomSide("pine_floorboards", "pine_floorboards", "pine_floorboards_side"))),
    SEPARATED_OAK_PARQUET(parquet()),
    SMOOTH_WOOD(wood()),
    SPRUCE_JUNGLE_CARVED_PARQUET(parquet())
    ;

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
}

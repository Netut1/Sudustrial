package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import net.minecraft.world.level.block.Block;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.block.standart.variant.DecorVariant;
import com.netut.sudustrial.decorative.block.standart.wallpaper.DecorWallpaperBlock;
import com.netut.sudustrial.decorative.block.standart.wallpaper.DecorWallpaperVerticalSlabBlock;
import com.netut.sudustrial.decorative.block.standart.wallpaper.DecorWallpaperVerticalStairsBlock;
import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import net.minecraft.world.item.Items;
import static com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks.block;

// Обои: только вертикальные формы.
public enum WallpaperDecorBlock implements DecorEntry {
    BEIGE_FLORAL_WALLPAPER(wallpaper()
            .cutFrom(() -> own("LIGHT_BEIGE_WALLPAPER"))),
    BEIGE_GREEN_WALLPAPER(wallpaper().cutFrom(() -> own("GREEN_WALLPAPER"))),
    BEIGE_WALLPAPER(wallpaper().cutFrom(() -> own("LIGHT_BEIGE_WALLPAPER"))),
    BLUE_FLORAL_WALLPAPER(wallpaper().cutFrom(() -> own("LIGHT_BLUE_WALLPAPER"))),
    BROWN_GREEN_WALLPAPER(wallpaper().cutFrom(() -> own("GREEN_WALLPAPER"))),
    BROWN_WALLPAPER(wallpaper().recipe(() -> DecorRecipe.ring(Items.PAPER, Items.DYE.brown()))),
    CREAM_GEOMETRIC_WALLPAPER(wallpaper()
            .cutFrom(() -> own("LIGHT_BEIGE_WALLPAPER"))),
    DARK_BLUE_WALLPAPER(wallpaper().recipe(() -> DecorRecipe.ring(Items.PAPER, Items.DYE.blue()))),
    DARK_BROWN_WALLPAPER(wallpaper().cutFrom(() -> own("BROWN_WALLPAPER"))),
    DARK_GREEN_WALLPAPER(wallpaper().recipe(() -> DecorRecipe.ring(Items.PAPER, Items.DYE.green()))),
    GREEN_STRIPED_WALLPAPER(wallpaper().cutFrom(() -> own("GREEN_WALLPAPER"))),
    GREEN_WALLPAPER(wallpaper().recipe(() -> DecorRecipe.ring(Items.PAPER, Items.DYE.lime()))),
    LIGHT_BEIGE_WALLPAPER(wallpaper().recipe(() -> DecorRecipe.ring(Items.PAPER, Items.DYE.white()))),
    LIGHT_BLUE_WALLPAPER(wallpaper()
            .recipe(() -> DecorRecipe.ring(Items.PAPER, Items.DYE.lightBlue()))),
    ORANGE_WALLPAPER(wallpaper().recipe(() -> DecorRecipe.ring(Items.PAPER, Items.DYE.orange()))),
    PINK_GREEN_WALLPAPER(wallpaper().cutFrom(() -> own("GREEN_WALLPAPER"))),
    RED_GREEN_WALLPAPER(wallpaper().cutFrom(() -> own("GREEN_WALLPAPER"))),
    RED_ORNAMENT_WALLPAPER(wallpaper().recipe(() -> DecorRecipe.ring(Items.PAPER, Items.DYE.red()))),
    YELLOW_GREEN_WALLPAPER(wallpaper().cutFrom(() -> own("GREEN_WALLPAPER"))),
    YELLOW_WALLPAPER(wallpaper().recipe(() -> DecorRecipe.ring(Items.PAPER, Items.DYE.yellow())));

    private final DecorProperties properties;

    WallpaperDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    private static DecorProperties wallpaper() {
        return DecorMaterial.WOOL.props().verticalSlab().verticalStairs()
                .behavior(DecorWallpaperBlock::new)
                .behavior(DecorVariant.VERTICAL_SLAB, (base, p) -> new DecorWallpaperVerticalSlabBlock(p))
                .behavior(DecorVariant.VERTICAL_STAIRS, (base, p) -> new DecorWallpaperVerticalStairsBlock(p));
    }

    // Блок из этого же перечисления по имени: напрямую Java не даёт сослаться на константу, объявленную ниже
    private static Block own(String name) {
        return block(valueOf(name));
    }
}

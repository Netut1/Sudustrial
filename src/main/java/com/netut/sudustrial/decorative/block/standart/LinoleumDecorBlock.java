package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import net.minecraft.world.level.block.Block;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.block.standart.texture.DecorFaces;
import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import static com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks.block;

// Линолеум: плиты и ступени.
public enum LinoleumDecorBlock implements DecorEntry {
    BEIGE_LINOLEUM(linoleum().recipe(() -> sheet(Items.DYE.white()))),
    BLUE_LINOLEUM(linoleum().recipe(() -> sheet(Items.DYE.blue()))),
    BROWN_LINOLEUM(linoleum().recipe(() -> sheet(Items.DYE.brown()))),
    BROWN_LINOLEUM_TILES(linoleum().faces(DecorFaces.topBottomSide("brown_linoleum_tiles", "brown_linoleum_tiles", "brown_linoleum_tiles_side"))
            .cutFrom(() -> own("BROWN_LINOLEUM"))),
    CROSS_BROWN_LINOLEUM(linoleum().cutFrom(() -> own("BROWN_LINOLEUM"))),
    CROSS_ORANGE_LINOLEUM(linoleum().cutFrom(() -> own("ORANGE_LINOLEUM"))),
    CYAN_LINOLEUM(linoleum().recipe(() -> sheet(Items.DYE.cyan()))),
    GRAY_LINOLEUM(linoleum().recipe(() -> sheet(Items.DYE.gray()))),
    GREEN_LINOLEUM(linoleum().recipe(() -> sheet(Items.DYE.green()))),
    ORANGE_LINOLEUM(linoleum().recipe(() -> sheet(Items.DYE.orange()))),
    RED_LINOLEUM(linoleum().recipe(() -> sheet(Items.DYE.red()))),
    YELLOW_RED_LINOLEUM(linoleum().cutFrom(() -> own("RED_LINOLEUM")));

    private final DecorProperties properties;

    LinoleumDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    private static DecorProperties linoleum() {
        return DecorMaterial.WOOL.props().stairs().slab();
    }

    // Бумага по углам, глина по краям, краситель в центре: 8 штук
    private static DecorRecipe sheet(ItemLike dye) {
        return DecorRecipe.crafting(8,
                Items.PAPER, Items.CLAY_BALL, Items.PAPER,
                Items.CLAY_BALL, dye, Items.CLAY_BALL,
                Items.PAPER, Items.CLAY_BALL, Items.PAPER);
    }

    // Блок из этого же перечисления по имени: напрямую Java не даёт сослаться на константу, объявленную ниже
    private static Block own(String name) {
        return block(valueOf(name));
    }
}

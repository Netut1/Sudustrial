package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockSetType;

import static com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks.block;

// Двери. Вкладка «Обои и штукатурка».
public enum DoorDecorBlock implements DecorEntry {
    CHISELED_ACACIA_DOOR(door(BlockSetType.ACACIA, Blocks.ACACIA_DOOR)
            .cutFrom(() -> Blocks.ACACIA_DOOR)),
    CHISELED_BIRCH_DOOR(door(BlockSetType.BIRCH, Blocks.BIRCH_DOOR)
            .cutFrom(() -> Blocks.BIRCH_DOOR)),
    CHISELED_MANGROVE_DOOR(door(BlockSetType.MANGROVE, Blocks.MANGROVE_DOOR)
            .cutFrom(() -> Blocks.MANGROVE_DOOR)),
    CHISELED_OAK_DOOR(door(BlockSetType.OAK, Blocks.OAK_DOOR)
            .cutFrom(() -> Blocks.OAK_DOOR)),
    CHISELED_SPRUCE_DOOR(door(BlockSetType.SPRUCE, Blocks.SPRUCE_DOOR)
            .cutFrom(() -> Blocks.SPRUCE_DOOR)),
    LEATHER_LINED_CHISELED_ACACIA_DOOR(door(BlockSetType.ACACIA, Blocks.ACACIA_DOOR)
            .recipe(() -> DecorRecipe.shapeless(1,
                    own("CHISELED_ACACIA_DOOR"), Items.LEATHER))),
    WHITE_CHISELED_BIRCH_DOOR(door(BlockSetType.BIRCH, Blocks.BIRCH_DOOR)
            .recipe(() -> DecorRecipe.shapeless(1,
                    own("CHISELED_BIRCH_DOOR"), Items.DYE.white())));

    private final DecorProperties properties;

    DoorDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    private static DecorProperties door(BlockSetType type, Block vanillaDoor) {
        return DecorMaterial.WOOD.props().door(type, vanillaDoor);
    }

    // Блок из этого же перечисления по имени: напрямую Java не даёт сослаться на константу, объявленную ниже
    private static Block own(String name) {
        return block(valueOf(name));
    }
}

package com.netut.sudustrial.decorative.block.standart;

import com.netut.sudustrial.action.GetVanillaColorfulBlocks;
import com.netut.sudustrial.concrete.ConcretePowderSlabBlock;
import com.netut.sudustrial.concrete.ConcretePowderStairBlock;
import com.netut.sudustrial.concrete.ConcretePowderVerticalSlabBlock;
import com.netut.sudustrial.concrete.ConcretePowderVerticalStairsBlock;
import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.block.standart.variant.DecorVariant;
import net.minecraft.world.item.DyeColor;

import static com.netut.sudustrial.action.GetVanillaColorfulBlocks.getVanillaConcrete;
import static com.netut.sudustrial.action.GetVanillaColorfulBlocks.getVanillaConcretePowder;
import static com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks.slab;
import static com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks.stairs;
import static com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks.verticalSlab;
import static com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks.verticalStairs;

/*
 * Варианты бетона и цемента. Кубы ванильные (vanillaBase), мод добавляет только формы.
 * Имя константы + суффикс варианта = id блока (WHITE_CONCRETE -> sudustrial:white_concrete_stairs).
 * Набор вариантов задаётся сразу для всех цветов в concrete() и powder().
 */
public enum ConcreteDecorBlock implements DecorEntry {
    // Бетон
    WHITE_CONCRETE(concrete(DyeColor.WHITE)),
    ORANGE_CONCRETE(concrete(DyeColor.ORANGE)),
    MAGENTA_CONCRETE(concrete(DyeColor.MAGENTA)),
    LIGHT_BLUE_CONCRETE(concrete(DyeColor.LIGHT_BLUE)),
    YELLOW_CONCRETE(concrete(DyeColor.YELLOW)),
    LIME_CONCRETE(concrete(DyeColor.LIME)),
    PINK_CONCRETE(concrete(DyeColor.PINK)),
    GRAY_CONCRETE(concrete(DyeColor.GRAY)),
    LIGHT_GRAY_CONCRETE(concrete(DyeColor.LIGHT_GRAY)),
    CYAN_CONCRETE(concrete(DyeColor.CYAN)),
    PURPLE_CONCRETE(concrete(DyeColor.PURPLE)),
    BLUE_CONCRETE(concrete(DyeColor.BLUE)),
    BROWN_CONCRETE(concrete(DyeColor.BROWN)),
    GREEN_CONCRETE(concrete(DyeColor.GREEN)),
    RED_CONCRETE(concrete(DyeColor.RED)),
    BLACK_CONCRETE(concrete(DyeColor.BLACK)),

    // Цемент: объявлен после бетона, потому что затвердевает в его блоки
    WHITE_CONCRETE_POWDER(powder(DyeColor.WHITE, WHITE_CONCRETE)),
    ORANGE_CONCRETE_POWDER(powder(DyeColor.ORANGE, ORANGE_CONCRETE)),
    MAGENTA_CONCRETE_POWDER(powder(DyeColor.MAGENTA, MAGENTA_CONCRETE)),
    LIGHT_BLUE_CONCRETE_POWDER(powder(DyeColor.LIGHT_BLUE, LIGHT_BLUE_CONCRETE)),
    YELLOW_CONCRETE_POWDER(powder(DyeColor.YELLOW, YELLOW_CONCRETE)),
    LIME_CONCRETE_POWDER(powder(DyeColor.LIME, LIME_CONCRETE)),
    PINK_CONCRETE_POWDER(powder(DyeColor.PINK, PINK_CONCRETE)),
    GRAY_CONCRETE_POWDER(powder(DyeColor.GRAY, GRAY_CONCRETE)),
    LIGHT_GRAY_CONCRETE_POWDER(powder(DyeColor.LIGHT_GRAY, LIGHT_GRAY_CONCRETE)),
    CYAN_CONCRETE_POWDER(powder(DyeColor.CYAN, CYAN_CONCRETE)),
    PURPLE_CONCRETE_POWDER(powder(DyeColor.PURPLE, PURPLE_CONCRETE)),
    BLUE_CONCRETE_POWDER(powder(DyeColor.BLUE, BLUE_CONCRETE)),
    BROWN_CONCRETE_POWDER(powder(DyeColor.BROWN, BROWN_CONCRETE)),
    GREEN_CONCRETE_POWDER(powder(DyeColor.GREEN, GREEN_CONCRETE)),
    RED_CONCRETE_POWDER(powder(DyeColor.RED, RED_CONCRETE)),
    BLACK_CONCRETE_POWDER(powder(DyeColor.BLACK, BLACK_CONCRETE));

    private final DecorProperties properties;

    ConcreteDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }

    private static DecorProperties concrete(DyeColor color) {
        return DecorMaterial.CONCRETE.props()
                .vanillaBase(getVanillaConcrete(color))
                .verticalSlab().verticalStairs();
    }

    private static DecorProperties powder(DyeColor color, ConcreteDecorBlock hard) {
        return DecorMaterial.SAND.props()
                .vanillaBase(getVanillaConcretePowder(color))
                .allVariants()
                // Во что затвердевает каждая форма. В 26.3 ступени и плиту заменить на ванильные
                .behavior(DecorVariant.STAIRS, (base, p) ->
                        new ConcretePowderStairBlock(GetVanillaColorfulBlocks.getVanillaConcreteStair(color), base.defaultBlockState(), p))
                .behavior(DecorVariant.SLAB, (base, p) ->
                        new ConcretePowderSlabBlock(GetVanillaColorfulBlocks.getVanillaConcreteSlab(color), p))
                .behavior(DecorVariant.VERTICAL_SLAB, (base, p) ->
                        new ConcretePowderVerticalSlabBlock(verticalSlab(hard), p))
                .behavior(DecorVariant.VERTICAL_STAIRS, (base, p) ->
                        new ConcretePowderVerticalStairsBlock(verticalStairs(hard), p));
    }
}

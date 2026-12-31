package com.netut.sudustrial.action;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class GetVanillaColorfulBlocks {
    public static Block getVanillaConcrete(DyeColor color) {
        return switch (color) {
            case WHITE -> Blocks.CONCRETE.white();
            case ORANGE -> Blocks.CONCRETE.orange();
            case MAGENTA -> Blocks.CONCRETE.magenta();
            case LIGHT_BLUE -> Blocks.CONCRETE.lightBlue();
            case YELLOW -> Blocks.CONCRETE.yellow();
            case LIME -> Blocks.CONCRETE.lime();
            case PINK -> Blocks.CONCRETE.pink();
            case GRAY -> Blocks.CONCRETE.gray();
            case LIGHT_GRAY -> Blocks.CONCRETE.lightGray();
            case CYAN -> Blocks.CONCRETE.cyan();
            case PURPLE -> Blocks.CONCRETE.purple();
            case BLUE -> Blocks.CONCRETE.blue();
            case BROWN -> Blocks.CONCRETE.brown();
            case GREEN -> Blocks.CONCRETE.green();
            case RED -> Blocks.CONCRETE.red();
            case BLACK -> Blocks.CONCRETE.black();
        };
    }

    public static Block getVanillaConcreteSlab(DyeColor color) {
        return switch (color) {
            case WHITE -> Blocks.CONCRETE_SLAB.white();
            case ORANGE -> Blocks.CONCRETE_SLAB.orange();
            case MAGENTA -> Blocks.CONCRETE_SLAB.magenta();
            case LIGHT_BLUE -> Blocks.CONCRETE_SLAB.lightBlue();
            case YELLOW -> Blocks.CONCRETE_SLAB.yellow();
            case LIME -> Blocks.CONCRETE_SLAB.lime();
            case PINK -> Blocks.CONCRETE_SLAB.pink();
            case GRAY -> Blocks.CONCRETE_SLAB.gray();
            case LIGHT_GRAY -> Blocks.CONCRETE_SLAB.lightGray();
            case CYAN -> Blocks.CONCRETE_SLAB.cyan();
            case PURPLE -> Blocks.CONCRETE_SLAB.purple();
            case BLUE -> Blocks.CONCRETE_SLAB.blue();
            case BROWN -> Blocks.CONCRETE_SLAB.brown();
            case GREEN -> Blocks.CONCRETE_SLAB.green();
            case RED -> Blocks.CONCRETE_SLAB.red();
            case BLACK -> Blocks.CONCRETE_SLAB.black();
        };
    }

    public static Block getVanillaConcreteStair(DyeColor color) {
        return switch (color) {
            case WHITE -> Blocks.CONCRETE_STAIRS.white();
            case ORANGE -> Blocks.CONCRETE_STAIRS.orange();
            case MAGENTA -> Blocks.CONCRETE_STAIRS.magenta();
            case LIGHT_BLUE -> Blocks.CONCRETE_STAIRS.lightBlue();
            case YELLOW -> Blocks.CONCRETE_STAIRS.yellow();
            case LIME -> Blocks.CONCRETE_STAIRS.lime();
            case PINK -> Blocks.CONCRETE_STAIRS.pink();
            case GRAY -> Blocks.CONCRETE_STAIRS.gray();
            case LIGHT_GRAY -> Blocks.CONCRETE_STAIRS.lightGray();
            case CYAN -> Blocks.CONCRETE_STAIRS.cyan();
            case PURPLE -> Blocks.CONCRETE_STAIRS.purple();
            case BLUE -> Blocks.CONCRETE_STAIRS.blue();
            case BROWN -> Blocks.CONCRETE_STAIRS.brown();
            case GREEN -> Blocks.CONCRETE_STAIRS.green();
            case RED -> Blocks.CONCRETE_STAIRS.red();
            case BLACK -> Blocks.CONCRETE_STAIRS.black();
        };
    }

    public static Block getVanillaConcretePowder(DyeColor color) {
        return switch (color) {
            case WHITE -> Blocks.CONCRETE_POWDER.white();
            case ORANGE -> Blocks.CONCRETE_POWDER.orange();
            case MAGENTA -> Blocks.CONCRETE_POWDER.magenta();
            case LIGHT_BLUE -> Blocks.CONCRETE_POWDER.lightBlue();
            case YELLOW -> Blocks.CONCRETE_POWDER.yellow();
            case LIME -> Blocks.CONCRETE_POWDER.lime();
            case PINK -> Blocks.CONCRETE_POWDER.pink();
            case GRAY -> Blocks.CONCRETE_POWDER.gray();
            case LIGHT_GRAY -> Blocks.CONCRETE_POWDER.lightGray();
            case CYAN -> Blocks.CONCRETE_POWDER.cyan();
            case PURPLE -> Blocks.CONCRETE_POWDER.purple();
            case BLUE -> Blocks.CONCRETE_POWDER.blue();
            case BROWN -> Blocks.CONCRETE_POWDER.brown();
            case GREEN -> Blocks.CONCRETE_POWDER.green();
            case RED -> Blocks.CONCRETE_POWDER.red();
            case BLACK -> Blocks.CONCRETE_POWDER.black();
        };
    }

    public static Block getVanillaCarpet(DyeColor color){
        return switch(color){
            case WHITE -> Blocks.CARPET.white();
            case ORANGE -> Blocks.CARPET.orange();
            case MAGENTA -> Blocks.CARPET.magenta();
            case LIGHT_BLUE -> Blocks.CARPET.lightBlue();
            case YELLOW -> Blocks.CARPET.yellow();
            case LIME -> Blocks.CARPET.lime();
            case PINK -> Blocks.CARPET.pink();
            case GRAY -> Blocks.CARPET.gray();
            case LIGHT_GRAY -> Blocks.CARPET.lightGray();
            case CYAN -> Blocks.CARPET.cyan();
            case PURPLE -> Blocks.CARPET.purple();
            case BLUE -> Blocks.CARPET.blue();
            case BROWN -> Blocks.CARPET.brown();
            case GREEN -> Blocks.CARPET.green();
            case RED -> Blocks.CARPET.red();
            case BLACK -> Blocks.CARPET.black();
        };
    }

    public static Block getVanillaWool(DyeColor color){
        return switch(color){
            case WHITE -> Blocks.WOOL.white();
            case ORANGE -> Blocks.WOOL.orange();
            case MAGENTA -> Blocks.WOOL.magenta();
            case LIGHT_BLUE -> Blocks.WOOL.lightBlue();
            case YELLOW -> Blocks.WOOL.yellow();
            case LIME -> Blocks.WOOL.lime();
            case PINK -> Blocks.WOOL.pink();
            case GRAY -> Blocks.WOOL.gray();
            case LIGHT_GRAY -> Blocks.WOOL.lightGray();
            case CYAN -> Blocks.WOOL.cyan();
            case PURPLE -> Blocks.WOOL.purple();
            case BLUE -> Blocks.WOOL.blue();
            case BROWN -> Blocks.WOOL.brown();
            case GREEN -> Blocks.WOOL.green();
            case RED -> Blocks.WOOL.red();
            case BLACK -> Blocks.WOOL.black();
        };
    }

    public static Block getVanillaGlazedTerracotta(DyeColor color){
        return switch(color){
            case WHITE -> Blocks.GLAZED_TERRACOTTA.white();
            case ORANGE -> Blocks.GLAZED_TERRACOTTA.orange();
            case MAGENTA -> Blocks.GLAZED_TERRACOTTA.magenta();
            case LIGHT_BLUE -> Blocks.GLAZED_TERRACOTTA.lightBlue();
            case YELLOW -> Blocks.GLAZED_TERRACOTTA.yellow();
            case LIME -> Blocks.GLAZED_TERRACOTTA.lime();
            case PINK -> Blocks.GLAZED_TERRACOTTA.pink();
            case GRAY -> Blocks.GLAZED_TERRACOTTA.gray();
            case LIGHT_GRAY -> Blocks.GLAZED_TERRACOTTA.lightGray();
            case CYAN -> Blocks.GLAZED_TERRACOTTA.cyan();
            case PURPLE -> Blocks.GLAZED_TERRACOTTA.purple();
            case BLUE -> Blocks.GLAZED_TERRACOTTA.blue();
            case BROWN -> Blocks.GLAZED_TERRACOTTA.brown();
            case GREEN -> Blocks.GLAZED_TERRACOTTA.green();
            case RED -> Blocks.GLAZED_TERRACOTTA.red();
            case BLACK -> Blocks.GLAZED_TERRACOTTA.black();
        };
    }

    public static Block getVanillaDyedTerracotta(DyeColor color){
        return switch(color){
            case WHITE -> Blocks.DYED_TERRACOTTA.white();
            case ORANGE -> Blocks.DYED_TERRACOTTA.orange();
            case MAGENTA -> Blocks.DYED_TERRACOTTA.magenta();
            case LIGHT_BLUE -> Blocks.DYED_TERRACOTTA.lightBlue();
            case YELLOW -> Blocks.DYED_TERRACOTTA.yellow();
            case LIME -> Blocks.DYED_TERRACOTTA.lime();
            case PINK -> Blocks.DYED_TERRACOTTA.pink();
            case GRAY -> Blocks.DYED_TERRACOTTA.gray();
            case LIGHT_GRAY -> Blocks.DYED_TERRACOTTA.lightGray();
            case CYAN -> Blocks.DYED_TERRACOTTA.cyan();
            case PURPLE -> Blocks.DYED_TERRACOTTA.purple();
            case BLUE -> Blocks.DYED_TERRACOTTA.blue();
            case BROWN -> Blocks.DYED_TERRACOTTA.brown();
            case GREEN -> Blocks.DYED_TERRACOTTA.green();
            case RED -> Blocks.DYED_TERRACOTTA.red();
            case BLACK -> Blocks.DYED_TERRACOTTA.black();
        };
    }

    public static Block getVanillaStainedGlass(DyeColor color){
        return switch(color){
            case WHITE -> Blocks.STAINED_GLASS.white();
            case ORANGE -> Blocks.STAINED_GLASS.orange();
            case MAGENTA -> Blocks.STAINED_GLASS.magenta();
            case LIGHT_BLUE -> Blocks.STAINED_GLASS.lightBlue();
            case YELLOW -> Blocks.STAINED_GLASS.yellow();
            case LIME -> Blocks.STAINED_GLASS.lime();
            case PINK -> Blocks.STAINED_GLASS.pink();
            case GRAY -> Blocks.STAINED_GLASS.gray();
            case LIGHT_GRAY -> Blocks.STAINED_GLASS.lightGray();
            case CYAN -> Blocks.STAINED_GLASS.cyan();
            case PURPLE -> Blocks.STAINED_GLASS.purple();
            case BLUE -> Blocks.STAINED_GLASS.blue();
            case BROWN -> Blocks.STAINED_GLASS.brown();
            case GREEN -> Blocks.STAINED_GLASS.green();
            case RED -> Blocks.STAINED_GLASS.red();
            case BLACK -> Blocks.STAINED_GLASS.black();
        };
    }

    public static Block getVanillaDyedShulkerBox(DyeColor color){
        return switch(color){
            case WHITE -> Blocks.DYED_SHULKER_BOX.white();
            case ORANGE -> Blocks.DYED_SHULKER_BOX.orange();
            case MAGENTA -> Blocks.DYED_SHULKER_BOX.magenta();
            case LIGHT_BLUE -> Blocks.DYED_SHULKER_BOX.lightBlue();
            case YELLOW -> Blocks.DYED_SHULKER_BOX.yellow();
            case LIME -> Blocks.DYED_SHULKER_BOX.lime();
            case PINK -> Blocks.DYED_SHULKER_BOX.pink();
            case GRAY -> Blocks.DYED_SHULKER_BOX.gray();
            case LIGHT_GRAY -> Blocks.DYED_SHULKER_BOX.lightGray();
            case CYAN -> Blocks.DYED_SHULKER_BOX.cyan();
            case PURPLE -> Blocks.DYED_SHULKER_BOX.purple();
            case BLUE -> Blocks.DYED_SHULKER_BOX.blue();
            case BROWN -> Blocks.DYED_SHULKER_BOX.brown();
            case GREEN -> Blocks.DYED_SHULKER_BOX.green();
            case RED -> Blocks.DYED_SHULKER_BOX.red();
            case BLACK -> Blocks.DYED_SHULKER_BOX.black();
        };
    }

    public static Block getVanillaBed(DyeColor color){
        return switch(color){
            case WHITE -> Blocks.BED.white();
            case ORANGE -> Blocks.BED.orange();
            case MAGENTA -> Blocks.BED.magenta();
            case LIGHT_BLUE -> Blocks.BED.lightBlue();
            case YELLOW -> Blocks.BED.yellow();
            case LIME -> Blocks.BED.lime();
            case PINK -> Blocks.BED.pink();
            case GRAY -> Blocks.BED.gray();
            case LIGHT_GRAY -> Blocks.BED.lightGray();
            case CYAN -> Blocks.BED.cyan();
            case PURPLE -> Blocks.BED.purple();
            case BLUE -> Blocks.BED.blue();
            case BROWN -> Blocks.BED.brown();
            case GREEN -> Blocks.BED.green();
            case RED -> Blocks.BED.red();
            case BLACK -> Blocks.BED.black();
        };
    }

    public static Block getVanillaStainedGlassPane(DyeColor color){
        return switch(color){
            case WHITE -> Blocks.STAINED_GLASS_PANE.white();
            case ORANGE -> Blocks.STAINED_GLASS_PANE.orange();
            case MAGENTA -> Blocks.STAINED_GLASS_PANE.magenta();
            case LIGHT_BLUE -> Blocks.STAINED_GLASS_PANE.lightBlue();
            case YELLOW -> Blocks.STAINED_GLASS_PANE.yellow();
            case LIME -> Blocks.STAINED_GLASS_PANE.lime();
            case PINK -> Blocks.STAINED_GLASS_PANE.pink();
            case GRAY -> Blocks.STAINED_GLASS_PANE.gray();
            case LIGHT_GRAY -> Blocks.STAINED_GLASS_PANE.lightGray();
            case CYAN -> Blocks.STAINED_GLASS_PANE.cyan();
            case PURPLE -> Blocks.STAINED_GLASS_PANE.purple();
            case BLUE -> Blocks.STAINED_GLASS_PANE.blue();
            case BROWN -> Blocks.STAINED_GLASS_PANE.brown();
            case GREEN -> Blocks.STAINED_GLASS_PANE.green();
            case RED -> Blocks.STAINED_GLASS_PANE.red();
            case BLACK -> Blocks.STAINED_GLASS_PANE.black();
        };
    }
}

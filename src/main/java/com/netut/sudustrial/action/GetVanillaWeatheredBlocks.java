package com.netut.sudustrial.action;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WeatheringCopper.WeatherState;

public class GetVanillaWeatheredBlocks {
    public static Block getVanillaCopperBlock(WeatherState state, boolean waxed) {
        return waxed ? Blocks.COPPER_BLOCK.waxed().pick(state) : Blocks.COPPER_BLOCK.weathering().pick(state);
    }

    public static Block getVanillaChiseledCopperBlock(WeatherState state, boolean waxed) {
        return waxed ? Blocks.CHISELED_COPPER.waxed().pick(state) : Blocks.CHISELED_COPPER.weathering().pick(state);
    }

    public static Block getVanillaCutCopperBlock(WeatherState state, boolean waxed) {
        return waxed ? Blocks.CUT_COPPER.waxed().pick(state) : Blocks.CUT_COPPER.weathering().pick(state);
    }

    public static Block getVanillaCutCopperSlab(WeatherState state, boolean waxed) {
        return waxed ? Blocks.CUT_COPPER_SLAB.waxed().pick(state) : Blocks.CUT_COPPER_SLAB.weathering().pick(state);
    }

    public static Block getVanillaCutCopperStairs(WeatherState state, boolean waxed) {
        return waxed ? Blocks.CUT_COPPER_STAIRS.waxed().pick(state) : Blocks.CUT_COPPER_STAIRS.weathering().pick(state);
    }

    public static Block getVanillaCopperGrate(WeatherState state, boolean waxed) {
        return waxed ? Blocks.COPPER_GRATE.waxed().pick(state) : Blocks.COPPER_GRATE.weathering().pick(state);
    }

    public static Block getVanillaCopperBulb(WeatherState state, boolean waxed) {
        return waxed ? Blocks.COPPER_BULB.waxed().pick(state) : Blocks.COPPER_BULB.weathering().pick(state);
    }

    public static Block getVanillaCopperDoor(WeatherState state, boolean waxed) {
        return waxed ? Blocks.COPPER_DOOR.waxed().pick(state) : Blocks.COPPER_DOOR.weathering().pick(state);
    }

    public static Block getVanillaCopperTrapdoor(WeatherState state, boolean waxed) {
        return waxed ? Blocks.COPPER_TRAPDOOR.waxed().pick(state) : Blocks.COPPER_TRAPDOOR.weathering().pick(state);
    }

    public static Block getVanillaCopperChain(WeatherState state, boolean waxed) {
        return waxed ? Blocks.COPPER_CHAIN.waxed().pick(state) : Blocks.COPPER_CHAIN.weathering().pick(state);
    }

    public static Block getVanillaCopperChest(WeatherState state, boolean waxed) {
        return waxed ? Blocks.COPPER_CHEST.waxed().pick(state) : Blocks.COPPER_CHEST.weathering().pick(state);
    }

    public static Block getVanillaCopperLantern(WeatherState state, boolean waxed) {
        return waxed ? Blocks.COPPER_LANTERN.waxed().pick(state) : Blocks.COPPER_LANTERN.weathering().pick(state);
    }

    public static Block getVanillaCopperGolemStatue(WeatherState state, boolean waxed) {
        return waxed ? Blocks.COPPER_GOLEM_STATUE.waxed().pick(state) : Blocks.COPPER_GOLEM_STATUE.weathering().pick(state);
    }

    public static Block getVanillaLightningRod(WeatherState state, boolean waxed) {
        return waxed ? Blocks.LIGHTNING_ROD.waxed().pick(state) : Blocks.LIGHTNING_ROD.weathering().pick(state);
    }
}

package com.netut.sudustrial.register.creative_tabs.tab.decor;

import com.netut.sudustrial.decorative.block.standart.TileDecorBlock;
import com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks;
import com.netut.sudustrial.register.creative_tabs.ModCreativeTabs;
import com.netut.sudustrial.register.creative_tabs.tab.RegisterDecorTabs;
import net.minecraft.world.item.CreativeModeTab;

public class RegisterTileTab {
    public static final CreativeModeTab TILE_TAB = ModCreativeTabs.registry("tile_tab", "tile_tab.sudustrial",
            () -> RegisterDecorBlocks.block(TileDecorBlock.AQUAMARINE_TILES),
            output -> {
                RegisterDecorTabs.addByShape(output, TileDecorBlock.values());
            });

    private RegisterTileTab() {}

    public static void register() {}
}

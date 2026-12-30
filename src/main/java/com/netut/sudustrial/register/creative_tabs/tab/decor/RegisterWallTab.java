package com.netut.sudustrial.register.creative_tabs.tab.decor;

import com.netut.sudustrial.decorative.block.standart.DoorDecorBlock;
import com.netut.sudustrial.decorative.block.standart.PlasterDecorBlock;
import com.netut.sudustrial.decorative.block.standart.WallpaperDecorBlock;
import com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks;
import com.netut.sudustrial.register.creative_tabs.ModCreativeTabs;
import com.netut.sudustrial.register.creative_tabs.tab.RegisterDecorTabs;
import net.minecraft.world.item.CreativeModeTab;

public class RegisterWallTab {
    public static final CreativeModeTab WALL_TAB = ModCreativeTabs.registry("wall_tab", "wall_tab.sudustrial",
            () -> RegisterDecorBlocks.block(WallpaperDecorBlock.GREEN_WALLPAPER),
            output -> {
                RegisterDecorTabs.addByShape(output, WallpaperDecorBlock.values());
                RegisterDecorTabs.addByShape(output, PlasterDecorBlock.values());
                RegisterDecorTabs.addByShape(output, DoorDecorBlock.values());
            });

    private RegisterWallTab() {}

    public static void register() {}
}

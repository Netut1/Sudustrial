package com.netut.sudustrial.register.creative_tabs.tab.decor;

import com.netut.sudustrial.decorative.block.standart.BrickDecorBlock;
import com.netut.sudustrial.decorative.block.standart.StoneDecorBlock;
import com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks;
import com.netut.sudustrial.register.creative_tabs.ModCreativeTabs;
import com.netut.sudustrial.register.creative_tabs.tab.RegisterDecorTabs;
import net.minecraft.world.item.CreativeModeTab;

public class RegisterStoneTab {
    public static final CreativeModeTab STONE_TAB = ModCreativeTabs.registry("stone_tab", "stone_tab.sudustrial",
        () -> RegisterDecorBlocks.block(BrickDecorBlock.RED_SOVIET_BRICKS),
        output -> {
            RegisterDecorTabs.addByShape(output, StoneDecorBlock.values());
            RegisterDecorTabs.addByShape(output, BrickDecorBlock.values());
        });

    private RegisterStoneTab() {}

    public static void register() {}
}

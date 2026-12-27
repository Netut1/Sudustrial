package com.netut.sudustrial.register.creative_tabs.tab.decor;

import com.netut.sudustrial.decorative.block.standart.LinoleumDecorBlock;
import com.netut.sudustrial.decorative.block.standart.WoodDecorBlock;
import com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks;
import com.netut.sudustrial.register.creative_tabs.ModCreativeTabs;
import com.netut.sudustrial.register.creative_tabs.tab.RegisterDecorTabs;
import net.minecraft.world.item.CreativeModeTab;

public class RegisterFloorTab {
    public static final CreativeModeTab FLOOR_TAB = ModCreativeTabs.registry("floor_tab", "floor_tab.sudustrial",
            () -> RegisterDecorBlocks.block(WoodDecorBlock.HERRINGBONE_OAK_PLANKS),
            output -> {
                RegisterDecorTabs.addByShape(output, WoodDecorBlock.values());
                RegisterDecorTabs.addByShape(output, LinoleumDecorBlock.values());
            });

    private RegisterFloorTab() {}

    public static void register() {}
}

package com.netut.sudustrial.register.creative_tabs.tab.decor;

import com.netut.sudustrial.decorative.block.standart.IndustrialDecorBlock;
import com.netut.sudustrial.decorative.block.standart.RoadDecorBlock;
import com.netut.sudustrial.register.block.decorative.po_2.RegisterPO_2Fence;
import com.netut.sudustrial.register.creative_tabs.ModCreativeTabs;
import com.netut.sudustrial.register.creative_tabs.tab.RegisterDecorTabs;
import net.minecraft.world.item.CreativeModeTab;

public class RegisterDecorativeTab {
    public static final CreativeModeTab ROAD_TAB = ModCreativeTabs.registry("decorative_tab", "soviet_architecture_tab.sudustrial",
            () -> RegisterPO_2Fence.PO_2_PANEL_ITEM,
            output -> {
                output.accept(RegisterPO_2Fence.PO_2_PANEL_ITEM);
                RegisterDecorTabs.addByShape(output, RoadDecorBlock.values());
                RegisterDecorTabs.addByShape(output, IndustrialDecorBlock.values());
            });

    private RegisterDecorativeTab() {}

    public static void register() {}
}

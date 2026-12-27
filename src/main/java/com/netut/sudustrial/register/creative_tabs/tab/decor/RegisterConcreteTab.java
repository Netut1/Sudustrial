package com.netut.sudustrial.register.creative_tabs.tab.decor;

import com.netut.sudustrial.decorative.block.standart.ConcreteDecorBlock;
import com.netut.sudustrial.decorative.block.standart.WornConcreteDecorBlock;
import com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks;
import com.netut.sudustrial.register.creative_tabs.ModCreativeTabs;
import com.netut.sudustrial.register.creative_tabs.tab.*;
import net.minecraft.world.item.CreativeModeTab;

public class RegisterConcreteTab {
    public static final CreativeModeTab CONCRETE_TAB = ModCreativeTabs.registry("sudustrial_concrete_tab", "concrete_tab.sudustrial",
            () -> RegisterDecorBlocks.variants(ConcreteDecorBlock.WHITE_CONCRETE).getFirst(),
            output -> {
                RegisterDecorTabs.addByShape(output, ConcreteDecorBlock.values());
                RegisterDecorTabs.addByShape(output, WornConcreteDecorBlock.values());
            });

    private RegisterConcreteTab() {}

    public static void register() {}
}

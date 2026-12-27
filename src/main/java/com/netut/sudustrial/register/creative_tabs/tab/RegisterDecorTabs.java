package com.netut.sudustrial.register.creative_tabs.tab;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.standart.variant.DecorVariant;
import com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks;
import com.netut.sudustrial.register.creative_tabs.tab.decor.*;
import net.minecraft.world.item.CreativeModeTab;

public final class RegisterDecorTabs {
    private RegisterDecorTabs() {}

    public static void register() {
        RegisterConcreteTab.register();
        RegisterTileTab.register();
        RegisterFloorTab.register();
        RegisterWallTab.register();
        RegisterDecorativeTab.register();
        RegisterStoneTab.register();
    }

    public static void addByShape(CreativeModeTab.Output output, DecorEntry[] entries) {
        for (DecorEntry entry : entries) {
            if (entry.properties().vanillaBase() == null) {
                output.accept(RegisterDecorBlocks.block(entry));
            }
        }
        for (DecorVariant variant : DecorVariant.values()) {
            for (DecorEntry entry : entries) {
                if (entry.has(variant)) {
                    output.accept(RegisterDecorBlocks.variant(entry, variant));
                }
            }
        }
    }
}

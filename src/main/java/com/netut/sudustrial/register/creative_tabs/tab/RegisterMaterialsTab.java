package com.netut.sudustrial.register.creative_tabs.tab;

import com.netut.sudustrial.decorative.item.standart.MaterialItem;
import com.netut.sudustrial.register.creative_tabs.ModCreativeTabs;
import com.netut.sudustrial.register.item.decorative.RegisterDecorItems;
import net.minecraft.world.item.CreativeModeTab;

public class RegisterMaterialsTab {
    public static final CreativeModeTab MATERIALS_TAB = ModCreativeTabs.registry("materials_tab", "materials_tab.sudustrial",
            () -> RegisterDecorItems.get(MaterialItem.BLUE_BRICK),
            output -> {
                for (MaterialItem material : MaterialItem.values()) {
                    output.accept(RegisterDecorItems.get(material));
                }
            });

    private RegisterMaterialsTab() {}

    public static void register() {}
}

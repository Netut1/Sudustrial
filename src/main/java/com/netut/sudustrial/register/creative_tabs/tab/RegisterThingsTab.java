package com.netut.sudustrial.register.creative_tabs.tab;

import com.netut.sudustrial.decorative.item.standart.MoneyItem;
import com.netut.sudustrial.register.block.potion_cauldron.RegisterPotionCauldron;
import com.netut.sudustrial.register.creative_tabs.ModCreativeTabs;
import com.netut.sudustrial.register.item.decorative.RegisterDecorItems;
import net.minecraft.world.item.CreativeModeTab;

public class RegisterThingsTab {
    public static final CreativeModeTab THINGS_TAB = ModCreativeTabs.registry("things_tab", "things_tab.sudustrial",
            () -> RegisterPotionCauldron.POTION_CAULDRON_ITEM,
            output -> {
                output.accept(RegisterPotionCauldron.POTION_CAULDRON_ITEM);
                for (MoneyItem money : MoneyItem.values()) {
                    output.accept(RegisterDecorItems.get(money));
                }
            });

    private RegisterThingsTab() {}

    public static void register() {}
}

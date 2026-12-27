package com.netut.sudustrial.register.creative_tabs.tab;

import com.netut.sudustrial.register.block.potion_cauldron.RegisterPotionCauldron;
import com.netut.sudustrial.register.creative_tabs.ModCreativeTabs;
import com.netut.sudustrial.register.item.nuclear_antidote.RegisterNuclearAntidote;
import net.minecraft.world.item.CreativeModeTab;

public class RegisterPotionAndFoodTab {
    public static final CreativeModeTab PotionFoodTab = ModCreativeTabs.registry("sudustrial_potion_and_food_tab", "poison_and_food_tab.sudustrial",
            () -> RegisterPotionCauldron.POTION_CAULDRON_ITEM,
            output -> {
                output.accept(RegisterNuclearAntidote.NUCLEAR_ANTIDOTE);
                output.accept(RegisterPotionCauldron.POTION_CAULDRON_ITEM);
            });

    public static void register() {}
}

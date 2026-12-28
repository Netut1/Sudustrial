package com.netut.sudustrial.register.creative_tabs.tab;

import com.netut.sudustrial.decorative.item.standart.FoodItem;
import com.netut.sudustrial.register.creative_tabs.ModCreativeTabs;
import com.netut.sudustrial.register.item.decorative.RegisterDecorItems;
import net.minecraft.world.item.CreativeModeTab;

public class RegisterPotionAndFoodTab {
    public static final CreativeModeTab PotionFoodTab = ModCreativeTabs.registry("sudustrial_potion_and_food_tab", "poison_and_food_tab.sudustrial",
            () -> RegisterDecorItems.get(FoodItem.NUCLEAR_ANTIDOTE),
            output -> {
                for (FoodItem food : FoodItem.values()) {
                    output.accept(RegisterDecorItems.get(food));
                }
            });

    public static void register() {}
}

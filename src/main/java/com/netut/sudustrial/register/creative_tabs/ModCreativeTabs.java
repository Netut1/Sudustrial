package com.netut.sudustrial.register.creative_tabs;

import com.netut.sudustrial.Sudustrial;
import com.netut.sudustrial.register.creative_tabs.tab.*;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModCreativeTabs {
    public static void register() {
        RegisterTntTab.register();
        RegisterPotionAndFoodTab.register();
        RegisterThingsTab.register();
        RegisterMaterialsTab.register();
        RegisterDecorTabs.register();
    }

    public static CreativeModeTab registry(String key, String title, Supplier<ItemLike> icon, Consumer<CreativeModeTab.Output> items) {
        CreativeModeTab tab = FabricCreativeModeTab.builder()
                .icon(() -> new ItemStack(icon.get()))
                .title(Component.translatable(title))
                .displayItems((displayParameters, output) -> items.accept(output))
                .build();
        ResourceKey<CreativeModeTab> tabKey = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(Sudustrial.MOD_ID, key));
        return Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, tabKey, tab);
    }
}

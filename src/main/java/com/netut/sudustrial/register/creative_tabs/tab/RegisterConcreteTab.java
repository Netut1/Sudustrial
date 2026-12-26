package com.netut.sudustrial.register.creative_tabs.tab;

import com.netut.sudustrial.Sudustrial;
import com.netut.sudustrial.decorative.standart.ConcreteDecorBlock;
import com.netut.sudustrial.decorative.standart.variant.DecorVariant;
import com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class RegisterConcreteTab {
    public static final ResourceKey<CreativeModeTab> CONCRETE_TAB_KEY = ResourceKey.create(
            Registries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Sudustrial.MOD_ID, "sudustrial_concrete_tab")
    );

    public static final CreativeModeTab CONCRETE_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(RegisterDecorBlocks.variants(ConcreteDecorBlock.WHITE_CONCRETE).getFirst()))
            .title(Component.translatable("concrete_tab.sudustrial"))
            .displayItems((displayParameters, output) -> {
                // Группами по форме: все ступени (бетон, затем цемент), все плиты и так далее
                for (DecorVariant variant : DecorVariant.values()) {
                    for (ConcreteDecorBlock entry : ConcreteDecorBlock.values()) {
                        if (entry.has(variant)) {
                            output.accept(RegisterDecorBlocks.variant(entry, variant));
                        }
                    }
                }
            })
            .build();

    public static void register() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CONCRETE_TAB_KEY, CONCRETE_TAB);
    }
}

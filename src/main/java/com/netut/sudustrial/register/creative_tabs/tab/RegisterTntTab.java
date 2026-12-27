package com.netut.sudustrial.register.creative_tabs.tab;

import com.netut.sudustrial.register.creative_tabs.ModCreativeTabs;
import com.netut.sudustrial.tnt.type.block.*;
import com.netut.sudustrial.tnt.type.item.CoreItemType;
import com.netut.sudustrial.register.block.nuclear_block.RegisterNuclearCore;
import com.netut.sudustrial.register.block.tnt.*;
import com.netut.sudustrial.register.item.core.RegisterCore;
import net.minecraft.world.item.CreativeModeTab;

public class RegisterTntTab {

    public static final CreativeModeTab SUDUSTRIAL_TNT_TAB = ModCreativeTabs.registry("sudustrial_tnt_tab", "tnt_tab.sudustrial",
            () -> RegisterTnt.TNT_ITEMS.get(TntType.STANDARD_TIER_2),
            output -> {
                for (TntType type : TntType.values()) {
                    output.accept(RegisterTnt.TNT_ITEMS.get(type));
                }
                for (ElementalTntType type : ElementalTntType.values()) {
                    output.accept(RegisterElementalTnt.ELEMENTAL_TNT_ITEMS.get(type));
                }
                for (SpawnerTntType type : SpawnerTntType.values()) {
                    output.accept(RegisterSpawnerTnt.SPAWNER_TNT_ITEMS.get(type));
                }
                for (EffectTntType type : EffectTntType.values()) {
                    output.accept(RegisterEffectTnt.EFFECT_TNT_ITEMS.get(type));
                }
                for (MiningTntType type : MiningTntType.values()) {
                    output.accept(RegisterMiningTnt.MINING_TNT_ITEMS.get(type));
                }
                for (NuclearTntType type : NuclearTntType.values()) {
                    output.accept(RegisterNuclearTnt.NUCLEAR_TNT_ITEMS.get(type));
                }
                for (CoreItemType type : CoreItemType.values()) {
                    output.accept(RegisterCore.CORE_ITEMS.get(type));
                }
                output.accept(RegisterNuclearCore.NUCLEAR_CORE_ITEM);
            });

    public static void register() {}
}

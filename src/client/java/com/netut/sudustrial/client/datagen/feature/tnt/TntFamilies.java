package com.netut.sudustrial.client.datagen.feature.tnt;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.List;

final class TntFamilies {
    private TntFamilies() {}

    record Family(String id, Item ingredient) {
        String base() {
            return id + "_tnt";
        }
    }

    static final List<Family> ALL = List.of(
            new Family("bee", Items.POPPY),
            new Family("blindness", Items.COAL),
            new Family("chicken", Items.EGG),
            new Family("cow", Items.LEATHER),
            new Family("creeper", Items.GUNPOWDER),
            new Family("earth", Items.DIRT),
            new Family("electric", Items.REDSTONE),
            new Family("ender", Items.ENDER_PEARL),
            new Family("fire_resistance", Items.MAGMA_BLOCK),
            new Family("fire", Items.NETHERRACK),
            new Family("harm", Items.GLOWSTONE_DUST),
            new Family("healing", Items.MELON_SLICE),
            new Family("ice", Items.SNOWBALL),
            new Family("invisibility", Items.GLASS_PANE),
            new Family("jump_boost", Items.SLIME_BALL),
            new Family("levitation", Items.PAPER),
            new Family("massive", Items.COBBLESTONE),
            new Family("mining_column", Items.GOLD_NUGGET),
            new Family("mining_sphere", Items.IRON_NUGGET),
            new Family("night_vision", Items.CARROT),
            new Family("ocean", Items.GRAVEL),
            new Family("pig", Items.PORKCHOP),
            new Family("piglin_brute", Items.NETHER_BRICK),
            new Family("poison", Items.POTATO),
            new Family("regeneration", Items.SWEET_BERRIES),
            new Family("sculk", Items.SCULK_VEIN),
            new Family("sheep", Items.WOOL.white()),
            new Family("shulker", Items.END_STONE),
            new Family("slow_falling", Items.WHEAT),
            new Family("slowness", Items.STRING),
            new Family("speed", Items.SUGAR),
            new Family("strength", Items.APPLE),
            new Family("swamp", Items.VINE),
            new Family("turtle_master", Items.SAND),
            new Family("water_breathing", Items.KELP),
            new Family("weakness", Items.BONE_MEAL),
            new Family("wither", Items.SOUL_SAND),
            new Family("wood", Items.STICK),
            new Family("zombie", Items.ROTTEN_FLESH)
    );
}

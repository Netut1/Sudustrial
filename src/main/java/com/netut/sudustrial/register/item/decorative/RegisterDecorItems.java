package com.netut.sudustrial.register.item.decorative;

import com.netut.sudustrial.Sudustrial;
import com.netut.sudustrial.decorative.item.ItemCatalog;
import com.netut.sudustrial.decorative.item.ItemEntry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.LinkedHashMap;
import java.util.Map;

public final class RegisterDecorItems {
    private static final Map<ItemEntry, Item> ITEMS = new LinkedHashMap<>();

    private RegisterDecorItems() {
    }

    public static void register() {
        for (ItemEntry entry : ItemCatalog.all()) {
            Identifier id = Identifier.fromNamespaceAndPath(Sudustrial.MOD_ID, entry.id());
            ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
            Item item = entry.properties().create(entry, new Item.Properties().setId(key));
            ITEMS.put(entry, Registry.register(BuiltInRegistries.ITEM, key, item));
        }
    }

    public static Item get(ItemEntry entry) {
        Item item = ITEMS.get(entry);
        if (item == null) {
            throw new IllegalStateException("Item " + entry.name() + " is not registered yet");
        }
        return item;
    }
}

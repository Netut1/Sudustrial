package com.netut.sudustrial.register.block.decorative.classic;

import com.netut.sudustrial.Sudustrial;
import com.netut.sudustrial.decorative.DecorCatalog;
import com.netut.sudustrial.decorative.DecorEntry;
import com.netut.sudustrial.decorative.DecorProperties;
import com.netut.sudustrial.decorative.standart.rotation.DecorRotatedBlock;
import com.netut.sudustrial.decorative.standart.rotation.DecorRotation;
import com.netut.sudustrial.decorative.standart.variant.DecorVariant;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

public final class RegisterDecorBlocks {
    private static final Map<DecorEntry, Block> BASE = new LinkedHashMap<>();
    private static final Map<DecorEntry, Map<DecorVariant, Block>> VARIANTS = new LinkedHashMap<>();

    private RegisterDecorBlocks() {}

    public static void register() {
        for (DecorEntry entry : DecorCatalog.all()) {
            DecorProperties properties = entry.properties();
            properties.validate(entry);

            Block base = register(entry.id(), baseFactory(properties), properties.blockProperties());
            BASE.put(entry, base);

            Map<DecorVariant, Block> variants = new EnumMap<>(DecorVariant.class);
            for (DecorVariant variant : properties.variants()) {
                variants.put(variant, register(entry.id() + variant.suffix(),
                        p -> variant.create(base, p),
                        variant.properties(base)));
            }
            VARIANTS.put(entry, variants);
        }
    }

    public static Block block(DecorEntry entry) {
        return require(BASE.get(entry), entry, "block");
    }

    public static Block variant(DecorEntry entry, DecorVariant variant) {
        Map<DecorVariant, Block> variants = VARIANTS.get(entry);
        return require(variants == null ? null : variants.get(variant), entry, variant.name().toLowerCase());
    }

    public static Block stairs(DecorEntry entry) {
        return variant(entry, DecorVariant.STAIRS);
    }

    public static Block slab(DecorEntry entry) {
        return variant(entry, DecorVariant.SLAB);
    }

    public static List<Block> all(DecorEntry entry) {
        List<Block> result = new ArrayList<>();
        result.add(block(entry));
        for (DecorVariant variant : entry.properties().variants()) {
            result.add(variant(entry, variant));
        }
        return result;
    }

    private static Function<BlockBehaviour.Properties, ? extends Block> baseFactory(DecorProperties properties) {
        if (properties.isRotatable()) {
            Set<DecorRotation> rotations = properties.rotations();
            return p -> new DecorRotatedBlock(p, rotations);
        }
        Function<BlockBehaviour.Properties, ? extends Block> behavior = properties.behavior();
        if (behavior != null) {
            return behavior;
        }
        return Block::new;
    }

    private static Block require(@Nullable Block block, DecorEntry entry, String what) {
        if (block == null) {
            throw new IllegalStateException("Decor block " + entry.name() + " has no registered " + what
                    + " (not registered yet, or the variant is not declared)");
        }
        return block;
    }

    private static Block register(String name, Function<BlockBehaviour.Properties, ? extends Block> factory, BlockBehaviour.Properties props) {
        Identifier id = Identifier.fromNamespaceAndPath(Sudustrial.MOD_ID, name);
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);

        Block block = Registry.register(BuiltInRegistries.BLOCK, blockKey, factory.apply(props.setId(blockKey)));
        Registry.register(BuiltInRegistries.ITEM, itemKey, new BlockItem(block, new Item.Properties().setId(itemKey)));
        return block;
    }
}

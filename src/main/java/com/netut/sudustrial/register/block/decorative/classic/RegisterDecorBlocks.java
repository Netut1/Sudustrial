package com.netut.sudustrial.register.block.decorative.classic;

import com.netut.sudustrial.Sudustrial;
import com.netut.sudustrial.decorative.block.DecorCatalog;
import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.door.DecorDoorBlock;
import com.netut.sudustrial.decorative.block.standart.rotation.DecorRotatedBlock;
import com.netut.sudustrial.decorative.block.standart.rotation.DecorRotation;
import com.netut.sudustrial.decorative.block.standart.variant.DecorVariant;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

public final class RegisterDecorBlocks {
    private static final Map<DecorEntry, Block> BASE = new LinkedHashMap<>();
    private static final Map<DecorEntry, Map<DecorVariant, Block>> VARIANTS = new LinkedHashMap<>();

    private RegisterDecorBlocks() {}

    public static void register() {
        for (DecorEntry entry : DecorCatalog.all()) {
            DecorProperties properties = entry.properties();
            properties.validate(entry);

            Block vanillaBase = properties.vanillaBase();
            Block base = vanillaBase != null
                    ? vanillaBase
                    : register(entry.id(), baseFactory(properties), properties.blockProperties(),
                            properties.isDoor() ? DoubleHighBlockItem::new : BlockItem::new);
            BASE.put(entry, base);

            Map<DecorVariant, Block> variants = new EnumMap<>(DecorVariant.class);
            for (DecorVariant variant : properties.variants()) {
                var behavior = properties.variantBehavior(variant);
                variants.put(variant, register(entry.id() + variant.suffix(),
                        p -> behavior != null ? behavior.apply(base, p) : variant.create(base, p),
                        variant.properties(base), BlockItem::new));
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

    public static Block verticalSlab(DecorEntry entry) {
        return variant(entry, DecorVariant.VERTICAL_SLAB);
    }

    public static Block verticalStairs(DecorEntry entry) {
        return variant(entry, DecorVariant.VERTICAL_STAIRS);
    }

    public static List<Block> variants(DecorEntry entry) {
        List<Block> result = new ArrayList<>();
        for (DecorVariant variant : entry.properties().variants()) {
            result.add(variant(entry, variant));
        }
        return result;
    }

    /* Только блоки мода: ванильная база (vanillaBase) сюда не входит. */
    public static List<Block> all(DecorEntry entry) {
        List<Block> result = new ArrayList<>();
        if (entry.properties().vanillaBase() == null) {
            result.add(block(entry));
        }
        result.addAll(variants(entry));
        return result;
    }

    public static <E extends Enum<E> & DecorEntry> List<Block> all(Class<E> type) {
        List<Block> result = new ArrayList<>();
        for (E entry : type.getEnumConstants()) {
            result.addAll(all(entry));
        }
        return result;
    }

    public static List<Block> bases() {
        List<Block> result = new ArrayList<>();
        BASE.forEach((entry, block) -> {
            if (entry.properties().vanillaBase() == null) {
                result.add(block);
            }
        });
        return result;
    }

    public static List<Block> allOf(DecorVariant variant) {
        List<Block> result = new ArrayList<>();
        for (Map<DecorVariant, Block> variants : VARIANTS.values()) {
            Block block = variants.get(variant);
            if (block != null) {
                result.add(block);
            }
        }
        return result;
    }

    private static Function<BlockBehaviour.Properties, ? extends Block> baseFactory(DecorProperties properties) {
        BlockSetType doorType = properties.doorType();
        if (doorType != null) {
            return p -> new DecorDoorBlock(doorType, p);
        }
        if (properties.pillarTexture() != null) {
            return RotatedPillarBlock::new;
        }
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

    private static Block register(String name, Function<BlockBehaviour.Properties, ? extends Block> factory,
                                  BlockBehaviour.Properties props,
                                  BiFunction<Block, Item.Properties, ? extends Item> itemFactory) {
        Identifier id = Identifier.fromNamespaceAndPath(Sudustrial.MOD_ID, name);
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);

        Block block = Registry.register(BuiltInRegistries.BLOCK, blockKey, factory.apply(props.setId(blockKey)));
        Registry.register(BuiltInRegistries.ITEM, itemKey, itemFactory.apply(block, new Item.Properties().setId(itemKey)));
        return block;
    }
}

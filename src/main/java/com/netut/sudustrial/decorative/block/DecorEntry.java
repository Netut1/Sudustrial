package com.netut.sudustrial.decorative.block;

import com.netut.sudustrial.decorative.block.standart.texture.DecorFaces;
import com.netut.sudustrial.decorative.block.standart.variant.DecorVariant;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

import java.util.Locale;

public interface DecorEntry {
    String name();

    DecorProperties properties();

    default String id() {
        return name().toLowerCase(Locale.ROOT);
    }

    default DecorFaces faces() {
        DecorFaces custom = properties().customFaces();
        if (custom != null) {
            return custom;
        }
        Block vanillaBase = properties().vanillaBase();
        if (vanillaBase != null) {
            Identifier key = BuiltInRegistries.BLOCK.getKey(vanillaBase);
            return DecorFaces.all(key.getNamespace() + ":block/" + key.getPath());
        }
        return DecorFaces.all(id());
    }

    default boolean has(DecorVariant variant) {
        return properties().has(variant);
    }
}

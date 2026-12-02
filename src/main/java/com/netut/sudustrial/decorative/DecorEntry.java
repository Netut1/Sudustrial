package com.netut.sudustrial.decorative;

import com.netut.sudustrial.decorative.standart.texture.DecorFaces;
import com.netut.sudustrial.decorative.standart.variant.DecorVariant;
import com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks;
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
        return custom != null ? custom : DecorFaces.all(id());
    }

    default boolean has(DecorVariant variant) {
        return properties().has(variant);
    }
}

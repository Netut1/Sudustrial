package com.netut.sudustrial.client.datagen.feature.decorative;

import com.netut.sudustrial.client.datagen.core.DatagenUtils;
import com.netut.sudustrial.client.datagen.core.block.BlockTextures;
import com.netut.sudustrial.decorative.block.standart.texture.DecorFaces;
import net.minecraft.resources.Identifier;

final class DecorTextures {
    private DecorTextures() {}

    static BlockTextures of(DecorFaces faces) {
        Identifier north = texture(faces.north());
        return new BlockTextures(texture(faces.bottom()), texture(faces.top()), north,
                texture(faces.east()), texture(faces.south()), texture(faces.west()), north, null);
    }

    static Identifier texture(String name) {
        int colon = name.indexOf(':');
        if (colon < 0) {
            return DatagenUtils.blockId(name);
        }
        return Identifier.fromNamespaceAndPath(name.substring(0, colon), name.substring(colon + 1));
    }
}

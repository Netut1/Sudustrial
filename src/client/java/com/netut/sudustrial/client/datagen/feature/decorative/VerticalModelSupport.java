package com.netut.sudustrial.client.datagen.feature.decorative;

import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.standart.texture.DecorFaces;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;

import java.util.Optional;

import static com.netut.sudustrial.client.datagen.core.DatagenUtils.blockId;

final class VerticalModelSupport {
    static final TextureSlot NORTH = TextureSlot.create("north");
    static final TextureSlot EAST = TextureSlot.create("east");
    static final TextureSlot SOUTH = TextureSlot.create("south");
    static final TextureSlot WEST = TextureSlot.create("west");

    private VerticalModelSupport() {}

    static ModelTemplate template(String name) {
        return new ModelTemplate(
                Optional.of(blockId(name)),
                Optional.empty(),
                TextureSlot.BOTTOM, TextureSlot.TOP, NORTH, EAST, SOUTH, WEST, TextureSlot.PARTICLE);
    }

    static TextureMapping mapping(DecorFaces faces) {
        Material north = material(faces.north());
        return new TextureMapping()
                .put(TextureSlot.BOTTOM, material(faces.bottom()))
                .put(TextureSlot.TOP, material(faces.top()))
                .put(NORTH, north)
                .put(EAST, material(faces.east()))
                .put(SOUTH, material(faces.south()))
                .put(WEST, material(faces.west()))
                .put(TextureSlot.PARTICLE, north);
    }

    /* Стороны с плинтусом, снизу его торец, сверху обычные обои. */
    static DecorFaces baseboardFaces(DecorEntry entry) {
        return DecorFaces.topBottomSide(entry.id(), entry.id() + "_baseboard_bottom", entry.id() + "_baseboard");
    }

    static MultiVariant rotated(MultiVariant variant, int degrees) {
        return switch (((degrees % 360) + 360) % 360) {
            case 90 -> variant.with(BlockModelGenerators.Y_ROT_90);
            case 180 -> variant.with(BlockModelGenerators.Y_ROT_180);
            case 270 -> variant.with(BlockModelGenerators.Y_ROT_270);
            default -> variant;
        };
    }

    private static Material material(String texture) {
        Identifier id = DecorTextures.texture(texture);
        return new Material(id);
    }
}

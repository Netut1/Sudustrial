package com.netut.sudustrial.client.datagen.feature.decorative;

import com.netut.sudustrial.client.datagen.core.DatagenUtils;
import com.netut.sudustrial.decorative.block.DecorCatalog;
import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.standart.wallpaper.DecorBaseboard;
import com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;

/* Кубы с особым blockstate: с плинтусом, со случайным видом и с осью. */
final class DecorCubeModels {
    private DecorCubeModels() {}

    static boolean handles(DecorEntry entry) {
        return entry.properties().looks() > 1 || entry.properties().pillarTexture() != null
                || RegisterDecorBlocks.block(entry) instanceof DecorBaseboard;
    }

    static void generate(BlockModelGenerators generator) {
        for (DecorEntry entry : DecorCatalog.all()) {
            if (!handles(entry)) {
                continue;
            }
            Block block = RegisterDecorBlocks.block(entry);
            if (block instanceof DecorBaseboard) {
                baseboard(generator, entry, block);
            } else if (entry.properties().pillarTexture() != null) {
                pillar(generator, entry, block);
            } else {
                randomLooks(generator, entry, block);
            }
        }
    }

    private static void baseboard(BlockModelGenerators generator, DecorEntry entry, Block block) {
        Identifier plain = DatagenUtils.blockId(block);
        Identifier withBoard = DatagenUtils.blockId(entry.id() + "_baseboard");
        cubeAll(generator, plain, entry.id());
        ModelTemplates.CUBE_BOTTOM_TOP.create(withBoard, new TextureMapping()
                .put(TextureSlot.TOP, material(entry.id()))
                .put(TextureSlot.BOTTOM, material(entry.id() + "_baseboard_bottom"))
                .put(TextureSlot.SIDE, material(entry.id() + "_baseboard")), generator.modelOutput);

        generator.blockStateOutput.accept(MultiPartGenerator.multiPart(block)
                .with(BlockModelGenerators.condition().term(DecorBaseboard.HAS_BASEBOARD, false),
                        BlockModelGenerators.plainVariant(plain))
                .with(BlockModelGenerators.condition().term(DecorBaseboard.HAS_BASEBOARD, true),
                        BlockModelGenerators.plainVariant(withBoard)));
        generator.registerSimpleItemModel(block, plain);
    }

    private static void pillar(BlockModelGenerators generator, DecorEntry entry, Block block) {
        String sideTexture = entry.properties().pillarTexture();
        // Модель с именем блока - для вертикальной оси, предмета и двойных плит
        Identifier upright = DatagenUtils.blockId(block);
        Identifier sideways = DatagenUtils.blockId(sideTexture);
        cubeAll(generator, upright, entry.id());
        cubeAll(generator, sideways, sideTexture);

        generator.blockStateOutput.accept(MultiPartGenerator.multiPart(block)
                .with(BlockModelGenerators.condition().term(RotatedPillarBlock.AXIS, Direction.Axis.Y),
                        BlockModelGenerators.plainVariant(upright))
                .with(BlockModelGenerators.condition().term(RotatedPillarBlock.AXIS, Direction.Axis.X),
                        BlockModelGenerators.plainVariant(sideways))
                .with(BlockModelGenerators.condition().term(RotatedPillarBlock.AXIS, Direction.Axis.Z),
                        BlockModelGenerators.plainVariant(sideways)));
        generator.registerSimpleItemModel(block, upright);
    }

    private static void randomLooks(BlockModelGenerators generator, DecorEntry entry, Block block) {
        // Первая модель носит имя блока: на неё ссылаются двойные плиты
        Identifier first = DatagenUtils.blockId(block);
        cubeAll(generator, first, entry.id());

        var looks = new net.minecraft.client.renderer.block.dispatch.Variant[entry.properties().looks()];
        looks[0] = BlockModelGenerators.plainModel(first);
        for (int i = 1; i < looks.length; i++) {
            String name = entry.id() + "_" + (i + 1);
            Identifier model = DatagenUtils.blockId(name);
            cubeAll(generator, model, name);
            looks[i] = BlockModelGenerators.plainModel(model);
        }
        generator.blockStateOutput.accept(MultiVariantGenerator.dispatch(block, BlockModelGenerators.variants(looks)));
        generator.registerSimpleItemModel(block, first);
    }

    private static void cubeAll(BlockModelGenerators generator, Identifier model, String texture) {
        ModelTemplates.CUBE_ALL.create(model, new TextureMapping().put(TextureSlot.ALL, material(texture)),
                generator.modelOutput);
    }

    private static Material material(String texture) {
        return new Material(DecorTextures.texture(texture));
    }
}

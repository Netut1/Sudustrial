package com.netut.sudustrial.client.datagen.feature.decorative;

import com.netut.sudustrial.decorative.block.standart.wallpaper.DecorBaseboard;
import com.netut.sudustrial.client.datagen.core.DatagenUtils;
import com.netut.sudustrial.decorative.block.DecorCatalog;
import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.standart.variant.DecorVariant;
import com.netut.sudustrial.decorative.block.standart.variant.DecorVerticalSlabBlock;
import com.netut.sudustrial.decorative.block.standart.variant.DecorVerticalSlabType;
import com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

final class VerticalSlabModels {
    private static final ModelTemplate TEMPLATE = VerticalModelSupport.template("template_decorative_vertical_slab");

    private VerticalSlabModels() {}

    static void generate(BlockModelGenerators generator) {
        for (DecorEntry entry : DecorCatalog.all()) {
            if (!entry.has(DecorVariant.VERTICAL_SLAB)) {
                continue;
            }

            Block slab = RegisterDecorBlocks.verticalSlab(entry);
            Identifier half = DatagenUtils.blockId(slab);
            Identifier full = DatagenUtils.blockId(RegisterDecorBlocks.block(entry));
            TEMPLATE.create(half, VerticalModelSupport.mapping(entry.faces()), generator.modelOutput);

            MultiPartGenerator multipart = MultiPartGenerator.multiPart(slab);
            if (slab instanceof DecorBaseboard) {
                Identifier halfBoard = DatagenUtils.blockId(entry.id() + DecorVariant.VERTICAL_SLAB.suffix() + "_baseboard");
                TEMPLATE.create(halfBoard, VerticalModelSupport.mapping(VerticalModelSupport.baseboardFaces(entry)),
                        generator.modelOutput);
                parts(multipart, false, half, full);
                parts(multipart, true, halfBoard, DatagenUtils.blockId(entry.id() + "_baseboard"));
            } else {
                parts(multipart, null, half, full);
            }

            generator.blockStateOutput.accept(multipart);
            generator.registerSimpleItemModel(slab, half);
        }
    }

    /* board == null: у блока нет свойства плинтуса. */
    private static void parts(MultiPartGenerator multipart, Boolean board, Identifier half, Identifier full) {
        for (DecorVerticalSlabType type : DecorVerticalSlabType.values()) {
            var condition = BlockModelGenerators.condition().term(DecorVerticalSlabBlock.TYPE, type);
            if (board != null) {
                condition.term(DecorBaseboard.HAS_BASEBOARD, board);
            }
            multipart.with(condition, type == DecorVerticalSlabType.DOUBLE
                    ? BlockModelGenerators.plainVariant(full)
                    : VerticalModelSupport.rotated(BlockModelGenerators.plainVariant(half), type.quarterTurns() * 90));
        }
    }
}

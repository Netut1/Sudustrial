package com.netut.sudustrial.client.datagen.feature.decorative;

import com.netut.sudustrial.decorative.block.standart.wallpaper.DecorBaseboard;
import com.netut.sudustrial.client.datagen.core.DatagenUtils;
import com.netut.sudustrial.decorative.block.DecorCatalog;
import com.netut.sudustrial.decorative.block.DecorEntry;
import com.netut.sudustrial.decorative.block.standart.variant.DecorVariant;
import com.netut.sudustrial.decorative.block.standart.variant.DecorVerticalStairsBlock;
import com.netut.sudustrial.decorative.block.standart.variant.DecorVerticalStairsCorner;
import com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

final class VerticalStairsModels {
    private static final ModelTemplate TEMPLATE = VerticalModelSupport.template("template_decorative_vertical_stairs");

    private VerticalStairsModels() {}

    static void generate(BlockModelGenerators generator) {
        for (DecorEntry entry : DecorCatalog.all()) {
            if (!entry.has(DecorVariant.VERTICAL_STAIRS)) {
                continue;
            }

            Block stairs = RegisterDecorBlocks.verticalStairs(entry);
            Identifier model = DatagenUtils.blockId(stairs);

            TEMPLATE.create(model, VerticalModelSupport.mapping(entry.faces()), generator.modelOutput);

            MultiPartGenerator multipart = MultiPartGenerator.multiPart(stairs);
            if (stairs instanceof DecorBaseboard) {
                Identifier board = DatagenUtils.blockId(entry.id() + DecorVariant.VERTICAL_STAIRS.suffix() + "_baseboard");
                TEMPLATE.create(board, VerticalModelSupport.mapping(VerticalModelSupport.baseboardFaces(entry)),
                        generator.modelOutput);
                parts(multipart, false, model);
                parts(multipart, true, board);
            } else {
                parts(multipart, null, model);
            }

            generator.blockStateOutput.accept(multipart);
            generator.registerSimpleItemModel(stairs, model);
        }
    }

    private static void parts(MultiPartGenerator multipart, Boolean board, Identifier model) {
        for (DecorVerticalStairsCorner corner : DecorVerticalStairsCorner.values()) {
            var condition = BlockModelGenerators.condition().term(DecorVerticalStairsBlock.CORNER, corner);
            if (board != null) {
                condition.term(DecorBaseboard.HAS_BASEBOARD, board);
            }
            multipart.with(condition,
                    VerticalModelSupport.rotated(BlockModelGenerators.plainVariant(model), corner.quarterTurns() * 90));
        }
    }
}

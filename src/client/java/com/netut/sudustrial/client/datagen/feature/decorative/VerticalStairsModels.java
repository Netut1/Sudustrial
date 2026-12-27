package com.netut.sudustrial.client.datagen.feature.decorative;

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
            for (DecorVerticalStairsCorner corner : DecorVerticalStairsCorner.values()) {
                multipart.with(
                        BlockModelGenerators.condition().term(DecorVerticalStairsBlock.CORNER, corner),
                        VerticalModelSupport.rotated(BlockModelGenerators.plainVariant(model), corner.quarterTurns() * 90));
            }
            generator.blockStateOutput.accept(multipart);
            generator.registerSimpleItemModel(stairs, model);
        }
    }
}

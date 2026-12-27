package com.netut.sudustrial.client.datagen.feature.decorative;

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
            for (DecorVerticalSlabType type : DecorVerticalSlabType.values()) {
                if (type == DecorVerticalSlabType.DOUBLE) {
                    multipart.with(
                            BlockModelGenerators.condition().term(DecorVerticalSlabBlock.TYPE, type),
                            BlockModelGenerators.plainVariant(full));
                } else {
                    multipart.with(
                            BlockModelGenerators.condition().term(DecorVerticalSlabBlock.TYPE, type),
                            VerticalModelSupport.rotated(BlockModelGenerators.plainVariant(half), type.quarterTurns() * 90));
                }
            }
            generator.blockStateOutput.accept(multipart);
            generator.registerSimpleItemModel(slab, half);
        }
    }
}

package com.netut.sudustrial.client.datagen;

import com.netut.sudustrial.client.datagen.feature.DatagenFeature;
import com.netut.sudustrial.client.datagen.feature.Features;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class BlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public BlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider registries) {
        DatagenFeature.TagSink sink = (tag, block) -> tag(tag).add(BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow());;

        for (DatagenFeature feature : Features.ALL) {
            feature.blockTags(sink);
        }
    }

    @Override
    public @NonNull String getName() {
        return "BlockTagProvider";
    }
}

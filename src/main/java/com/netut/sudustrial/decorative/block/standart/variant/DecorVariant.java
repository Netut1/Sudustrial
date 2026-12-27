package com.netut.sudustrial.decorative.block.standart.variant;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

/*
 * Производные блоки от базового куба. Как создавать блок и какой у него суффикс id — здесь,
 * регистрация проходит по вариантам в цикле и ничего не знает про конкретные виды.
 * Новый вид (вертикальная плита, стена) = новая константа + её генерация модели в датагене.
 */
public enum DecorVariant {
    STAIRS("_stairs") {
        @Override
        public Block create(Block base, BlockBehaviour.Properties properties) {
            return new StairBlock(base.defaultBlockState(), properties);
        }
    },
    SLAB("_slab") {
        @Override
        public Block create(Block base, BlockBehaviour.Properties properties) {
            return new SlabBlock(properties);
        }
    },
    VERTICAL_SLAB("_vertical_slab") {
        @Override
        public Block create(Block base, BlockBehaviour.Properties properties) {
            return new DecorVerticalSlabBlock(properties);
        }
    },
    VERTICAL_STAIRS("_vertical_stairs") {
        @Override
        public Block create(Block base, BlockBehaviour.Properties properties) {
            return new DecorVerticalStairsBlock(properties);
        }
    };

    private final String suffix;

    DecorVariant(String suffix) {
        this.suffix = suffix;
    }

    public String suffix() {
        return suffix;
    }

    public BlockBehaviour.Properties properties(Block base) {
        return BlockBehaviour.Properties.ofFullCopy(base).noOcclusion();
    }

    public abstract Block create(Block base, BlockBehaviour.Properties properties);
}

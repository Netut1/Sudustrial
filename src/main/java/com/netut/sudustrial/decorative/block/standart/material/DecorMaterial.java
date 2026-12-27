package com.netut.sudustrial.decorative.block.standart.material;

import com.netut.sudustrial.decorative.block.DecorProperties;
import com.netut.sudustrial.decorative.block.standart.tool.DecorTool;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/**
 * Материал = значения по умолчанию: цвет на карте, звук, твёрдость, взрывоустойчивость,
 * инструмент, свет и флаги. Любое из них конкретный блок может переопределить в DecorProperties.
 * Запись: ИМЯ(цвет, звук, твёрдость, стойкость, инструмент [, свет] [, флаги...])
 */
public enum DecorMaterial {
    // Стандартные
    CLASSIC(MapColor.GRASS, SoundType.GRASS, 1.0F, 1.0F, DecorTool.NONE),
    STONE(MapColor.STONE, SoundType.STONE, 2.0F, 6.0F, DecorTool.PICKAXE),
    WOOD(MapColor.WOOD, SoundType.WOOD, 2.0F, 3.0F, DecorTool.AXE),
    METAL(MapColor.METAL, SoundType.METAL, 3.0F, 6.0F, DecorTool.PICKAXE),
    WOOL(MapColor.WOOL, SoundType.WOOL, 0.8F, 0.8F, DecorTool.NONE),
    SNOW(MapColor.SNOW, SoundType.SNOW, 0.2F, 0.2F, DecorTool.SHOVEL),
    GLASS(MapColor.NONE, SoundType.GLASS, 0.3F, 0.3F, DecorTool.NONE, DecorFlag.TRANSLUCENT, DecorFlag.NO_OCCLUSION),

    // Грунт
    DIRT(MapColor.DIRT, SoundType.GRAVEL, 0.5F, 0.5F, DecorTool.SHOVEL),
    SAND(MapColor.SAND, SoundType.SAND, 0.5F, 0.5F, DecorTool.SHOVEL),
    GRAVEL(MapColor.STONE, SoundType.GRAVEL, 0.6F, 0.6F, DecorTool.SHOVEL),
    DEEPSLATE(MapColor.DEEPSLATE, SoundType.STONE, 3.0F, 6.0F, DecorTool.PICKAXE),
    BASALT(MapColor.COLOR_BLACK, SoundType.BASALT, 1.25F, 4.2F, DecorTool.PICKAXE),
    TUFF(MapColor.COLOR_LIGHT_GRAY, SoundType.TUFF, 1.5F, 6.0F, DecorTool.PICKAXE),
    MOSS(MapColor.COLOR_GREEN, SoundType.GRASS, 0.1F, 0.1F, DecorTool.HOE),
    ICE(MapColor.ICE, SoundType.GLASS, 0.5F, 0.5F, DecorTool.PICKAXE),
    OBSIDIAN(MapColor.COLOR_BLACK, SoundType.STONE, 50.0F, 1200.0F, DecorTool.PICKAXE),
    END_STONE(MapColor.SAND, SoundType.STONE, 3.0F, 9.0F, DecorTool.PICKAXE),

    // Материалы
    COPPER(MapColor.COLOR_ORANGE, SoundType.METAL, 3.0F, 6.0F, DecorTool.PICKAXE),
    BRICKS(MapColor.COLOR_RED, SoundType.STONE, 2.0F, 6.0F, DecorTool.PICKAXE),
    TERRACOTTA(MapColor.COLOR_ORANGE, SoundType.STONE, 1.25F, 4.2F, DecorTool.PICKAXE),
    CONCRETE(MapColor.COLOR_GRAY, SoundType.STONE, 1.8F, 1.8F, DecorTool.PICKAXE),
    AMETHYST(MapColor.COLOR_PURPLE, SoundType.AMETHYST, 1.5F, 1.5F, DecorTool.PICKAXE),
    NETHER(MapColor.NETHER, SoundType.NETHERRACK, 0.4F, 0.4F, DecorTool.PICKAXE),
    RESIN(MapColor.COLOR_ORANGE, SoundType.RESIN, 2.0F, 6.0F, DecorTool.PICKAXE),
    SULFUR(MapColor.COLOR_YELLOW, SoundType.SULFUR, 0.6F, 0.6F, DecorTool.PICKAXE),
    PRISMARINE(MapColor.COLOR_CYAN, SoundType.STONE, 1.5F, 6.0F, DecorTool.PICKAXE),
    CINNABAR(MapColor.COLOR_RED, SoundType.CINNABAR, 1.5F, 6.0F, DecorTool.PICKAXE);

    private final MapColor mapColor;
    private final SoundType sound;
    private final float hardness;
    private final float resistance;
    private final DecorTool tool;
    private final int light;
    private final Set<DecorFlag> flags;

    DecorMaterial(MapColor mapColor, SoundType sound, float hardness, float resistance,
                  DecorTool tool, DecorFlag... flags) {
        this(mapColor, sound, hardness, resistance, tool, 0, flags);
    }

    DecorMaterial(MapColor mapColor, SoundType sound, float hardness, float resistance,
                  DecorTool tool, int light, DecorFlag... flags) {
        this.mapColor = mapColor;
        this.sound = sound;
        this.hardness = hardness;
        this.resistance = resistance;
        this.tool = tool;
        this.light = light;

        Set<DecorFlag> set = EnumSet.noneOf(DecorFlag.class);
        set.addAll(Arrays.asList(flags));
        this.flags = Collections.unmodifiableSet(set);
    }

    public MapColor mapColor() {
        return mapColor;
    }

    public SoundType sound() {
        return sound;
    }

    public float hardness() {
        return hardness;
    }

    public float resistance() {
        return resistance;
    }

    public DecorTool tool() {
        return tool;
    }

    public int light() {
        return light;
    }

    public boolean has(DecorFlag flag) {
        return flags.contains(flag);
    }

    public DecorProperties props() {
        return DecorProperties.of(this);
    }
}

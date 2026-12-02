package com.netut.sudustrial.decorative.standart;

import com.netut.sudustrial.decorative.DecorEntry;
import com.netut.sudustrial.decorative.DecorProperties;
import com.netut.sudustrial.decorative.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.standart.recipe.DecorRecipe;
import com.netut.sudustrial.decorative.standart.rotation.DecorRotation;
import com.netut.sudustrial.decorative.standart.texture.DecorFaces;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import static com.netut.sudustrial.register.block.decorative.classic.RegisterDecorBlocks.block;
import static com.netut.sudustrial.action.GetVanillaColorfulBlocks.getVanillaConcretePowder;

/*
 * Запись: ИМЯ(DecorMaterial.МАТЕРИАЛ.props() [.свойство()]...). Всё, кроме материала, необязательно.
 * Имя константы = id блока (PANEL_BEIGE -> sudustrial:panel_beige).
 *
 * 1. Просто куб, текстура block/panel_beige.png на все грани
 *    PANEL_BEIGE(DecorMaterial.STONE.props())
 *
 * 2. Куб + ступени / плита / оба
 *    PANEL_A(DecorMaterial.STONE.props().stairs())
 *    PANEL_B(DecorMaterial.STONE.props().slab())
 *    PANEL_TILE(DecorMaterial.STONE.props().stairs().slab())
 *    PANEL_WALL(DecorMaterial.STONE.props().verticalSlab())
 *    PANEL_CORNER(DecorMaterial.STONE.props().verticalStairs())
 *    PANEL_ALL(DecorMaterial.STONE.props().stairs().slab().verticalSlab().verticalStairs())
 *                                     или .allVariants())
 *
 * 3. Текстуры
 *    PANEL_C(DecorMaterial.STONE.props().faces(DecorFaces.all("my_texture")))
 *    COLUMN(DecorMaterial.STONE.props().faces(DecorFaces.column("column_top", "column_side")))
 *    BARREL(DecorMaterial.WOOD.props().faces(DecorFaces.topBottomSide("barrel_top", "barrel_bottom", "barrel_side")))
 *    HATCH(DecorMaterial.METAL.props().faces(DecorFaces.of("bottom", "top", "north", "east", "south", "west")))
 *    STONE_COPY(DecorMaterial.STONE.props().faces(DecorFaces.all("minecraft:block/stone")).stairs())
 *
 * 4. Направление: все 4 поворота или только часть (стрелка на текстуре top «смотрит на север»)
 *    ROAD_ARROW(DecorMaterial.CONCRETE.props().faces(DecorFaces.topBottomSide("road_arrow", "asphalt", "asphalt")).rotatable())
 *    ROAD_LINE(DecorMaterial.CONCRETE.props().faces(...).rotations(DecorRotation.R0, DecorRotation.R90))
 *
 * 5. Рецепты (можно несколько; предметы берутся лениво, поэтому лямбда)
 *    BRICK_A(DecorMaterial.BRICKS.props().recipe(() -> DecorRecipe.stonecutting(Items.BRICKS, 1)))
 *    BRICK_B(DecorMaterial.BRICKS.props().recipe(() -> DecorRecipe.crafting(8,
 *            Items.BRICKS, Items.BRICKS, Items.BRICKS,
 *            Items.BRICKS, Items.RED_DYE, Items.BRICKS,
 *            Items.BRICKS, Items.BRICKS, Items.BRICKS)))
 *    GLAZED(DecorMaterial.TERRACOTTA.props().recipe(() -> DecorRecipe.furnace(Items.CLAY, 0.1F)))
 *
 * 6. Инструмент и уровень (по умолчанию инструмент берётся из материала, уровня нет)
 *    HARD_BLOCK(DecorMaterial.STONE.props().level(DecorToolLevel.IRON))
 *    AXE_BLOCK(DecorMaterial.METAL.props().tool(DecorTool.AXE, DecorToolLevel.STONE))
 *
 * 7. Переопределение материала для одного блока
 *    LAMP(DecorMaterial.GLASS.props().light(12))
 *    SOFT(DecorMaterial.STONE.props().strength(0.5F, 1.0F).noCollision(true).noOcclusion(true))
 *
 * 8. Стекло: DecorMaterial.GLASS уже прозрачное. Ступени, плиты и направление для него не поддерживаются.
 *    WINDOW(DecorMaterial.GLASS.props())
 *
 * 9. Свой класс блока (падающий и т.п.), не сочетается с направлением
 *    FALLING(DecorMaterial.SAND.props().behavior(FallingBlock::new))
 */
public enum SovietDecorBlock implements DecorEntry {
    RED_SOVIET_BRICKS(DecorMaterial.BRICKS.props().allVariants()
            .recipe(() -> DecorRecipe.shapeless(1, Blocks.BRICKS, Items.DYE.red()))),
    AGED_RED_BRICKS(DecorMaterial.BRICKS.props().allVariants()
            .recipe(() -> DecorRecipe.stonecutting(block(RED_SOVIET_BRICKS), 1))),


    ASPHALT(DecorMaterial.CONCRETE.props().allVariants().recipe(() -> DecorRecipe.furnace(Blocks.GRAVEL, 4))),
    ASPHALT_USED(DecorMaterial.CONCRETE.props().rotations(DecorRotation.R0, DecorRotation.R90)
            .faces(DecorFaces.onlyTop("asphalt_used", "asphalt"))
            .recipe(() -> DecorRecipe.stonecutting(block(ASPHALT), 1))),
    ASPHALT_ARROW_LEFT(DecorMaterial.CONCRETE.props()
            .faces(DecorFaces.onlyTop("asphalt_arrow_left", "asphalt")).rotatable()
            .recipe(() -> DecorRecipe.crafting(2,
                    block(ASPHALT), block(ASPHALT), null,
                    Items.DYE.white(), getVanillaConcretePowder(DyeColor.WHITE), null,
                    block(ASPHALT), Items.DYE.white(), null))),
    ASPHALT_ARROW_RIGHT(DecorMaterial.CONCRETE.props()
            .faces(DecorFaces.onlyTop("asphalt_arrow_right", "asphalt")).rotatable()
            .recipe(() -> DecorRecipe.stonecutting(block(ASPHALT_ARROW_LEFT), 1))),
    ASPHALT_ARROW_STRAIGHT(DecorMaterial.CONCRETE.props()
            .faces(DecorFaces.onlyTop("asphalt_arrow_straight", "asphalt")).rotatable()
            .recipe(() -> DecorRecipe.stonecutting(block(ASPHALT_ARROW_LEFT), 1))),
    ASPHALT_WHITE_LINE(DecorMaterial.CONCRETE.props()
            .faces(DecorFaces.onlyTop("asphalt_white_line", "asphalt")).rotations(DecorRotation.R0, DecorRotation.R90)
            .recipe(() -> DecorRecipe.crafting(2,
                    block(ASPHALT), Items.DYE.white(), block(ASPHALT),
                    block(ASPHALT), getVanillaConcretePowder(DyeColor.WHITE), block(ASPHALT),
                    block(ASPHALT), Items.DYE.white(), block(ASPHALT)))),
    ASPHALT_YELLOW_LINE(DecorMaterial.CONCRETE.props()
            .faces(DecorFaces.onlyTop("asphalt_yellow_line", "asphalt")).rotations(DecorRotation.R0, DecorRotation.R90)
            .recipe(() -> DecorRecipe.shapeless(1, block(ASPHALT_WHITE_LINE), Items.DYE.yellow()))),
    ASPHALT_DASHED_WHITE_LINE(DecorMaterial.CONCRETE.props()
            .faces(DecorFaces.onlyTop("asphalt_dashed_white_line", "asphalt")).rotations(DecorRotation.R0, DecorRotation.R90)
            .recipe(() -> DecorRecipe.stonecutting(block(ASPHALT_WHITE_LINE), 1))),
    ASPHALT_DOUBLE_WHITE_LINE(DecorMaterial.CONCRETE.props()
            .faces(DecorFaces.onlyTop("asphalt_double_white_line", "asphalt")).rotations(DecorRotation.R0, DecorRotation.R90)
            .recipe(() -> DecorRecipe.stonecutting(block(ASPHALT_WHITE_LINE), 1))),
    ASPHALT_CROSSWALK(DecorMaterial.CONCRETE.props()
            .faces(DecorFaces.onlyTop("asphalt_crosswalk", "asphalt")).rotations(DecorRotation.R0, DecorRotation.R90)
            .recipe(() -> DecorRecipe.stonecutting(block(ASPHALT_WHITE_LINE), 1))),
    ASPHALT_STOP_LINE(DecorMaterial.CONCRETE.props()
            .faces(DecorFaces.onlyTop("asphalt_stop_line", "asphalt")).rotations(DecorRotation.R0, DecorRotation.R90)
            .recipe(() -> DecorRecipe.stonecutting(block(ASPHALT_WHITE_LINE), 1))),
    ASPHALT_DOUBLE_YELLOW_LINE(DecorMaterial.CONCRETE.props()
            .faces(DecorFaces.onlyTop("asphalt_double_yellow_line", "asphalt")).rotations(DecorRotation.R0, DecorRotation.R90)
            .recipe(() -> DecorRecipe.stonecutting(block(ASPHALT_YELLOW_LINE), 1))),
    ASPHALT_POTHOLE(DecorMaterial.METAL.props().faces(DecorFaces.onlyTop("asphalt_pothole", "asphalt"))
            .recipe(() -> DecorRecipe.crafting(2,
                    block(ASPHALT), block(ASPHALT), block(ASPHALT),
                    block(ASPHALT), Blocks.IRON_BARS, block(ASPHALT),
                    block(ASPHALT), block(ASPHALT), block(ASPHALT)))),
    ASPHALT_MANHOLE(DecorMaterial.CONCRETE.props().faces(DecorFaces.onlyTop("asphalt_manhole", "asphalt"))
            .recipe(() -> DecorRecipe.stonecutting(block(ASPHALT_POTHOLE), 1))),
    ;

    private final DecorProperties properties;

    SovietDecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }
}

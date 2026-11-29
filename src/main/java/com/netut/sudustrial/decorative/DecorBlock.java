package com.netut.sudustrial.decorative;

import com.netut.sudustrial.action.GetVanillaColorfulBlocks;
import com.netut.sudustrial.decorative.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.standart.recipe.DecorRecipe;
import com.netut.sudustrial.decorative.standart.texture.DecorFaces;
import com.netut.sudustrial.decorative.standart.variant.DecorVariant;
import net.minecraft.world.item.DyeColor;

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
public enum DecorBlock implements DecorEntry {
    AGED_RED_BRICKS(DecorMaterial.BRICKS.props());

    private final DecorProperties properties;

    DecorBlock(DecorProperties properties) {
        this.properties = properties;
    }

    @Override
    public DecorProperties properties() {
        return properties;
    }
}

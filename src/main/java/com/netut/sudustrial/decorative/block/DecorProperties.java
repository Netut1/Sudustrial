package com.netut.sudustrial.decorative.block;

import com.netut.sudustrial.decorative.block.standart.material.DecorFlag;
import com.netut.sudustrial.decorative.block.standart.material.DecorMaterial;
import com.netut.sudustrial.decorative.block.standart.recipe.DecorRecipe;
import com.netut.sudustrial.decorative.block.standart.rotation.DecorRotation;
import com.netut.sudustrial.decorative.block.standart.texture.DecorFaces;
import com.netut.sudustrial.decorative.block.standart.tool.DecorTool;
import com.netut.sudustrial.decorative.block.standart.tool.DecorToolLevel;
import com.netut.sudustrial.decorative.block.standart.variant.DecorVariant;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

/*
 * Все свойства одного декоративного блока в одном объекте (его получает константа перечисления декора).
 * Начинается с материала, остальное необязательно и пишется цепочкой в любом порядке.
 *   DecorMaterial.STONE.props()
 *       .faces(DecorFaces.column("top", "side"))   // текстуры
 *       .stairs().slab()                           // варианты
 *       .rotatable()                               // направление (или .rotations(DecorRotation.R0, ...))
 *       .tool(DecorTool.PICKAXE, DecorToolLevel.IRON)   // инструмент и уровень (или .level(...))
 *       .recipe(() -> DecorRecipe.stonecutting(...))    // рецепты, можно несколько
 *       .cutFrom(() -> Blocks.DIORITE)             // короткие записи: камнерез, ...
 *       .crackedFrom(...).mossyFrom(...)           // ... треснутый (печь) и замшелый (лиана или мох)
 *       .pillar("texture_2")                       // ставится по осям, как бревно
 *       .door(BlockSetType.OAK, Blocks.OAK_DOOR)   // блок - дверь, свойства как у ванильной
 *       .light(8).noCollision(true)                // переопределение значений материала
 *       .vanillaBase(Blocks.STONE)                 // куб уже есть в игре: регистрируются только варианты
 *       .behavior(DecorVariant.SLAB, (base, p) -> ...) // свой класс блока для одного варианта
 * Свойства материала — значения по умолчанию; всё, что задано здесь, главнее.
 */
public final class DecorProperties {
    private final DecorMaterial material;

    private @Nullable DecorFaces faces;
    private final Set<DecorVariant> variants = EnumSet.noneOf(DecorVariant.class);
    private final Set<DecorRotation> rotations = EnumSet.noneOf(DecorRotation.class);
    private final List<Supplier<DecorRecipe>> recipes = new ArrayList<>();

    private @Nullable DecorTool tool;
    private @Nullable DecorToolLevel level;

    private @Nullable Boolean translucent;
    private @Nullable Boolean noOcclusion;
    private @Nullable Boolean noCollision;
    private @Nullable Integer light;
    private @Nullable Float hardness;
    private @Nullable Float resistance;

    private @Nullable Function<BlockBehaviour.Properties, ? extends Block> behavior;
    private final Map<DecorVariant, BiFunction<Block, BlockBehaviour.Properties, ? extends Block>> variantBehaviors =
            new EnumMap<>(DecorVariant.class);
    private @Nullable Block vanillaBase;
    private int looks = 1;
    private @Nullable String pillarTexture;
    private @Nullable BlockSetType doorType;
    private @Nullable Block doorCopy;

    private DecorProperties(DecorMaterial material) {
        this.material = material;
    }

    public static DecorProperties of(DecorMaterial material) {
        return new DecorProperties(material);
    }

    public DecorProperties faces(DecorFaces faces) {
        this.faces = faces;
        return this;
    }

    public DecorProperties stairs() {
        return variants(DecorVariant.STAIRS);
    }

    public DecorProperties slab() {
        return variants(DecorVariant.SLAB);
    }

    public DecorProperties verticalSlab() {
        return variants(DecorVariant.VERTICAL_SLAB);
    }

    public DecorProperties verticalStairs() {
        return variants(DecorVariant.VERTICAL_STAIRS);
    }

    public DecorProperties allVariants() {
        return variants(DecorVariant.values());
    }

    public DecorProperties allSlabs() {
        return variants(DecorVariant.SLAB, DecorVariant.VERTICAL_SLAB);
    }

    public DecorProperties allStairs() {
        return variants(DecorVariant.STAIRS, DecorVariant.VERTICAL_STAIRS);
    }

    public DecorProperties variants(DecorVariant... variants) {
        Collections.addAll(this.variants, variants);
        return this;
    }

    public DecorProperties rotatable() {
        return rotations(DecorRotation.values());
    }

    public DecorProperties rotations(DecorRotation... rotations) {
        Collections.addAll(this.rotations, rotations);
        return this;
    }

    public DecorProperties recipe(Supplier<DecorRecipe> recipe) {
        recipes.add(recipe);
        return this;
    }

    /* Камнерез: 1 штука из source. */
    public DecorProperties cutFrom(Supplier<ItemLike> source) {
        return cutFrom(source, 1);
    }

    public DecorProperties cutFrom(Supplier<ItemLike> source, int count) {
        return recipe(() -> DecorRecipe.stonecutting(source.get(), count));
    }

    /* Печь: треснутый блок из такого же целого. */
    public DecorProperties crackedFrom(Supplier<ItemLike> source) {
        return recipe(() -> DecorRecipe.furnace(source.get(), 0.1F));
    }

    /* Верстак: такой же блок + лиана или блок мха. */
    public DecorProperties mossyFrom(Supplier<ItemLike> source) {
        recipe(() -> DecorRecipe.shapelessNamed("from_vine", 1, source.get(), Blocks.VINE));
        return recipe(() -> DecorRecipe.shapelessNamed("from_moss_block", 1, source.get(), Blocks.MOSS_BLOCK));
    }

    public DecorProperties tool(DecorTool tool) {
        this.tool = tool;
        return this;
    }

    public DecorProperties tool(DecorTool tool, DecorToolLevel level) {
        this.tool = tool;
        this.level = level;
        return this;
    }

    public DecorProperties level(DecorToolLevel level) {
        this.level = level;
        return this;
    }

    public DecorProperties translucent(boolean value) {
        this.translucent = value;
        return this;
    }

    public DecorProperties noOcclusion(boolean value) {
        this.noOcclusion = value;
        return this;
    }

    public DecorProperties noCollision(boolean value) {
        this.noCollision = value;
        return this;
    }

    public DecorProperties light(int level) {
        this.light = level;
        return this;
    }

    public DecorProperties strength(float hardness, float resistance) {
        this.hardness = hardness;
        this.resistance = resistance;
        return this;
    }

    public DecorProperties behavior(Function<BlockBehaviour.Properties, ? extends Block> factory) {
        this.behavior = factory;
        return this;
    }

    /* Свой класс для одного варианта: получает базовый блок и свойства. */
    public DecorProperties behavior(DecorVariant variant,
                                    BiFunction<Block, BlockBehaviour.Properties, ? extends Block> factory) {
        variantBehaviors.put(variant, factory);
        return this;
    }

    /*
     * Базовый куб уже существует (ваниль): он не регистрируется и для него ничего не генерируется.
     * Варианты копируют свойства этого блока, а текстура по умолчанию — <namespace>:block/<id базы>.
     * От материала здесь нужен только инструмент.
     */
    public DecorProperties vanillaBase(Block block) {
        this.vanillaBase = block;
        return this;
    }

    /*
     * Куб со случайным видом: count моделей, игра выбирает одну по координатам.
     * Текстуры: <id>, <id>_2, <id>_3 и так далее. Ступени и плиты берут первую.
     */
    public DecorProperties randomLooks(int count) {
        this.looks = count;
        return this;
    }

    /*
     * Ставится по трём осям как бревно. Вертикально (сверху или снизу на блок) - обычная текстура,
     * к боковой грани - sideTexture на всех гранях. Ступени и плиты берут обычную.
     */
    public DecorProperties pillar(String sideTexture) {
        this.pillarTexture = sideTexture;
        return this;
    }

    /*
     * Дверь. Прочность, звук и прочее копируются у vanillaDoor, от материала нужен только инструмент.
     * Текстуры: block/<id>_top, block/<id>_bottom и item/<id>.
     */
    public DecorProperties door(BlockSetType type, Block vanillaDoor) {
        this.doorType = type;
        this.doorCopy = vanillaDoor;
        return this;
    }

    public @Nullable String pillarTexture() {
        return pillarTexture;
    }

    public @Nullable BlockSetType doorType() {
        return doorType;
    }

    public boolean isDoor() {
        return doorType != null;
    }

    public int looks() {
        return looks;
    }

    public DecorMaterial material() {
        return material;
    }

    public @Nullable DecorFaces customFaces() {
        return faces;
    }

    public Set<DecorVariant> variants() {
        return Collections.unmodifiableSet(variants);
    }

    public boolean has(DecorVariant variant) {
        return variants.contains(variant);
    }

    public Set<DecorRotation> rotations() {
        return Collections.unmodifiableSet(rotations);
    }

    public boolean isRotatable() {
        return !rotations.isEmpty();
    }

    public List<DecorRecipe> recipes() {
        List<DecorRecipe> result = new ArrayList<>();
        for (Supplier<DecorRecipe> recipe : recipes) {
            result.add(recipe.get());
        }
        return result;
    }

    public DecorTool tool() {
        return tool != null ? tool : material.tool();
    }

    public DecorToolLevel level() {
        return level != null ? level : DecorToolLevel.NONE;
    }

    public boolean isTranslucent() {
        return translucent != null ? translucent : material.has(DecorFlag.TRANSLUCENT);
    }

    public boolean isNoOcclusion() {
        return noOcclusion != null ? noOcclusion : material.has(DecorFlag.NO_OCCLUSION);
    }

    public boolean isNoCollision() {
        return noCollision != null ? noCollision : material.has(DecorFlag.NO_COLLISION);
    }

    public int lightLevel() {
        return light != null ? light : material.light();
    }

    public float hardness() {
        return hardness != null ? hardness : material.hardness();
    }

    public float resistance() {
        return resistance != null ? resistance : material.resistance();
    }

    public @Nullable Function<BlockBehaviour.Properties, ? extends Block> behavior() {
        return behavior;
    }

    public @Nullable BiFunction<Block, BlockBehaviour.Properties, ? extends Block> variantBehavior(DecorVariant variant) {
        return variantBehaviors.get(variant);
    }

    public @Nullable Block vanillaBase() {
        return vanillaBase;
    }

    public BlockBehaviour.Properties blockProperties() {
        if (doorCopy != null) {
            return BlockBehaviour.Properties.ofFullCopy(doorCopy);
        }

        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of()
                .mapColor(material.mapColor())
                .strength(hardness(), resistance())
                .sound(material.sound());

        if (isNoOcclusion()) {
            properties.noOcclusion();
        }
        if (isNoCollision()) {
            properties.noCollision();
        }
        int lightLevel = lightLevel();
        if (lightLevel > 0) {
            properties.lightLevel(state -> lightLevel);
        }
        if (level() != DecorToolLevel.NONE) {
            properties.requiresCorrectToolForDrops();
        }
        return properties;
    }

    public void validate(DecorEntry entry) {
        boolean hasVariants = !variants.isEmpty();

        if (!variants.containsAll(variantBehaviors.keySet())) {
            throw invalid(entry, "behavior задан для варианта, который не объявлен");
        }
        if (vanillaBase != null) {
            if (!hasVariants) {
                throw invalid(entry, "с vanillaBase нужен хотя бы один вариант, иначе регистрировать нечего");
            }
            if (isRotatable() || behavior != null) {
                throw invalid(entry, "с vanillaBase куб не создаётся: направление и behavior куба неприменимы");
            }
            if (translucent != null || noOcclusion != null || noCollision != null
                    || light != null || hardness != null || resistance != null) {
                throw invalid(entry, "с vanillaBase свойства копируются у базы: переопределять их нельзя");
            }
            if (!recipes.isEmpty()) {
                throw invalid(entry, "с vanillaBase нельзя задавать recipe: он заменил бы ванильный рецепт");
            }
        }

        if (pillarTexture != null && (isRotatable() || behavior != null || vanillaBase != null
                || looks > 1 || isTranslucent() || isDoor())) {
            throw invalid(entry, "pillar работает только с простым непрозрачным кубом");
        }
        if (isDoor()) {
            if (hasVariants || isRotatable() || behavior != null || vanillaBase != null || looks > 1) {
                throw invalid(entry, "дверь нельзя сочетать с вариантами, поворотом, behavior и vanillaBase");
            }
            if (translucent != null || noOcclusion != null || noCollision != null
                    || light != null || hardness != null || resistance != null) {
                throw invalid(entry, "свойства двери копируются у ванильной: переопределять их нельзя");
            }
        }

        if (looks < 1) {
            throw invalid(entry, "randomLooks: видов должно быть не меньше одного");
        }
        if (looks > 1 && (isRotatable() || behavior != null || vanillaBase != null || isTranslucent())) {
            throw invalid(entry, "randomLooks работает только с простым непрозрачным кубом");
        }
        if (isRotatable() && hasVariants) {
            throw invalid(entry, "направление нельзя сочетать со ступенями и плитами");
        }
        if (isRotatable() && behavior != null) {
            throw invalid(entry, "направление нельзя сочетать со своим классом блока (behavior): у направления свой класс");
        }
        if (isTranslucent() && !isNoOcclusion()) {
            throw invalid(entry, "прозрачный блок (TRANSLUCENT) должен быть и NO_OCCLUSION, иначе у соседей срежутся грани");
        }
        if (isTranslucent() && (hasVariants || isRotatable())) {
            throw invalid(entry, "прозрачным может быть только простой куб: без ступеней, плит и направления");
        }
        if (hasVariants && !entry.faces().uniformSides()) {
            throw invalid(entry, "со ступенями и плитами боковые текстуры (north, east, south, west) должны совпадать");
        }
        if (level() != DecorToolLevel.NONE && tool() == DecorTool.NONE) {
            throw invalid(entry, "уровень инструмента задан, а инструмент — NONE");
        }
        if (lightLevel() < 0 || lightLevel() > 15) {
            throw invalid(entry, "уровень света должен быть от 0 до 15");
        }
    }

    private static IllegalStateException invalid(DecorEntry entry, String message) {
        return new IllegalStateException("Decor block " + entry.name() + ": " + message);
    }
}

package com.netut.sudustrial.register.entity.fox_girl;

import com.netut.sudustrial.Sudustrial;
import com.netut.sudustrial.fox_girl.entity.FoxGirlEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class RegisterFoxGirlEntity {
    public static final ResourceKey<EntityType<?>> FOX_GIRL_KEY = ResourceKey.create(
            Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Sudustrial.MOD_ID, "fox_girl")
    );

    public static final EntityType<FoxGirlEntity> FOX_GIRL = EntityType.Builder.<FoxGirlEntity>of(FoxGirlEntity::new, MobCategory.CREATURE)
            .sized(0.6F, 1.8F)
            .eyeHeight(1.52F)
            .clientTrackingRange(10)
            .build(FOX_GIRL_KEY);

    public static void register() {
        Registry.register(BuiltInRegistries.ENTITY_TYPE, FOX_GIRL_KEY, FOX_GIRL);
        FabricDefaultAttributeRegistry.register(FOX_GIRL, FoxGirlEntity.createAttributes());
    }
}

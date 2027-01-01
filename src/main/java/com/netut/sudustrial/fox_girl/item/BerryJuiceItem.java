package com.netut.sudustrial.fox_girl.item;

import com.netut.sudustrial.fox_girl.entity.FoxGirlEntity;
import com.netut.sudustrial.fox_girl.entity.FoxGirlMode;
import com.netut.sudustrial.fox_girl.entity.FoxGirlVariant;
import com.netut.sudustrial.register.entity.fox_girl.RegisterFoxGirlEntity;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.fox.Fox;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;

// Ягодный сок: приручает взрослую ванильную лису и превращает её в лису-девочку
public class BerryJuiceItem extends Item {
    private static final float TAME_CHANCE = 0.2F;

    public BerryJuiceItem(Properties properties) {
        super(properties);
    }

    @Override
    @NonNull
    public InteractionResult interactLivingEntity(@NonNull ItemStack stack, @NonNull Player player, @NonNull LivingEntity target, @NonNull InteractionHand hand) {
        if (!(target instanceof Fox fox) || !fox.isAlive()) {
            return InteractionResult.PASS;
        }
        if (!(fox.level() instanceof ServerLevel level)) {
            return InteractionResult.SUCCESS;
        }
        if (fox.isBaby()) {
            player.sendOverlayMessage(Component.translatable("message.sudustrial.fox_girl.baby"));
            return InteractionResult.SUCCESS;
        }

        FoxGirlEntity girl = RegisterFoxGirlEntity.FOX_GIRL.create(level, EntitySpawnReason.CONVERSION);
        if (girl == null) {
            return InteractionResult.PASS;
        }
        girl.snapTo(fox.getX(), fox.getY(), fox.getZ(), fox.getYRot(), fox.getXRot());
        // Девочка выше лисы: в норе или под низким потолком она бы задохнулась
        if (!level.noCollision(girl, girl.getBoundingBox())) {
            player.sendOverlayMessage(Component.translatable("message.sudustrial.fox_girl.no_space"));
            return InteractionResult.SUCCESS;
        }

        stack.consume(1, player);
        if (level.getRandom().nextFloat() >= TAME_CHANCE) {
            particles(level, fox, ParticleTypes.SMOKE);
            return InteractionResult.SUCCESS;
        }

        girl.setYHeadRot(fox.getYHeadRot());
        girl.setYBodyRot(fox.getYRot());
        girl.setVariant(fox.getVariant() == Fox.Variant.SNOW ? FoxGirlVariant.WINTER : FoxGirlVariant.CLASSIC);
        if (fox.getCustomName() != null) {
            girl.setCustomName(fox.getCustomName());
            girl.setCustomNameVisible(fox.isCustomNameVisible());
        }
        // Предмет изо рта переходит в правую руку
        girl.setItemSlot(EquipmentSlot.MAINHAND, fox.getMainHandItem().copy());
        girl.setGuaranteedDrop(EquipmentSlot.MAINHAND);
        girl.setPersistenceRequired();
        girl.tame(player);
        girl.setMode(FoxGirlMode.SIT);

        fox.dropLeash();
        fox.discard();
        level.addFreshEntity(girl);
        particles(level, girl, ParticleTypes.HEART);
        return InteractionResult.SUCCESS;
    }

    private static void particles(ServerLevel level, Entity entity, ParticleOptions particle) {
        level.sendParticles(particle, entity.getX(), entity.getY(0.8), entity.getZ(), 7, 0.4, 0.4, 0.4, 0.02);
    }
}

package com.netut.sudustrial.fox_girl.entity;

import com.netut.sudustrial.decorative.item.standart.FoodItem;
import com.netut.sudustrial.register.item.decorative.RegisterDecorItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.NonNull;

public class FoxGirlEntity extends TamableAnimal {
    private static final EntityDataAccessor<String> VARIANT =
            SynchedEntityData.defineId(FoxGirlEntity.class, EntityDataSerializers.STRING);
    private static final String VARIANT_KEY = "Variant";
    private static final String MODE_KEY = "Mode";
    private static final float JUICE_HEAL = 6.0F;

    private FoxGirlMode mode = FoxGirlMode.WANDER;

    public FoxGirlEntity(EntityType<? extends FoxGirlEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.ATTACK_DAMAGE, 1.0)
                .add(Attributes.FOLLOW_RANGE, 16.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this) {
            // Без этой проверки прирученный моб садится, пока хозяина нет в мире
            @Override
            public boolean canUse() {
                return isOrderedToSit() && super.canUse();
            }
        });
        this.goalSelector.addGoal(4, new FollowOwnerGoal(this, 1.0, 8.0F, 3.0F) {
            @Override
            public boolean canUse() {
                return mode == FoxGirlMode.FOLLOW && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return mode == FoxGirlMode.FOLLOW && super.canContinueToUse();
            }
        });
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8) {
            @Override
            public boolean canUse() {
                return mode == FoxGirlMode.WANDER && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return mode == FoxGirlMode.WANDER && super.canContinueToUse();
            }
        });
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    }

    public FoxGirlVariant getVariant() {
        return FoxGirlVariant.byId(this.entityData.get(VARIANT));
    }

    public void setVariant(FoxGirlVariant variant) {
        this.entityData.set(VARIANT, variant.id());
    }

    public FoxGirlMode getMode() {
        return mode;
    }

    public void setMode(FoxGirlMode mode) {
        this.mode = mode;
        setOrderedToSit(mode == FoxGirlMode.SIT);
        getNavigation().stop();
    }

    // ПКМ хозяина: сок лечит, остальное переключает режим (пока нет меню)
    @Override
    @NonNull
    public InteractionResult mobInteract(Player player, @NonNull InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!isTame() || !isOwnedBy(player) || stack.is(Items.NAME_TAG) || stack.is(Items.LEAD)) {
            return super.mobInteract(player, hand);
        }
        if (stack.is(RegisterDecorItems.get(FoodItem.SWEET_BERRIES_JUICE))) {
            if (level() instanceof ServerLevel serverLevel && getHealth() < getMaxHealth()) {
                stack.consume(1, player);
                heal(JUICE_HEAL);
                playSound(SoundEvents.FOX_EAT, 1.0F, 1.0F);
                serverLevel.sendParticles(ParticleTypes.HEART, getX(), getY(0.8), getZ(), 4, 0.3, 0.3, 0.3, 0.02);
            }
            return InteractionResult.SUCCESS;
        }
        if (hand != InteractionHand.MAIN_HAND) {
            return InteractionResult.PASS;
        }
        if (!level().isClientSide()) {
            setMode(mode.next());
            player.sendOverlayMessage(Component.translatable(
                    "message.sudustrial.fox_girl.mode." + mode.id(), getDisplayName()));
        }
        return InteractionResult.SUCCESS;
    }

    // Как собака: от удара встаёт
    @Override
    public boolean hurtServer(@NonNull ServerLevel level, @NonNull DamageSource source, float amount) {
        boolean hurt = super.hurtServer(level, source, amount);
        if (hurt && mode == FoxGirlMode.SIT) {
            setMode(FoxGirlMode.FOLLOW);
        }
        return hurt;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NonNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(VARIANT, FoxGirlVariant.CLASSIC.id());
    }

    @Override
    protected void addAdditionalSaveData(@NonNull ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putString(VARIANT_KEY, getVariant().id());
        output.putString(MODE_KEY, mode.id());
    }

    @Override
    protected void readAdditionalSaveData(@NonNull ValueInput input) {
        super.readAdditionalSaveData(input);
        setVariant(FoxGirlVariant.byId(input.getStringOr(VARIANT_KEY, FoxGirlVariant.CLASSIC.id())));
        setMode(FoxGirlMode.byId(input.getStringOr(MODE_KEY, FoxGirlMode.WANDER.id())));
    }

    // Лисы-девочки не размножаются
    @Override
    public boolean isFood(@NonNull ItemStack stack) {
        return false;
    }

    @Override
    public AgeableMob getBreedOffspring(@NonNull ServerLevel level, @NonNull AgeableMob partner) {
        return null;
    }
}

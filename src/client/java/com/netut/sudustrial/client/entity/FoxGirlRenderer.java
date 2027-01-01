package com.netut.sudustrial.client.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.netut.sudustrial.Sudustrial;
import com.netut.sudustrial.fox_girl.entity.FoxGirlEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

public class FoxGirlRenderer extends MobRenderer<FoxGirlEntity, FoxGirlRenderState, FoxGirlModel> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(Sudustrial.MOD_ID, "fox_girl"), "main");
    private static final Identifier CLASSIC = texture("classic");
    private static final Identifier WINTER = texture("winter");
    // Как у игрока: модель чуть меньше своих размеров в пикселях
    private static final float SCALE = 0.9375F;

    public FoxGirlRenderer(EntityRendererProvider.Context context) {
        super(context, new FoxGirlModel(context.bakeLayer(LAYER)), 0.5F);
    }

    private static Identifier texture(String name) {
        return Identifier.fromNamespaceAndPath(Sudustrial.MOD_ID, "textures/entity/fox_girl/" + name + ".png");
    }

    @Override
    @NonNull
    public FoxGirlRenderState createRenderState() {
        return new FoxGirlRenderState();
    }

    @Override
    public void extractRenderState(@NonNull FoxGirlEntity entity, @NonNull FoxGirlRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.variant = entity.getVariant();
        state.sitting = entity.isInSittingPose();
    }

    @Override
    @NonNull
    public Identifier getTextureLocation(FoxGirlRenderState state) {
        return switch (state.variant) {
            case CLASSIC -> CLASSIC;
            case WINTER -> WINTER;
        };
    }

    @Override
    protected void scale(@NonNull FoxGirlRenderState state, PoseStack poseStack) {
        poseStack.scale(SCALE, SCALE, SCALE);
    }
}

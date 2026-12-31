package com.netut.sudustrial.client.entity;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

// Анимации. Значения в градусах перенесены из animation.idle и animation.walk в .bbmodel
public class FoxGirlModel extends EntityModel<FoxGirlRenderState> {
    private final ModelPart torso;
    private final ModelPart head;
    private final ModelPart earLeft;
    private final ModelPart armLeft;
    private final ModelPart armRight;
    private final ModelPart forearmLeft;
    private final ModelPart forearmRight;
    private final ModelPart legLeft;
    private final ModelPart legRight;
    private final ModelPart shinLeft;
    private final ModelPart shinRight;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart tail3;

    public FoxGirlModel(ModelPart root) {
        super(root);
        ModelPart body = root.getChild("root").getChild("body");
        this.torso = body.getChild("torso");
        this.head = torso.getChild("head");
        this.earLeft = head.getChild("ear_left");
        this.armLeft = torso.getChild("arm_left");
        this.armRight = torso.getChild("arm_right");
        this.forearmLeft = armLeft.getChild("forearm_left");
        this.forearmRight = armRight.getChild("forearm_right");
        ModelPart pelvis = body.getChild("pelvis");
        this.legLeft = pelvis.getChild("leg_left");
        this.legRight = pelvis.getChild("leg_right");
        this.shinLeft = legLeft.getChild("shin_left");
        this.shinRight = legRight.getChild("shin_right");
        this.tail1 = pelvis.getChild("tail_1");
        this.tail2 = tail1.getChild("tail_2");
        this.tail3 = tail2.getChild("tail_3");
    }

    @Override
    public void setupAnim(FoxGirlRenderState state) {
        super.setupAnim(state);
        head.yRot = state.yRot * Mth.DEG_TO_RAD;
        head.xRot = state.xRot * Mth.DEG_TO_RAD;

        // ageInTicks в тиках, цикл покоя длится 2 секунды
        float seconds = state.ageInTicks / 20.0F;
        float breath = Mth.cos(seconds * Mth.PI);
        float walk = Math.min(1.0F, state.walkAnimationSpeed * 1.6F);
        float phase = state.walkAnimationPos * 0.6662F;
        float cos = Mth.cos(phase);
        float sin = Mth.sin(phase);

        torso.xRot += degrees(-1.25F * (1.0F - breath));
        earLeft.zRot += degrees(earTwitch(seconds % 2.0F));

        // Хвост: в покое качается медленно, на ходу быстрее и только у основания
        tail1.yRot += degrees(Mth.lerp(walk, 10.0F * breath, 16.0F * cos));
        tail2.yRot += degrees(12.0F * breath * (1.0F - walk));
        tail3.yRot += degrees(14.0F * breath * (1.0F - walk));

        legLeft.xRot += degrees(24.0F * cos * walk);
        legRight.xRot += degrees(-24.0F * cos * walk);
        shinLeft.xRot += degrees(Math.max(4.0F, 8.0F + 14.0F * sin) * walk);
        shinRight.xRot += degrees(Math.max(4.0F, 8.0F - 14.0F * sin) * walk);
        armLeft.xRot += degrees(-18.0F * cos * walk);
        armRight.xRot += degrees(18.0F * cos * walk);
        forearmLeft.xRot += degrees((-8.0F - 4.0F * cos) * walk);
        forearmRight.xRot += degrees((-8.0F + 4.0F * cos) * walk);
    }

    // Подёргивание левого уха в середине цикла покоя
    private static float earTwitch(float time) {
        float distance = Math.abs(time - 1.0F);
        return distance < 0.15F ? -10.0F * (1.0F - distance / 0.15F) : 0.0F;
    }

    private static float degrees(float value) {
        return value * Mth.DEG_TO_RAD;
    }
}

package com.netut.sudustrial.client.entity;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

// Файл создан скриптом tools/bbmodel_to_java.py, руками не править
public final class FoxGirlMesh {
    private FoxGirlMesh() {
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition model = mesh.getRoot();

        PartDefinition root = model.addOrReplaceChild("root",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, -12.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso",
                CubeListBuilder.create()
                        .texOffs(16, 11).addBox(-3.1F, -5.6F, -1.75F, 6.2F, 3.6F, 3.5F)
                        .texOffs(93, 19).addBox(-2.65F, -2.2F, -1.55F, 5.3F, 2.2F, 3.1F)
                        .texOffs(0, 31).addBox(-1.6F, -6.0F, -1.8F, 3.2F, 0.8F, 3.6F)
                        .texOffs(0, 25).addBox(-2.25F, -0.1F, -1.4F, 4.5F, 2.3F, 2.8F)
                        .texOffs(57, 31).addBox(-1.05F, -7.0F, -1.05F, 2.1F, 1.6F, 2.1F),
                PartPose.offset(0.0F, -3.6F, 0.0F));
        torso.addOrReplaceChild("chest_contour",
                CubeListBuilder.create()
                        .texOffs(42, 31).addBox(-2.9F, -0.1F, -0.6F, 5.8F, 2.7F, 1.25F),
                PartPose.offsetAndRotation(0.0F, -4.9F, -1.3F, -0.192F, 0.0F, 0.0F));
        PartDefinition arm_left = torso.addOrReplaceChild("arm_left",
                CubeListBuilder.create()
                        .texOffs(110, 19).addBox(-1.0F, -0.5F, -1.25F, 2.0F, 2.8F, 2.5F)
                        .texOffs(78, 31).addBox(-0.95F, 2.2F, -1.3F, 2.0F, 0.7F, 2.6F)
                        .texOffs(94, 25).addBox(-0.7F, 2.8F, -0.95F, 1.4F, 2.7F, 1.9F),
                PartPose.offset(4.1F, -4.9F, 0.0F));
        arm_left.addOrReplaceChild("forearm_left",
                CubeListBuilder.create()
                        .texOffs(63, 25).addBox(-0.6F, -0.1F, -0.85F, 1.25F, 2.9F, 1.7F)
                        .texOffs(66, 31).addBox(-0.65F, 2.7F, -0.8F, 1.35F, 1.7F, 1.6F),
                PartPose.offset(-0.05F, 5.5F, 0.0F));
        PartDefinition arm_right = torso.addOrReplaceChild("arm_right",
                CubeListBuilder.create()
                        .texOffs(119, 19).addBox(-1.0F, -0.5F, -1.25F, 2.0F, 2.8F, 2.5F)
                        .texOffs(88, 31).addBox(-1.05F, 2.2F, -1.3F, 2.0F, 0.7F, 2.6F)
                        .texOffs(101, 25).addBox(-0.7F, 2.8F, -0.95F, 1.4F, 2.7F, 1.9F),
                PartPose.offset(-4.1F, -4.9F, 0.0F));
        arm_right.addOrReplaceChild("forearm_right",
                CubeListBuilder.create()
                        .texOffs(69, 25).addBox(-0.65F, -0.1F, -0.85F, 1.25F, 2.9F, 1.7F)
                        .texOffs(72, 31).addBox(-0.7F, 2.7F, -0.8F, 1.35F, 1.7F, 1.6F),
                PartPose.offset(0.05F, 5.5F, 0.0F));
        PartDefinition head = torso.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.2F, -6.4F, -2.8F, 6.4F, 5.3F, 5.6F)
                        .texOffs(95, 11).addBox(-2.95F, -1.1F, -2.8F, 5.9F, 0.55F, 5.6F)
                        .texOffs(73, 11).addBox(-2.65F, -0.55F, -2.8F, 5.3F, 0.55F, 5.6F),
                PartPose.offset(0.0F, -6.8F, 0.0F));
        PartDefinition hair = head.addOrReplaceChild("hair",
                CubeListBuilder.create()
                        .texOffs(48, 0).addBox(-3.5F, -2.7F, -3.0F, 7.0F, 2.4F, 6.0F)
                        .texOffs(9, 19).addBox(-3.1F, -3.2F, -2.5F, 6.2F, 0.7F, 5.0F)
                        .texOffs(56, 19).addBox(-3.6F, -1.1F, 1.9F, 7.2F, 4.0F, 1.6F)
                        .texOffs(24, 0).addBox(2.75F, -0.7F, -2.5F, 1.0F, 5.0F, 4.6F)
                        .texOffs(36, 0).addBox(-3.75F, -0.7F, -2.5F, 1.0F, 5.0F, 4.6F)
                        .texOffs(0, 36).addBox(-3.35F, -2.4F, -3.15F, 6.7F, 2.1F, 0.5F)
                        .texOffs(37, 36).addBox(-0.7F, -0.6F, -3.22F, 1.4F, 1.3F, 0.47F)
                        .texOffs(15, 36).addBox(1.7F, -0.6F, -3.2F, 1.6F, 1.9F, 0.48F)
                        .texOffs(20, 36).addBox(-3.3F, -0.6F, -3.2F, 1.6F, 1.9F, 0.48F)
                        .texOffs(25, 36).addBox(2.85F, 1.1F, -2.98F, 0.6F, 2.0F, 0.38F)
                        .texOffs(27, 36).addBox(-3.45F, 1.1F, -2.98F, 0.6F, 2.0F, 0.38F),
                PartPose.offset(0.0F, -4.1F, 0.0F));
        hair.addOrReplaceChild("hair_back_lower",
                CubeListBuilder.create()
                        .texOffs(75, 25).addBox(-3.8F, -0.2F, -0.7F, 7.6F, 3.0F, 1.6F),
                PartPose.offsetAndRotation(0.0F, 2.7F, 2.8F, 0.1396F, 0.0F, 0.0F));
        hair.addOrReplaceChild("hair_flare_left",
                CubeListBuilder.create()
                        .texOffs(15, 25).addBox(-0.2F, -0.2F, -1.6F, 0.95F, 1.6F, 3.2F),
                PartPose.offsetAndRotation(3.3F, 3.7F, 0.0F, 0.0F, 0.0F, 0.2094F));
        hair.addOrReplaceChild("hair_flare_right",
                CubeListBuilder.create()
                        .texOffs(24, 25).addBox(-0.75F, -0.2F, -1.6F, 0.95F, 1.6F, 3.2F),
                PartPose.offsetAndRotation(-3.3F, 3.7F, 0.0F, 0.0F, 0.0F, -0.2094F));
        head.addOrReplaceChild("ear_left",
                CubeListBuilder.create()
                        .texOffs(108, 25).addBox(-1.1F, -2.7F, -0.8F, 2.2F, 2.8F, 1.6F)
                        .texOffs(98, 31).addBox(-0.8F, -4.2F, -0.65F, 1.6F, 1.7F, 1.25F)
                        .texOffs(29, 36).addBox(-0.45F, -5.4F, -0.5F, 0.9F, 1.3F, 0.85F)
                        .texOffs(110, 31).addBox(-0.7F, -2.8F, -0.95F, 1.4F, 2.5F, 0.35F),
                PartPose.offsetAndRotation(2.3F, -6.2F, 0.1F, 0.0F, 0.0F, -0.1396F));
        head.addOrReplaceChild("ear_right",
                CubeListBuilder.create()
                        .texOffs(116, 25).addBox(-1.1F, -2.7F, -0.8F, 2.2F, 2.8F, 1.6F)
                        .texOffs(104, 31).addBox(-0.8F, -4.2F, -0.65F, 1.6F, 1.7F, 1.25F)
                        .texOffs(33, 36).addBox(-0.45F, -5.4F, -0.5F, 0.9F, 1.3F, 0.85F)
                        .texOffs(114, 31).addBox(-0.7F, -2.8F, -0.95F, 1.4F, 2.5F, 0.35F),
                PartPose.offsetAndRotation(-2.3F, -6.2F, 0.1F, 0.0F, 0.0F, 0.1396F));
        PartDefinition pelvis = body.addOrReplaceChild("pelvis",
                CubeListBuilder.create()
                        .texOffs(74, 19).addBox(-2.85F, -2.1F, -1.75F, 5.7F, 2.1F, 3.5F)
                        .texOffs(51, 11).addBox(-3.3F, -0.6F, -2.0F, 6.6F, 2.4F, 4.0F)
                        .texOffs(33, 25).addBox(0.2F, 1.6F, -2.0F, 3.15F, 0.8F, 4.0F)
                        .texOffs(48, 25).addBox(-3.35F, 1.6F, -2.0F, 3.15F, 0.8F, 4.0F),
                PartPose.offset(0.0F, 0.6F, 0.0F));
        PartDefinition leg_left = pelvis.addOrReplaceChild("leg_left",
                CubeListBuilder.create()
                        .texOffs(92, 0).addBox(-1.27F, 0.0F, -1.35F, 2.55F, 4.8F, 2.7F),
                PartPose.offset(1.72F, 1.8F, 0.0F));
        leg_left.addOrReplaceChild("shin_left",
                CubeListBuilder.create()
                        .texOffs(118, 11).addBox(-1.02F, -0.1F, -1.1F, 2.05F, 3.8F, 2.2F)
                        .texOffs(14, 31).addBox(-1.02F, 3.65F, -1.8F, 2.05F, 1.25F, 2.95F),
                PartPose.offset(0.0F, 4.7F, 0.0F));
        PartDefinition leg_right = pelvis.addOrReplaceChild("leg_right",
                CubeListBuilder.create()
                        .texOffs(103, 0).addBox(-1.28F, 0.0F, -1.35F, 2.55F, 4.8F, 2.7F),
                PartPose.offset(-1.72F, 1.8F, 0.0F));
        leg_right.addOrReplaceChild("shin_right",
                CubeListBuilder.create()
                        .texOffs(0, 19).addBox(-1.03F, -0.1F, -1.1F, 2.05F, 3.8F, 2.2F)
                        .texOffs(24, 31).addBox(-1.03F, 3.65F, -1.8F, 2.05F, 1.25F, 2.95F),
                PartPose.offset(0.0F, 4.7F, 0.0F));
        PartDefinition tail_1 = pelvis.addOrReplaceChild("tail_1",
                CubeListBuilder.create()
                        .texOffs(32, 19).addBox(-1.4F, -1.4F, -0.3F, 2.8F, 2.8F, 2.8F),
                PartPose.offsetAndRotation(0.0F, 0.8F, 1.8F, 0.3142F, 0.0F, 0.0F));
        PartDefinition tail_2 = tail_1.addOrReplaceChild("tail_2",
                CubeListBuilder.create()
                        .texOffs(0, 11).addBox(-2.2F, -2.0F, -0.2F, 4.4F, 4.0F, 3.4F),
                PartPose.offsetAndRotation(0.0F, 0.8F, 2.2F, 0.384F, 0.0F, 0.0F));
        PartDefinition tail_3 = tail_2.addOrReplaceChild("tail_3",
                CubeListBuilder.create()
                        .texOffs(74, 0).addBox(-2.6F, -2.4F, -0.2F, 5.2F, 4.8F, 3.6F),
                PartPose.offsetAndRotation(0.0F, 1.2F, 2.8F, 0.2094F, 0.0F, 0.0F));
        PartDefinition tail_4 = tail_3.addOrReplaceChild("tail_4",
                CubeListBuilder.create()
                        .texOffs(36, 11).addBox(-2.1F, -2.4F, -0.2F, 4.2F, 4.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.4F, 3.0F, -0.2793F, 0.0F, 0.0F));
        PartDefinition tail_5 = tail_4.addOrReplaceChild("tail_5",
                CubeListBuilder.create()
                        .texOffs(44, 19).addBox(-1.5F, -2.0F, -0.2F, 3.0F, 3.0F, 2.6F),
                PartPose.offsetAndRotation(0.0F, -0.6F, 2.4F, -0.3491F, 0.0F, 0.0F));
        tail_5.addOrReplaceChild("tail_tip",
                CubeListBuilder.create()
                        .texOffs(34, 31).addBox(-0.9F, -1.2F, -0.2F, 1.8F, 2.2F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -1.2F, 2.0F, -0.3142F, 0.0F, 0.0F));

        return LayerDefinition.create(mesh, 128, 128);
    }
}

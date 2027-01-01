// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.models;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/**
 * Mesh shared by the mother spider, the baby spider and the grown baby. Part names, pivots and rest
 * angles are those of the vanilla {@code SpiderModel}, which animates it.
 */
public final class ModelSpiderFamily {

    private ModelSpiderFamily() {}

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 19).addBox(-4.0F, -4.0F, -7.0F, 8.0F, 7.0F, 7.0F)
                .texOffs(36, 41).addBox(-3.0F, -5.0F, -6.0F, 6.0F, 1.0F, 5.0F)
                .texOffs(12, 44).addBox(-2.25F, 2.0F, -9.0F, 2.0F, 3.0F, 3.0F)
                .texOffs(12, 44).addBox(0.25F, 2.0F, -9.0F, 2.0F, 3.0F, 3.0F)
                .texOffs(40, 51).addBox(-1.75F, 5.0F, -8.75F, 1.0F, 2.0F, 1.0F)
                .texOffs(40, 51).addBox(0.75F, 5.0F, -8.75F, 1.0F, 2.0F, 1.0F)
                .texOffs(58, 0).addBox(-3.75F, 1.5F, -8.5F, 1.0F, 4.0F, 2.0F)
                .texOffs(58, 0).addBox(2.75F, 1.5F, -8.5F, 1.0F, 4.0F, 2.0F),
                PartPose.offset(0.0F, 15.0F, -3.0F));
        root.addOrReplaceChild("body0", CubeListBuilder.create()
                .texOffs(30, 19).addBox(-3.0F, -3.0F, -3.5F, 6.0F, 5.0F, 8.0F),
                PartPose.offset(0.0F, 15.0F, 0.0F));
        root.addOrReplaceChild("body1", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5.0F, -4.5F, -5.0F, 10.0F, 9.0F, 10.0F)
                .texOffs(0, 33).addBox(-6.0F, -2.5F, -3.0F, 12.0F, 5.0F, 6.0F)
                .texOffs(36, 32).addBox(-4.0F, -3.5F, 5.0F, 8.0F, 7.0F, 2.0F)
                .texOffs(44, 51).addBox(-1.25F, 0.5F, 7.0F, 1.0F, 2.0F, 1.0F)
                .texOffs(44, 51).addBox(0.25F, 0.5F, 7.0F, 1.0F, 2.0F, 1.0F),
                PartPose.offset(0.0F, 15.0F, 9.0F));
        PartDefinition rightHindLeg = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-4.0F, 15.0F, 2.0F, 0.0F, 0.7853982F, -0.7853982F));
        rightHindLeg.addOrReplaceChild("right_hind_leg_upper", CubeListBuilder.create()
                .texOffs(20, 51).addBox(-7.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9075712F));
        rightHindLeg.addOrReplaceChild("right_hind_leg_lower", CubeListBuilder.create()
                .texOffs(0, 44).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F)
                .texOffs(42, 47).addBox(-9.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F)
                .texOffs(48, 53).addBox(-14.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(-4.30963F, -5.516075F, 0.0F, 0.0F, 0.0F, -0.3915458F));
        PartDefinition leftHindLeg = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(4.0F, 15.0F, 2.0F, 0.0F, -0.7853982F, 0.7853982F));
        leftHindLeg.addOrReplaceChild("left_hind_leg_upper", CubeListBuilder.create()
                .texOffs(0, 50).addBox(-1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.9075712F));
        leftHindLeg.addOrReplaceChild("left_hind_leg_lower", CubeListBuilder.create()
                .texOffs(0, 44).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F)
                .texOffs(22, 47).addBox(1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F)
                .texOffs(48, 51).addBox(9.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(4.30963F, -5.516075F, 0.0F, 0.0F, 0.0F, 0.3915458F));
        PartDefinition rightMiddleHindLeg = root.addOrReplaceChild("right_middle_hind_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-4.0F, 15.0F, 1.0F, 0.0F, 0.3926991F, -0.5811946F));
        rightMiddleHindLeg.addOrReplaceChild("right_middle_hind_leg_upper", CubeListBuilder.create()
                .texOffs(20, 51).addBox(-7.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9075712F));
        rightMiddleHindLeg.addOrReplaceChild("right_middle_hind_leg_lower", CubeListBuilder.create()
                .texOffs(0, 44).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F)
                .texOffs(42, 47).addBox(-9.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F)
                .texOffs(48, 53).addBox(-14.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(-4.30963F, -5.516075F, 0.0F, 0.0F, 0.0F, -0.3789395F));
        PartDefinition leftMiddleHindLeg = root.addOrReplaceChild("left_middle_hind_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(4.0F, 15.0F, 1.0F, 0.0F, -0.3926991F, 0.5811946F));
        leftMiddleHindLeg.addOrReplaceChild("left_middle_hind_leg_upper", CubeListBuilder.create()
                .texOffs(0, 50).addBox(-1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.9075712F));
        leftMiddleHindLeg.addOrReplaceChild("left_middle_hind_leg_lower", CubeListBuilder.create()
                .texOffs(0, 44).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F)
                .texOffs(22, 47).addBox(1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F)
                .texOffs(48, 51).addBox(9.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(4.30963F, -5.516075F, 0.0F, 0.0F, 0.0F, 0.3789395F));
        PartDefinition rightMiddleFrontLeg = root.addOrReplaceChild("right_middle_front_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-4.0F, 15.0F, 0.0F, 0.0F, -0.3926991F, -0.5811946F));
        rightMiddleFrontLeg.addOrReplaceChild("right_middle_front_leg_upper", CubeListBuilder.create()
                .texOffs(20, 51).addBox(-7.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9075712F));
        rightMiddleFrontLeg.addOrReplaceChild("right_middle_front_leg_lower", CubeListBuilder.create()
                .texOffs(0, 44).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F)
                .texOffs(42, 47).addBox(-9.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F)
                .texOffs(48, 53).addBox(-14.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(-4.30963F, -5.516075F, 0.0F, 0.0F, 0.0F, -0.3789395F));
        PartDefinition leftMiddleFrontLeg = root.addOrReplaceChild("left_middle_front_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(4.0F, 15.0F, 0.0F, 0.0F, 0.3926991F, 0.5811946F));
        leftMiddleFrontLeg.addOrReplaceChild("left_middle_front_leg_upper", CubeListBuilder.create()
                .texOffs(0, 50).addBox(-1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.9075712F));
        leftMiddleFrontLeg.addOrReplaceChild("left_middle_front_leg_lower", CubeListBuilder.create()
                .texOffs(0, 44).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F)
                .texOffs(22, 47).addBox(1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F)
                .texOffs(48, 51).addBox(9.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(4.30963F, -5.516075F, 0.0F, 0.0F, 0.0F, 0.3789395F));
        PartDefinition rightFrontLeg = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-4.0F, 15.0F, -1.0F, 0.0F, -0.7853982F, -0.7853982F));
        rightFrontLeg.addOrReplaceChild("right_front_leg_upper", CubeListBuilder.create()
                .texOffs(20, 51).addBox(-7.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9075712F));
        rightFrontLeg.addOrReplaceChild("right_front_leg_lower", CubeListBuilder.create()
                .texOffs(0, 44).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F)
                .texOffs(42, 47).addBox(-9.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F)
                .texOffs(48, 53).addBox(-14.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(-4.30963F, -5.516075F, 0.0F, 0.0F, 0.0F, -0.3915458F));
        PartDefinition leftFrontLeg = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(4.0F, 15.0F, -1.0F, 0.0F, 0.7853982F, 0.7853982F));
        leftFrontLeg.addOrReplaceChild("left_front_leg_upper", CubeListBuilder.create()
                .texOffs(0, 50).addBox(-1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.9075712F));
        leftFrontLeg.addOrReplaceChild("left_front_leg_lower", CubeListBuilder.create()
                .texOffs(0, 44).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F)
                .texOffs(22, 47).addBox(1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F)
                .texOffs(48, 51).addBox(9.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(4.30963F, -5.516075F, 0.0F, 0.0F, 0.0F, 0.3915458F));
        return LayerDefinition.create(mesh, 64, 64);
    }
}

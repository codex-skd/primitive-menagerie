// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.models;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/**
 * Mesh for the vanilla {@code SkeletonModel}, using the vanilla part names and pivots.
 *
 * @author Daveyx0
 */
public final class ModelSkeletonWarrior {

    private ModelSkeletonWarrior() {}

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(0, 16).addBox(-4.5F, -8.75F, -4.5F, 9.0F, 3.0F, 9.0F)
                .texOffs(52, 24).addBox(3.75F, -5.75F, -1.4F, 1.0F, 5.0F, 4.0F)
                .texOffs(52, 24).addBox(-4.75F, -5.75F, -1.4F, 1.0F, 5.0F, 4.0F)
                .texOffs(44, 40).addBox(-4.5F, -5.75F, 3.6F, 9.0F, 5.0F, 1.0F)
                .texOffs(30, 52).addBox(-0.5F, -5.75F, -4.75F, 1.0F, 3.0F, 1.0F)
                .texOffs(36, 14).addBox(-0.5F, -9.75F, -4.25F, 1.0F, 1.0F, 9.0F)
                .texOffs(50, 51).addBox(-1.0F, -11.75F, -5.0F, 2.0F, 2.0F, 2.0F)
                .texOffs(36, 24).addBox(-1.0F, -12.75F, -3.0F, 2.0F, 3.0F, 6.0F)
                .texOffs(22, 52).addBox(-1.0F, -11.75F, 3.0F, 2.0F, 2.0F, 2.0F)
                .texOffs(50, 46).addBox(-1.0F, -11.0F, 5.0F, 2.0F, 4.0F, 1.0F),
                PartPose.ZERO);
        head.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.ZERO);
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-1.0F, 0.0F, 0.75F, 2.0F, 12.0F, 1.0F)
                .texOffs(0, 28).addBox(-3.0F, 0.75F, -1.0F, 6.0F, 6.0F, 2.0F)
                .texOffs(26, 47).addBox(-4.0F, 2.25F, -2.0F, 8.0F, 1.0F, 4.0F)
                .texOffs(26, 47).addBox(-4.0F, 4.25F, -2.0F, 8.0F, 1.0F, 4.0F)
                .texOffs(26, 47).addBox(-4.0F, 6.25F, -2.0F, 8.0F, 1.0F, 4.0F)
                .texOffs(56, 33).addBox(-0.5F, 1.0F, -2.25F, 1.0F, 6.0F, 1.0F)
                .texOffs(0, 36).addBox(-4.5F, -0.25F, -2.5F, 9.0F, 2.0F, 5.0F)
                .texOffs(28, 33).addBox(-4.5F, 9.25F, -2.5F, 9.0F, 2.0F, 5.0F)
                .texOffs(34, 52).addBox(-1.0F, 9.0F, -3.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(58, 51).addBox(-4.25F, 11.25F, -2.5F, 2.0F, 3.0F, 1.0F)
                .texOffs(56, 46).addBox(-2.05F, 11.25F, -2.5F, 2.0F, 4.0F, 1.0F)
                .texOffs(58, 51).addBox(0.15F, 11.25F, -2.5F, 2.0F, 3.0F, 1.0F)
                .texOffs(56, 46).addBox(2.35F, 11.25F, -2.5F, 2.0F, 4.0F, 1.0F)
                .texOffs(58, 51).addBox(-4.25F, 11.25F, 1.5F, 2.0F, 3.0F, 1.0F)
                .texOffs(56, 46).addBox(-2.05F, 11.25F, 1.5F, 2.0F, 4.0F, 1.0F)
                .texOffs(58, 51).addBox(0.15F, 11.25F, 1.5F, 2.0F, 3.0F, 1.0F)
                .texOffs(56, 46).addBox(2.35F, 11.25F, 1.5F, 2.0F, 4.0F, 1.0F),
                PartPose.ZERO);
        body.addOrReplaceChild("strap", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-1.0F, -5.0F, -2.75F, 2.0F, 10.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.6F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F)
                .texOffs(14, 43).addBox(-1.5F, 5.5F, -1.5F, 3.0F, 3.0F, 3.0F),
                PartPose.offset(5.0F, 2.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F)
                .texOffs(16, 28).addBox(-1.5F, 5.0F, -1.75F, 3.0F, 5.0F, 3.0F),
                PartPose.offset(2.0F, 12.0F, 0.0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F)
                .texOffs(14, 43).addBox(-1.5F, 5.5F, -1.5F, 3.0F, 3.0F, 3.0F)
                .texOffs(28, 40).addBox(-2.25F, -3.0F, -2.6F, 3.0F, 2.0F, 5.0F)
                .texOffs(0, 43).addBox(-1.95F, -1.0F, -1.9F, 3.0F, 2.0F, 4.0F)
                .texOffs(12, 49).addBox(-1.75F, 1.0F, -1.5F, 2.0F, 1.0F, 3.0F),
                PartPose.offset(-5.0F, 2.0F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F)
                .texOffs(0, 49).addBox(-1.5F, 7.0F, -1.5F, 3.0F, 1.0F, 3.0F),
                PartPose.offset(-2.0F, 12.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }
}

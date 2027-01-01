// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
// Original model by Gibea; its geometry was replaced with a new mesh made for Primitive Menagerie.
package com.skd.primitivemenagerie.client.models;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import com.skd.primitivemenagerie.entity.passive.TravelingMerchant;

/**
 * Traveling merchant model, mirroring the original {@code ModelTravelingMerchant}.
 *
 * @author Daveyx0
 * @author Gibea
 */
public class ModelTravelingMerchant extends EntityModel<LivingEntityRenderState> {

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart legLeft;
    private final ModelPart legRight;
    private final ModelPart armLeftShoulder;
    private final ModelPart armLeftHand;
    private final ModelPart burden1;
    private final ModelPart burden2;
    private final ModelPart armRightShoulder;
    private final ModelPart armRightHand;
    private final ModelPart nose;

    public ModelTravelingMerchant(ModelPart root) {
        super(root);
        this.root = root;
        this.head = root.getChild("Head");
        this.body = root.getChild("Body");
        this.legLeft = root.getChild("LegLeft");
        this.legRight = root.getChild("LegRight");
        this.armLeftShoulder = root.getChild("ArmLeftShoulder");
        this.armLeftHand = root.getChild("ArmLeftHand");
        this.burden1 = root.getChild("Burden1");
        this.burden2 = root.getChild("Burden2");
        this.armRightShoulder = root.getChild("ArmRightShoulder");
        this.armRightHand = root.getChild("ArmRightHand");
        this.nose = root.getChild("Nose");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("Head", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-4.0F, -8.0F, -5.0F, 8.0F, 8.0F, 7.0F)
                .texOffs(42, 39).addBox(-5.0F, -9.0F, -5.5F, 10.0F, 2.0F, 8.0F)
                .texOffs(52, 49).addBox(-3.0F, -10.0F, -3.0F, 6.0F, 1.0F, 5.0F)
                .texOffs(84, 0).addBox(4.0F, -7.0F, -5.5F, 1.0F, 7.0F, 8.0F)
                .texOffs(84, 0).addBox(-5.0F, -7.0F, -5.5F, 1.0F, 7.0F, 8.0F)
                .texOffs(0, 47).addBox(-4.0F, -6.9F, 1.75F, 8.0F, 7.0F, 1.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("Nose", CubeListBuilder.create()
                .texOffs(82, 49).addBox(-1.0F, -3.0F, -7.0F, 2.0F, 3.0F, 2.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("Body", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-5.0F, 0.0F, -4.0F, 8.0F, 10.0F, 6.0F)
                .texOffs(86, 15).addBox(-5.5F, 9.5F, -4.5F, 9.0F, 7.0F, 7.0F)
                .texOffs(78, 39).addBox(-6.0F, -0.5F, -4.75F, 10.0F, 3.0F, 7.0F)
                .texOffs(88, 29).addBox(-6.0F, 7.75F, -5.0F, 10.0F, 2.0F, 8.0F)
                .texOffs(26, 40).addBox(-7.0F, 9.0F, -4.0F, 2.0F, 4.0F, 4.0F),
                PartPose.offset(1.0F, 0.5F, 0.0F));
        root.addOrReplaceChild("LegLeft", CubeListBuilder.create()
                .texOffs(30, 28).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 9.0F, 3.0F)
                .texOffs(12, 29).addBox(-2.0F, 8.0F, -3.0F, 4.0F, 4.0F, 5.0F),
                PartPose.offset(2.0F, 12.0F, -1.0F));
        root.addOrReplaceChild("LegRight", CubeListBuilder.create()
                .texOffs(30, 28).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 9.0F, 3.0F)
                .texOffs(12, 29).addBox(-2.0F, 8.0F, -3.0F, 4.0F, 4.0F, 5.0F),
                PartPose.offset(-2.0F, 12.0F, -1.0F));
        root.addOrReplaceChild("ArmLeftShoulder", CubeListBuilder.create()
                .texOffs(12, 38).addBox(2.0F, -2.0F, -2.0F, 3.0F, 5.0F, 4.0F),
                PartPose.offsetAndRotation(2.0F, 3.0F, 1.0F, 0.6981317F, 0.0F, 0.0F));
        root.addOrReplaceChild("ArmLeftHand", CubeListBuilder.create()
                .texOffs(112, 39).addBox(2.25F, -4.0F, -6.0F, 3.0F, 4.0F, 4.0F)
                .texOffs(112, 47).addBox(2.5F, -6.0F, -5.5F, 2.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(2.0F, 3.0F, 1.0F, 0.6981317F, 0.0F, 0.0F));
        root.addOrReplaceChild("Burden1", CubeListBuilder.create()
                .texOffs(42, 29).addBox(-9.0F, 2.0F, 2.0F, 18.0F, 5.0F, 5.0F)
                .texOffs(30, 16).addBox(5.0F, 1.5F, 1.5F, 1.0F, 6.0F, 6.0F)
                .texOffs(30, 16).addBox(-6.0F, 1.5F, 1.5F, 1.0F, 6.0F, 6.0F),
                PartPose.offset(0.0F, -8.0F, 3.0F));
        root.addOrReplaceChild("Burden2", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, 0.0F, 0.0F, 12.0F, 16.0F, 1.0F)
                .texOffs(54, 15).addBox(-5.0F, 8.0F, 1.0F, 10.0F, 8.0F, 6.0F)
                .texOffs(0, 17).addBox(-5.0F, 1.0F, 1.0F, 10.0F, 7.0F, 5.0F)
                .texOffs(18, 49).addBox(-5.5F, 3.0F, 0.75F, 11.0F, 1.0F, 6.0F)
                .texOffs(98, 49).addBox(6.0F, 1.0F, 2.0F, 3.0F, 1.0F, 1.0F)
                .texOffs(90, 49).addBox(7.0F, 2.0F, 1.5F, 2.0F, 1.0F, 2.0F)
                .texOffs(74, 49).addBox(7.0F, 3.0F, 1.5F, 2.0F, 3.0F, 2.0F)
                .texOffs(90, 49).addBox(7.0F, 6.0F, 1.5F, 2.0F, 1.0F, 2.0F)
                .texOffs(122, 47).addBox(-6.0F, 4.0F, 4.0F, 1.0F, 3.0F, 1.0F)
                .texOffs(0, 29).addBox(-6.25F, 7.0F, 2.0F, 1.0F, 5.0F, 5.0F),
                PartPose.offset(0.0F, -2.0F, 3.0F));
        root.addOrReplaceChild("ArmRightShoulder", CubeListBuilder.create()
                .texOffs(12, 38).addBox(-5.0F, -2.0F, -2.0F, 3.0F, 5.0F, 4.0F),
                PartPose.offsetAndRotation(-2.0F, 3.0F, 1.0F, 0.6981317F, 0.0F, 0.0F));
        root.addOrReplaceChild("ArmRightHand", CubeListBuilder.create()
                .texOffs(112, 39).addBox(-5.25F, -4.0F, -6.0F, 3.0F, 4.0F, 4.0F)
                .texOffs(112, 47).addBox(-4.5F, -6.0F, -5.5F, 2.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(-2.0F, 3.0F, 1.0F, 0.6981317F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }


    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;

        this.head.yRot = netHeadYaw * 0.017453292F;
        this.head.xRot = headPitch * 0.017453292F;
        this.nose.xRot = this.head.xRot;
        this.nose.yRot = this.head.yRot;
        this.legRight.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
        this.legLeft.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount * 0.5F;
        this.legRight.yRot = 0.0F;
        this.legLeft.yRot = 0.0F;
    }
}

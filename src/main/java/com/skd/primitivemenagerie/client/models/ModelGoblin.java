// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.models;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;

import com.skd.primitivemenagerie.entity.monster.Goblin;

/**
 * Goblin model, mirroring the original {@code ModelGoblin}, which extended the vanilla biped model.
 * The biped walk and head maths inherited from {@code ModelBiped} are reproduced by hand here.
 *
 * @author Daveyx0
 */
public class ModelGoblin extends EntityModel<ArmedEntityRenderState> implements ArmedModel<ArmedEntityRenderState> {

    private final ModelPart root;
    private final ModelPart bipedHead;
    private final ModelPart bipedHeadwear;
    private final ModelPart bipedBody;
    private final ModelPart bipedLeftLeg;
    private final ModelPart bipedRightLeg;
    private final ModelPart bipedRightArm;
    private final ModelPart bipedLeftArm;
    private final ModelPart nose;
    private final ModelPart ear1;
    private final ModelPart ear2;
    private final ModelPart helmet;
    private final ModelPart armor;
    private final ModelPart bag;

    public ModelGoblin(ModelPart root) {
        super(root);
        this.root = root;
        this.bipedHead = root.getChild("bipedHead");
        this.bipedHeadwear = root.getChild("bipedHeadwear");
        this.bipedBody = root.getChild("bipedBody");
        this.bipedLeftLeg = root.getChild("bipedLeftLeg");
        this.bipedRightLeg = root.getChild("bipedRightLeg");
        this.bipedRightArm = root.getChild("bipedRightArm");
        this.bipedLeftArm = root.getChild("bipedLeftArm");
        this.nose = this.bipedHead.getChild("Nose");
        this.ear1 = this.bipedHead.getChild("Ear1");
        this.ear2 = this.bipedHead.getChild("Ear2");
        this.helmet = this.bipedHead.getChild("Helmet");
        this.armor = root.getChild("Armor");
        this.bag = root.getChild("Bag");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition bipedHead = root.addOrReplaceChild("bipedHead", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-5.0F, -7.0F, -5.0F, 10.0F, 7.0F, 8.0F)
                .texOffs(76, 34).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 2.0F, 6.0F),
                PartPose.offset(0.0F, 7.0F, -3.0F));
        bipedHead.addOrReplaceChild("Nose", CubeListBuilder.create()
                .texOffs(32, 42).addBox(-1.5F, -4.0F, -8.0F, 3.0F, 3.0F, 4.0F)
                .texOffs(12, 43).addBox(-1.0F, -1.0F, -8.25F, 2.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3490659F, 0.0F, 0.0F));
        bipedHead.addOrReplaceChild("Ear1", CubeListBuilder.create()
                .texOffs(88, 42).addBox(4.0F, -6.0F, -1.0F, 5.0F, 4.0F, 1.0F)
                .texOffs(20, 46).addBox(9.0F, -5.5F, -1.0F, 3.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.35F, -0.22F));
        bipedHead.addOrReplaceChild("Ear2", CubeListBuilder.create()
                .texOffs(88, 42).addBox(-9.0F, -6.0F, -1.0F, 5.0F, 4.0F, 1.0F)
                .texOffs(20, 46).addBox(-12.0F, -5.5F, -1.0F, 3.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.35F, 0.22F));
        bipedHead.addOrReplaceChild("Helmet", CubeListBuilder.create()
                .texOffs(42, 15).addBox(-5.5F, -8.0F, -4.5F, 11.0F, 3.0F, 8.0F)
                .texOffs(48, 26).addBox(-5.5F, -5.0F, 0.25F, 11.0F, 6.0F, 3.0F)
                .texOffs(32, 35).addBox(-3.0F, -9.5F, -2.0F, 6.0F, 2.0F, 5.0F)
                .texOffs(100, 42).addBox(-1.5F, -10.5F, -1.0F, 3.0F, 2.0F, 3.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("bipedHeadwear", CubeListBuilder.create(),
                PartPose.ZERO);
        root.addOrReplaceChild("bipedBody", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 10.0F, 5.0F),
                PartPose.offset(0.0F, 6.0F, 0.0F));
        root.addOrReplaceChild("bipedLeftLeg", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F)
                .texOffs(0, 43).addBox(-1.5F, 5.0F, -1.5F, 3.0F, 1.0F, 3.0F)
                .texOffs(0, 35).addBox(-2.0F, 6.0F, -4.0F, 4.0F, 2.0F, 6.0F),
                PartPose.offset(2.0F, 16.0F, -1.0F));
        root.addOrReplaceChild("bipedLeftArm", CubeListBuilder.create()
                .texOffs(112, 9).addBox(0.0F, -1.0F, -2.0F, 3.0F, 6.0F, 3.0F)
                .texOffs(46, 42).addBox(-0.5F, 4.5F, -2.5F, 4.0F, 2.0F, 4.0F)
                .texOffs(54, 35).addBox(-0.25F, 6.5F, -2.25F, 4.0F, 3.0F, 4.0F),
                PartPose.offset(5.0F, 7.0F, -1.0F));
        root.addOrReplaceChild("bipedRightLeg", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F)
                .texOffs(0, 43).addBox(-1.5F, 5.0F, -1.5F, 3.0F, 1.0F, 3.0F)
                .texOffs(0, 35).addBox(-2.0F, 6.0F, -4.0F, 4.0F, 2.0F, 6.0F),
                PartPose.offset(-2.0F, 16.0F, -1.0F));
        root.addOrReplaceChild("bipedRightArm", CubeListBuilder.create()
                .texOffs(112, 9).addBox(-3.0F, -1.0F, -2.0F, 3.0F, 6.0F, 3.0F)
                .texOffs(46, 42).addBox(-3.5F, 4.5F, -2.5F, 4.0F, 2.0F, 4.0F)
                .texOffs(54, 35).addBox(-3.75F, 6.5F, -2.25F, 4.0F, 3.0F, 4.0F),
                PartPose.offset(-5.0F, 7.0F, -1.0F));
        root.addOrReplaceChild("Armor", CubeListBuilder.create()
                .texOffs(80, 15).addBox(-5.0F, 3.0F, -4.0F, 10.0F, 5.0F, 6.0F)
                .texOffs(0, 22).addBox(3.25F, -0.5F, -4.25F, 2.0F, 4.0F, 7.0F)
                .texOffs(0, 22).addBox(-5.25F, -0.5F, -4.25F, 2.0F, 4.0F, 7.0F)
                .texOffs(112, 42).addBox(1.75F, 6.0F, -5.0F, 3.0F, 3.0F, 2.0F),
                PartPose.offset(0.0F, 6.0F, 0.0F));
        root.addOrReplaceChild("Bag", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -8.0F, 1.25F, 12.0F, 13.0F, 9.0F)
                .texOffs(76, 26).addBox(-4.0F, 5.0F, 2.25F, 8.0F, 1.0F, 7.0F)
                .texOffs(104, 34).addBox(-3.0F, -10.0F, 2.75F, 6.0F, 2.0F, 6.0F)
                .texOffs(18, 26).addBox(-4.0F, -12.0F, 2.5F, 8.0F, 2.0F, 7.0F)
                .texOffs(84, 42).addBox(2.5F, -16.0F, 5.25F, 1.0F, 5.0F, 1.0F)
                .texOffs(20, 43).addBox(1.5F, -13.0F, 4.75F, 3.0F, 1.0F, 2.0F)
                .texOffs(62, 42).addBox(-3.0F, -14.0F, 4.25F, 3.0F, 3.0F, 3.0F)
                .texOffs(20, 35).addBox(6.0F, -2.0F, 3.25F, 2.0F, 4.0F, 4.0F)
                .texOffs(74, 42).addBox(-8.0F, -1.0F, 4.25F, 2.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 2.0F, 0.1396263F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }


    @Override
    public void translateToHand(ArmedEntityRenderState state, HumanoidArm side, PoseStack poseStack) {
        ModelPart arm = side == HumanoidArm.LEFT ? this.bipedLeftArm : this.bipedRightArm;
        this.root.translateAndRotate(poseStack);
        arm.translateAndRotate(poseStack);
        // This arm is shorter than the vanilla one.
        poseStack.translate(side == HumanoidArm.LEFT ? 0.5F / 16.0F : -0.5F / 16.0F, -1.0F / 16.0F, -0.5F / 16.0F);
    }

    @Override
    public void setupAnim(ArmedEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;

        // Base biped animation (original inherited it from ModelBiped).
        this.bipedHead.yRot = netHeadYaw * ((float) Math.PI / 180.0F);
        this.bipedHead.xRot = headPitch * ((float) Math.PI / 180.0F);
        this.bipedHeadwear.yRot = this.bipedHead.yRot;
        this.bipedHeadwear.xRot = this.bipedHead.xRot;

        this.bipedBody.yRot = 0.0F;
        this.bipedRightArm.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 2.0F * limbSwingAmount * 0.5F;
        this.bipedLeftArm.xRot = Mth.cos(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
        this.bipedRightArm.yRot = 0.0F;
        this.bipedLeftArm.yRot = 0.0F;
        this.bipedRightArm.zRot = 0.0F;
        this.bipedLeftArm.zRot = 0.0F;

        this.bipedRightLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
        this.bipedLeftLeg.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount;
        this.bipedRightLeg.yRot = 0.0F;
        this.bipedLeftLeg.yRot = 0.0F;
        this.bipedRightLeg.zRot = 0.0F;
        this.bipedLeftLeg.zRot = 0.0F;

        // Goblin specific.
        this.bipedHead.y = 7.0F;
        this.bipedRightLeg.y = 16.0F;
        this.bipedLeftLeg.y = 16.0F;
        this.bag.xRot = Mth.cos(limbSwing * 0.6662F * 1.0F) * 0.1F * limbSwingAmount;
    }
}

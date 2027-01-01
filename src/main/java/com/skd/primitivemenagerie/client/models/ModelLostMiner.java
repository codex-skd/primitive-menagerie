// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.models;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

import com.skd.primitivemenagerie.client.renderer.PMRenderStateData;
import com.skd.primitivemenagerie.entity.passive.LostMiner;

/**
 * Lost miner model, mirroring the original {@code ModelLostMiner}, which extended the vanilla
 * villager model and added a pickaxe-holding arm pose plus a mining helmet. The villager base
 * geometry is reproduced here.
 *
 * <p>TODO(entity-phase): the original switched between the folded villager arms and the custom
 * mining arms on {@code EntityLostMiner.isSaved()}. That state does not exist yet; the custom arms
 * are shown by default.</p>
 *
 * @author Daveyx0
 */
public class ModelLostMiner extends EntityModel<LivingEntityRenderState> {

    private final ModelPart root;
    private final ModelPart villagerHead;
    private final ModelPart villagerBody;
    private final ModelPart villagerArms;
    private final ModelPart rightVillagerLeg;
    private final ModelPart leftVillagerLeg;
    private final ModelPart armLeftShoulder;
    private final ModelPart armLeftHand;
    private final ModelPart armRightShoulder;
    private final ModelPart armRightHand;

    public ModelLostMiner(ModelPart root) {
        super(root);
        this.root = root;
        this.villagerHead = root.getChild("villagerHead");
        this.villagerBody = root.getChild("villagerBody");
        this.villagerArms = root.getChild("villagerArms");
        this.rightVillagerLeg = root.getChild("rightVillagerLeg");
        this.leftVillagerLeg = root.getChild("leftVillagerLeg");
        this.armLeftShoulder = root.getChild("ArmLeftShoulder");
        this.armLeftHand = root.getChild("ArmLeftHand");
        this.armRightShoulder = root.getChild("ArmRightShoulder");
        this.armRightHand = root.getChild("ArmRightHand");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition villagerHead = root.addOrReplaceChild("villagerHead", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.0F, -10.0F, -4.0F, 8.0F, 10.0F, 8.0F)
                .texOffs(48, 35).addBox(-4.5F, -3.5F, -4.5F, 9.0F, 3.0F, 5.0F)
                .texOffs(94, 45).addBox(-3.5F, -0.6F, -5.0F, 7.0F, 3.0F, 2.0F)
                .texOffs(24, 46).addBox(-1.95F, 2.5F, -4.75F, 4.0F, 2.0F, 1.0F)
                .texOffs(4, 47).addBox(-2.5F, -3.25F, -5.25F, 5.0F, 1.0F, 1.0F),
                PartPose.ZERO);
        villagerHead.addOrReplaceChild("villagerNose", CubeListBuilder.create()
                .texOffs(60, 43).addBox(-1.0F, -1.0F, -6.0F, 2.0F, 4.0F, 2.0F),
                PartPose.offset(0.0F, -2.0F, 0.0F));
        villagerHead.addOrReplaceChild("Hat1", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-4.5F, -11.0F, -4.5F, 9.0F, 4.0F, 9.0F)
                .texOffs(76, 37).addBox(-3.5F, -12.0F, -3.5F, 7.0F, 1.0F, 7.0F)
                .texOffs(0, 18).addBox(-5.5F, -7.75F, -6.0F, 11.0F, 1.0F, 11.0F),
                PartPose.ZERO);
        villagerHead.addOrReplaceChild("Hat2", CubeListBuilder.create()
                .texOffs(112, 45).addBox(-1.5F, -9.9F, -5.75F, 3.0F, 2.0F, 2.0F)
                .texOffs(0, 47).addBox(-0.5F, -12.0F, -5.5F, 1.0F, 2.0F, 1.0F)
                .texOffs(122, 48).addBox(-0.5F, -13.0F, -5.5F, 1.0F, 1.0F, 1.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("villagerBody", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 12.0F, 6.0F)
                .texOffs(16, 30).addBox(-4.5F, 7.5F, -3.5F, 9.0F, 1.0F, 7.0F)
                .texOffs(94, 13).addBox(-4.5F, 8.5F, -3.5F, 9.0F, 5.0F, 7.0F)
                .texOffs(122, 45).addBox(-1.0F, 7.0F, -4.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(60, 0).addBox(2.1F, -0.5F, -3.5F, 2.0F, 8.0F, 7.0F)
                .texOffs(60, 0).addBox(-4.1F, -0.5F, -3.5F, 2.0F, 8.0F, 7.0F)
                .texOffs(44, 18).addBox(-3.5F, 0.6F, 3.25F, 7.0F, 8.0F, 4.0F)
                .texOffs(16, 38).addBox(-3.95F, 0.25F, 2.9F, 8.0F, 3.0F, 5.0F)
                .texOffs(68, 45).addBox(-5.0F, -1.75F, 4.1F, 10.0F, 2.0F, 3.0F)
                .texOffs(34, 46).addBox(3.25F, 9.0F, -5.0F, 2.0F, 1.0F, 2.0F)
                .texOffs(16, 46).addBox(3.25F, 10.0F, -5.0F, 2.0F, 2.0F, 2.0F)
                .texOffs(34, 46).addBox(3.25F, 12.0F, -5.0F, 2.0F, 1.0F, 2.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("villagerArms", CubeListBuilder.create()
                .texOffs(94, 25).addBox(-8.0F, -2.0F, -2.0F, 4.0F, 8.0F, 4.0F)
                .texOffs(94, 25).addBox(4.0F, -2.0F, -2.0F, 4.0F, 8.0F, 4.0F)
                .texOffs(104, 37).addBox(-4.0F, 2.0F, -2.0F, 8.0F, 4.0F, 4.0F)
                .texOffs(110, 25).addBox(-2.0F, 1.5F, -2.5F, 4.0F, 5.0F, 5.0F),
                PartPose.offsetAndRotation(0.0F, 3.0F, -1.0F, -0.75F, 0.0F, 0.0F));
        root.addOrReplaceChild("rightVillagerLeg", CubeListBuilder.create()
                .texOffs(78, 13).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F)
                .texOffs(42, 43).addBox(-2.0F, 9.0F, -2.5F, 4.0F, 3.0F, 5.0F),
                PartPose.offset(-2.0F, 12.0F, 0.0F));
        root.addOrReplaceChild("ArmRightShoulder", CubeListBuilder.create()
                .texOffs(0, 30).addBox(-6.0F, -4.0F, -1.5F, 4.0F, 5.0F, 4.0F),
                PartPose.offsetAndRotation(-2.0F, 3.0F, 1.0F, 1.396263F, 0.0F, 0.0F));
        root.addOrReplaceChild("ArmRightHand", CubeListBuilder.create()
                .texOffs(66, 26).addBox(-6.0F, -4.0F, -5.5F, 4.0F, 5.0F, 4.0F)
                .texOffs(0, 39).addBox(-6.0F, -8.0F, -5.5F, 4.0F, 4.0F, 4.0F),
                PartPose.offsetAndRotation(-2.0F, 3.0F, 1.0F, 1.396263F, 0.0F, 0.0F));
        root.addOrReplaceChild("leftVillagerLeg", CubeListBuilder.create()
                .texOffs(78, 13).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F)
                .texOffs(42, 43).addBox(-2.0F, 9.0F, -2.5F, 4.0F, 3.0F, 5.0F),
                PartPose.offset(2.0F, 12.0F, 0.0F));
        root.addOrReplaceChild("ArmLeftShoulder", CubeListBuilder.create()
                .texOffs(0, 30).addBox(2.0F, -4.0F, -1.5F, 4.0F, 5.0F, 4.0F),
                PartPose.offsetAndRotation(2.0F, 3.0F, 1.0F, 1.396263F, 0.0F, 0.0F));
        root.addOrReplaceChild("ArmLeftHand", CubeListBuilder.create()
                .texOffs(66, 26).addBox(2.0F, -4.0F, -5.5F, 4.0F, 5.0F, 4.0F)
                .texOffs(0, 39).addBox(2.0F, -8.0F, -5.5F, 4.0F, 4.0F, 4.0F),
                PartPose.offsetAndRotation(2.0F, 3.0F, 1.0F, 1.396263F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }


    /** @return the right hand part, used by the held-item layer when the miner is not saved */
    public ModelPart getArmRightHand() {
        return this.armRightHand;
    }

    /** @return the body part, used by the held-item layer when the miner is saved */
    public ModelPart getVillagerBody() {
        return this.villagerBody;
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;
        LostMiner entity = (LostMiner) PMRenderStateData.get(state);

        this.villagerHead.yRot = netHeadYaw * 0.017453292F;
        this.villagerHead.xRot = headPitch * 0.017453292F;
        this.villagerArms.y = 3.0F;
        this.villagerArms.z = -1.0F;
        this.villagerArms.xRot = -0.75F;
        this.rightVillagerLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
        this.leftVillagerLeg.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount * 0.5F;
        this.rightVillagerLeg.yRot = 0.0F;
        this.leftVillagerLeg.yRot = 0.0F;

        this.armLeftShoulder.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F + 1.396263F;
        this.armLeftHand.xRot = this.armLeftShoulder.xRot;
        this.armRightShoulder.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount * 0.5F
                + 1.396263F;
        this.armRightHand.xRot = this.armRightShoulder.xRot;

        boolean saved = entity.isSaved();
        this.villagerArms.visible = saved;
        this.armLeftShoulder.visible = !saved;
        this.armLeftHand.visible = !saved;
        this.armRightShoulder.visible = !saved;
        this.armRightHand.visible = !saved;
    }
}

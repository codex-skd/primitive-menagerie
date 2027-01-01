// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.models;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

import com.skd.primitivemenagerie.entity.monster.Yeti;

/**
 * Yeti model, mirroring the original {@code ModelYeti}. The hide parts are the "wool" overlay that
 * covers the body when the yeti is not enraged.
 *
 * <p>The original attack timer ({@code EntityYeti.getAttackTimer()}) is disabled in the source, so
 * only the walking arm animation is used.</p>
 *
 * @author Daveyx0
 */
public class ModelYeti extends EntityModel<LivingEntityRenderState> {

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart legLeft;
    private final ModelPart legRight;
    private final ModelPart armLeft;
    private final ModelPart nose;
    private final ModelPart armRight;
    private final ModelPart armLeftHide;
    private final ModelPart armRightHide;
    private final ModelPart headHide;
    private final ModelPart legRightHide;
    private final ModelPart legLeftHide;

    public ModelYeti(ModelPart root) {
        super(root);
        this.root = root;
        this.head = root.getChild("Head");
        this.body = root.getChild("Body");
        this.legLeft = root.getChild("LegLeft");
        this.legRight = root.getChild("LegRight");
        this.armLeft = root.getChild("ArmLeft");
        this.nose = root.getChild("Nose");
        this.armRight = root.getChild("ArmRight");
        this.armLeftHide = root.getChild("ArmLeftHide");
        this.armRightHide = root.getChild("ArmRightHide");
        this.headHide = root.getChild("HeadHide");
        this.legRightHide = root.getChild("LegRightHide");
        this.legLeftHide = root.getChild("LegLeftHide");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("Head", CubeListBuilder.create()
                .texOffs(32, 23).addBox(-4.0F, -8.0F, -5.0F, 8.0F, 9.0F, 7.0F)
                .texOffs(106, 75).addBox(-8.0F, -10.25F, -2.0F, 4.0F, 3.0F, 3.0F)
                .texOffs(106, 75).addBox(4.0F, -10.25F, -2.0F, 4.0F, 3.0F, 3.0F)
                .texOffs(0, 66).addBox(-10.0F, -9.0F, -4.0F, 3.0F, 6.0F, 3.0F)
                .texOffs(0, 66).addBox(7.0F, -9.0F, -4.0F, 3.0F, 6.0F, 3.0F)
                .texOffs(18, 77).addBox(-9.5F, -4.5F, -7.0F, 2.0F, 2.0F, 4.0F)
                .texOffs(18, 77).addBox(7.5F, -4.5F, -7.0F, 2.0F, 2.0F, 4.0F),
                PartPose.offset(0.0F, -9.0F, -1.0F));
        root.addOrReplaceChild("Body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-9.0F, -11.0F, -6.0F, 18.0F, 12.0F, 11.0F)
                .texOffs(78, 0).addBox(-7.0F, 1.0F, -5.5F, 14.0F, 9.0F, 10.0F)
                .texOffs(78, 19).addBox(-8.0F, -13.0F, -1.0F, 16.0F, 8.0F, 8.0F)
                .texOffs(0, 75).addBox(-4.0F, -3.0F, -6.5F, 8.0F, 7.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.5F, 0.1745329F, 0.0F, 0.0F));
        root.addOrReplaceChild("Nose", CubeListBuilder.create()
                .texOffs(30, 77).addBox(-1.5F, -5.0F, -6.5F, 3.0F, 3.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -9.0F, -1.0F, -0.1570796F, 0.0F, 0.0F));
        root.addOrReplaceChild("LegLeft", CubeListBuilder.create()
                .texOffs(62, 35).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 11.0F, 5.0F)
                .texOffs(60, 63).addBox(-3.5F, 11.0F, -5.5F, 7.0F, 3.0F, 9.0F),
                PartPose.offset(4.0F, 10.0F, 5.0F));
        root.addOrReplaceChild("ArmLeft", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-5.0F, -2.0F, -2.5F, 5.0F, 17.0F, 5.0F)
                .texOffs(0, 54).addBox(-6.0F, 15.0F, -3.5F, 7.0F, 5.0F, 7.0F),
                PartPose.offsetAndRotation(8.0F, -5.0F, 2.0F, 0.0F, 3.141593F, 0.0F));
        root.addOrReplaceChild("ArmLeftHide", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-7.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(28, 39).addBox(-6.5F, 4.0F, -3.5F, 7.0F, 7.0F, 7.0F)
                .texOffs(28, 53).addBox(-7.0F, 10.0F, -4.0F, 8.0F, 4.0F, 8.0F),
                PartPose.offsetAndRotation(8.0F, -5.0F, 2.0F, 0.0F, 3.141593F, 0.0F));
        root.addOrReplaceChild("LegLeftHide", CubeListBuilder.create()
                .texOffs(0, 39).addBox(-3.5F, -1.0F, -3.5F, 7.0F, 8.0F, 7.0F)
                .texOffs(92, 63).addBox(-4.0F, 6.5F, -4.0F, 8.0F, 4.0F, 8.0F),
                PartPose.offset(4.0F, 10.0F, 5.0F));
        root.addOrReplaceChild("LegRight", CubeListBuilder.create()
                .texOffs(62, 35).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 11.0F, 5.0F)
                .texOffs(60, 63).addBox(-3.5F, 11.0F, -5.5F, 7.0F, 3.0F, 9.0F),
                PartPose.offset(-4.0F, 10.0F, 5.0F));
        root.addOrReplaceChild("ArmRight", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-5.0F, -2.0F, -2.5F, 5.0F, 17.0F, 5.0F)
                .texOffs(28, 65).addBox(-6.0F, 15.0F, -3.5F, 7.0F, 5.0F, 7.0F),
                PartPose.offset(-8.0F, -5.0F, 2.0F));
        root.addOrReplaceChild("ArmRightHide", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-7.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                .texOffs(28, 39).addBox(-6.5F, 4.0F, -3.5F, 7.0F, 7.0F, 7.0F)
                .texOffs(28, 53).addBox(-7.0F, 10.0F, -4.0F, 8.0F, 4.0F, 8.0F),
                PartPose.offset(-8.0F, -5.0F, 2.0F));
        root.addOrReplaceChild("LegRightHide", CubeListBuilder.create()
                .texOffs(0, 39).addBox(-3.5F, -1.0F, -3.5F, 7.0F, 8.0F, 7.0F)
                .texOffs(92, 63).addBox(-4.0F, 6.5F, -4.0F, 8.0F, 4.0F, 8.0F),
                PartPose.offset(-4.0F, 10.0F, 5.0F));
        root.addOrReplaceChild("HeadHide", CubeListBuilder.create()
                .texOffs(82, 50).addBox(-5.0F, -11.0F, -5.5F, 10.0F, 4.0F, 9.0F)
                .texOffs(82, 35).addBox(-6.0F, -7.0F, -2.0F, 12.0F, 9.0F, 6.0F)
                .texOffs(56, 75).addBox(-5.0F, 1.0F, -5.75F, 10.0F, 4.0F, 6.0F)
                .texOffs(88, 75).addBox(-3.0F, 5.0F, -5.0F, 6.0F, 3.0F, 3.0F),
                PartPose.offset(0.0F, -9.0F, -1.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }


    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;

        this.armRight.xRot = 1.5F * func_78172_a(limbSwing, 13.0F) * limbSwingAmount;
        this.armLeft.xRot = 1.5F * func_78172_a(limbSwing, 13.0F) * limbSwingAmount;

        this.head.yRot = netHeadYaw / 57.29578F;
        this.head.xRot = headPitch / 57.29578F;
        this.nose.yRot = this.headHide.yRot = this.head.yRot;
        this.nose.xRot = this.headHide.xRot = this.head.xRot;
        this.armRightHide.xRot = this.armRight.xRot;
        this.armLeftHide.xRot = this.armLeft.xRot;
        this.legRight.xRot = 1.5F * func_78172_a(limbSwing, 13.0F) * limbSwingAmount;
        this.legRightHide.xRot = this.legRight.xRot;
        this.legLeft.xRot = -1.5F * func_78172_a(limbSwing, 13.0F) * limbSwingAmount;
        this.legLeftHide.xRot = this.legLeft.xRot;
    }

    private float func_78172_a(float f, float period) {
        return (Math.abs(f % period - period * 0.5F) - period * 0.25F) / (period * 0.25F);
    }
}

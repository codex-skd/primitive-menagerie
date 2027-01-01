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
import net.minecraft.util.Mth;

import com.skd.primitivemenagerie.client.renderer.PMRenderStateData;
import com.skd.primitivemenagerie.entity.monster.Harpy;

/**
 * Harpy model, mirroring the original {@code ModelHarpy}. The original split its animation between
 * {@code setRotationAngles} and {@code setLivingAnimations}; both are merged into {@code setupAnim}
 * here.
 *
 * <p>The original flew with {@code EntityHarpy.isFlying()}; that state is read from the ported
 * {@link Harpy} entity.</p>
 *
 * @author Daveyx0
 */
public class ModelHarpy extends EntityModel<LivingEntityRenderState> {

    private enum State {
        FLYING,
        STANDING,
        SITTING
    }

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart legLeftOverlay;
    private final ModelPart legRightOverlay;
    private final ModelPart head;
    private final ModelPart wingLeft;
    private final ModelPart wingRight;
    private final ModelPart legRight;
    private final ModelPart legLeft;
    private final ModelPart tail;
    private State state = State.STANDING;

    public ModelHarpy(ModelPart root) {
        super(root);
        this.root = root;
        this.body = root.getChild("body");
        this.legLeftOverlay = root.getChild("legLeftOverlay");
        this.legRightOverlay = root.getChild("legRightOverlay");
        this.head = root.getChild("head");
        this.wingLeft = root.getChild("wingLeft");
        this.wingRight = root.getChild("wingRight");
        this.legRight = root.getChild("legRight");
        this.legLeft = root.getChild("legLeft");
        this.tail = root.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.0F, -5.0F, -3.0F, 8.0F, 9.0F, 7.0F)
                .texOffs(0, 30).addBox(-2.0F, 4.0F, -2.5F, 6.0F, 5.0F, 6.0F)
                .texOffs(0, 16).addBox(-3.5F, -7.0F, -4.0F, 9.0F, 5.0F, 9.0F)
                .texOffs(0, 58).addBox(-1.5F, -2.0F, -4.0F, 5.0F, 4.0F, 1.0F),
                PartPose.offsetAndRotation(-1.0F, 10.0F, -2.0F, 0.1745329F, 0.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-3.5F, -6.0F, -6.0F, 7.0F, 7.0F, 7.0F)
                .texOffs(12, 58).addBox(-1.0F, -2.5F, -9.0F, 2.0F, 2.0F, 3.0F)
                .texOffs(28, 61).addBox(-1.0F, -0.5F, -9.0F, 2.0F, 1.0F, 1.0F)
                .texOffs(0, 49).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 3.0F, 6.0F)
                .texOffs(28, 56).addBox(-1.0F, -10.0F, -3.0F, 2.0F, 3.0F, 2.0F)
                .texOffs(54, 53).addBox(-1.0F, -9.25F, -0.75F, 2.0F, 3.0F, 3.0F)
                .texOffs(44, 46).addBox(1.5F, -8.5F, -2.0F, 2.0F, 2.0F, 5.0F)
                .texOffs(44, 46).addBox(-3.5F, -8.5F, -2.0F, 2.0F, 2.0F, 5.0F),
                PartPose.offset(0.0F, 7.0F, -4.0F));
        root.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(36, 53).addBox(-4.0F, 0.0F, 0.0F, 8.0F, 5.0F, 1.0F)
                .texOffs(22, 58).addBox(2.0F, 5.0F, 0.0F, 2.0F, 4.0F, 1.0F)
                .texOffs(22, 58).addBox(-4.0F, 5.0F, 0.0F, 2.0F, 4.0F, 1.0F)
                .texOffs(28, 49).addBox(-1.5F, 5.0F, 0.0F, 3.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 17.0F, 3.0F, 1.047198F, 0.0F, 0.0F));
        root.addOrReplaceChild("wingLeft", CubeListBuilder.create()
                .texOffs(36, 27).addBox(0.0F, -1.0F, -3.0F, 2.0F, 4.0F, 8.0F)
                .texOffs(36, 14).addBox(0.25F, 3.0F, -2.75F, 1.0F, 4.0F, 9.0F)
                .texOffs(56, 37).addBox(0.5F, 6.5F, -3.0F, 1.0F, 7.0F, 2.0F)
                .texOffs(56, 26).addBox(0.5F, 6.5F, -1.0F, 1.0F, 9.0F, 2.0F)
                .texOffs(56, 14).addBox(0.5F, 6.5F, 1.0F, 1.0F, 10.0F, 2.0F)
                .texOffs(56, 26).addBox(0.5F, 6.5F, 3.0F, 1.0F, 9.0F, 2.0F)
                .texOffs(56, 37).addBox(0.5F, 6.5F, 5.0F, 1.0F, 7.0F, 2.0F),
                PartPose.offsetAndRotation(5.0F, 5.0F, -4.0F, 0.2443461F, 0.0F, 0.0F));
        root.addOrReplaceChild("legLeftOverlay", CubeListBuilder.create()
                .texOffs(24, 39).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 5.0F, 5.0F),
                PartPose.offset(3.0F, 18.0F, 0.0F));
        root.addOrReplaceChild("legLeft", CubeListBuilder.create()
                .texOffs(36, 59).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 3.0F, 2.0F)
                .texOffs(44, 59).addBox(-2.0F, 5.0F, -2.0F, 4.0F, 1.0F, 3.0F)
                .texOffs(58, 59).addBox(-2.0F, 5.0F, -4.0F, 1.0F, 1.0F, 2.0F)
                .texOffs(58, 59).addBox(-0.5F, 5.0F, -4.0F, 1.0F, 1.0F, 2.0F)
                .texOffs(58, 59).addBox(1.0F, 5.0F, -4.0F, 1.0F, 1.0F, 2.0F)
                .texOffs(58, 59).addBox(-0.5F, 5.0F, 1.0F, 1.0F, 1.0F, 2.0F),
                PartPose.offset(3.0F, 18.0F, 0.0F));
        root.addOrReplaceChild("wingRight", CubeListBuilder.create()
                .texOffs(36, 27).addBox(-2.0F, -1.0F, -3.0F, 2.0F, 4.0F, 8.0F)
                .texOffs(36, 14).addBox(-1.25F, 3.0F, -2.75F, 1.0F, 4.0F, 9.0F)
                .texOffs(56, 37).addBox(-1.5F, 6.5F, -3.0F, 1.0F, 7.0F, 2.0F)
                .texOffs(56, 26).addBox(-1.5F, 6.5F, -1.0F, 1.0F, 9.0F, 2.0F)
                .texOffs(56, 14).addBox(-1.5F, 6.5F, 1.0F, 1.0F, 10.0F, 2.0F)
                .texOffs(56, 26).addBox(-1.5F, 6.5F, 3.0F, 1.0F, 9.0F, 2.0F)
                .texOffs(56, 37).addBox(-1.5F, 6.5F, 5.0F, 1.0F, 7.0F, 2.0F),
                PartPose.offsetAndRotation(-5.0F, 5.0F, -4.0F, 0.2443461F, 0.0F, 0.0F));
        root.addOrReplaceChild("legRightOverlay", CubeListBuilder.create()
                .texOffs(24, 39).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 5.0F, 5.0F),
                PartPose.offset(-3.0F, 18.0F, 0.0F));
        root.addOrReplaceChild("legRight", CubeListBuilder.create()
                .texOffs(36, 59).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 3.0F, 2.0F)
                .texOffs(44, 59).addBox(-2.0F, 5.0F, -2.0F, 4.0F, 1.0F, 3.0F)
                .texOffs(58, 59).addBox(-2.0F, 5.0F, -4.0F, 1.0F, 1.0F, 2.0F)
                .texOffs(58, 59).addBox(-0.5F, 5.0F, -4.0F, 1.0F, 1.0F, 2.0F)
                .texOffs(58, 59).addBox(1.0F, 5.0F, -4.0F, 1.0F, 1.0F, 2.0F)
                .texOffs(58, 59).addBox(-0.5F, 5.0F, 1.0F, 1.0F, 1.0F, 2.0F),
                PartPose.offset(-3.0F, 18.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }


    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;
        Harpy entity = (Harpy) PMRenderStateData.get(state);

        // setLivingAnimations
        this.body.xRot = 0.2443461F;
        this.legLeft.xRot = 0.0F;
        this.legRight.xRot = 0.0F;

        boolean flying = entity.isFlying();
        if (flying) {
            this.legLeft.xRot += ((float) Math.PI * 2F / 9F);
            this.legRight.xRot += ((float) Math.PI * 2F / 9F);
            this.state = State.FLYING;
        } else {
            this.state = State.STANDING;
        }
        this.legLeft.zRot = 0.0F;
        this.legRight.zRot = 0.0F;

        // setRotationAngles
        this.head.xRot = headPitch * 0.017453292F;
        this.head.yRot = netHeadYaw * 0.017453292F;
        this.head.zRot = 0.0F;

        if (this.state != State.FLYING) {
            if (this.state == State.SITTING) {
                return;
            }

            this.legLeft.xRot += Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
            this.legRight.xRot += Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount;
        }

        float f = ageInTicks * 0.3F;
        this.wingLeft.zRot = -0.0873F - ageInTicks;
        this.wingLeft.y = 5.0F + f;
        this.wingRight.zRot = 0.0873F + ageInTicks;
        this.wingRight.y = 5.0F + f;
        this.legLeftOverlay.xRot = this.legLeft.xRot;
        this.legLeftOverlay.zRot = this.legLeft.zRot;
        this.legRightOverlay.xRot = this.legRight.xRot;
        this.legRightOverlay.zRot = this.legRight.zRot;
    }
}

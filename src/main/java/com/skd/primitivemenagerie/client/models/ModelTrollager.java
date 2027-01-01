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
import com.skd.primitivemenagerie.entity.monster.Trollager;

/**
 * Trollager model, mirroring the original {@code ModelTrollager} and its throwing/crushing/melee
 * animation state machine.
 *
 * @author Daveyx0
 */
public class ModelTrollager extends EntityModel<LivingEntityRenderState> {

    private static final float HEAD_Y = 5.0F;
    private static final float HEAD_Z = -10.0F;
    private static final float BODY_Y = 6.5F;
    private static final float ARM_Y = 4.0F;
    private static final float UNITS_PER_BLOCK = 16.0F;

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart legLeft;
    private final ModelPart legRight;
    private final ModelPart armLeft;
    private final ModelPart nose;
    private final ModelPart armRight;
    private final ModelPart blockHolder;
    private final ModelPart mouth;

    public ModelTrollager(ModelPart root) {
        super(root);
        this.root = root;
        this.head = root.getChild("Head");
        this.body = root.getChild("Body");
        this.legLeft = root.getChild("LegLeft");
        this.legRight = root.getChild("LegRight");
        this.armLeft = root.getChild("ArmLeft");
        this.nose = this.head.getChild("Nose");
        this.armRight = root.getChild("ArmRight");
        this.blockHolder = root.getChild("BlockHolder");
        this.mouth = this.head.getChild("Mouth");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition Head = root.addOrReplaceChild("Head", CubeListBuilder.create()
                .texOffs(60, 18).addBox(-5.0F, -8.0F, -6.0F, 10.0F, 9.0F, 8.0F)
                .texOffs(46, 79).addBox(-6.0F, -8.25F, -7.0F, 12.0F, 2.0F, 2.0F)
                .texOffs(90, 62).addBox(-5.5F, -9.5F, -4.5F, 11.0F, 3.0F, 7.0F)
                .texOffs(8, 79).addBox(-8.0F, -5.0F, -2.0F, 3.0F, 3.0F, 1.0F)
                .texOffs(8, 79).addBox(5.0F, -5.0F, -2.0F, 3.0F, 3.0F, 1.0F),
                PartPose.offset(0.0F, 5.0F, -10.0F));
        Head.addOrReplaceChild("Nose", CubeListBuilder.create()
                .texOffs(24, 70).addBox(-1.5F, -5.0F, -9.0F, 3.0F, 5.0F, 3.0F)
                .texOffs(0, 73).addBox(-2.0F, -1.0F, -10.0F, 4.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1570796F, 0.0F, 0.0F));
        Head.addOrReplaceChild("Mouth", CubeListBuilder.create()
                .texOffs(56, 35).addBox(-5.5F, 0.0F, -7.0F, 11.0F, 4.0F, 8.0F)
                .texOffs(14, 73).addBox(-4.75F, -3.25F, -7.5F, 2.0F, 4.0F, 2.0F)
                .texOffs(14, 73).addBox(2.75F, -3.25F, -7.5F, 2.0F, 4.0F, 2.0F)
                .texOffs(98, 78).addBox(-3.0F, 4.0F, -6.5F, 6.0F, 3.0F, 2.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("Body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-9.0F, -10.5F, -6.0F, 18.0F, 12.0F, 12.0F)
                .texOffs(60, 0).addBox(-7.5F, 1.0F, -5.5F, 15.0F, 7.0F, 11.0F)
                .texOffs(0, 24).addBox(-8.0F, 7.0F, -6.0F, 16.0F, 4.0F, 12.0F)
                .texOffs(0, 40).addBox(-9.5F, -10.0F, 4.0F, 19.0F, 9.0F, 3.0F)
                .texOffs(90, 72).addBox(-8.0F, -9.0F, 7.0F, 16.0F, 3.0F, 3.0F)
                .texOffs(114, 78).addBox(-8.0F, -9.0F, 10.0F, 4.0F, 3.0F, 2.0F)
                .texOffs(114, 78).addBox(4.0F, -9.0F, 10.0F, 4.0F, 3.0F, 2.0F)
                .texOffs(22, 78).addBox(-5.0F, -4.0F, 7.0F, 10.0F, 3.0F, 2.0F)
                .texOffs(80, 78).addBox(-3.0F, 1.25F, 5.0F, 7.0F, 3.0F, 2.0F)
                .texOffs(68, 73).addBox(3.0F, 4.5F, 5.0F, 2.0F, 2.0F, 4.0F)
                .texOffs(56, 73).addBox(2.0F, 3.5F, 9.0F, 4.0F, 4.0F, 2.0F)
                .texOffs(0, 83).addBox(-6.0F, 4.5F, 5.0F, 1.0F, 1.0F, 3.0F)
                .texOffs(0, 79).addBox(-7.0F, 3.5F, 8.0F, 3.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 6.5F, 0.0F, 0.9599311F, 0.0F, 0.0F));
        root.addOrReplaceChild("LegLeft", CubeListBuilder.create()
                .texOffs(0, 63).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(36, 70).addBox(-2.5F, 4.0F, -2.5F, 5.0F, 2.0F, 5.0F)
                .texOffs(32, 59).addBox(-3.5F, 6.0F, -5.0F, 7.0F, 3.0F, 8.0F),
                PartPose.offset(4.0F, 15.0F, 5.0F));
        root.addOrReplaceChild("LegRight", CubeListBuilder.create()
                .texOffs(0, 63).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 4.0F, 6.0F)
                .texOffs(36, 70).addBox(-2.5F, 4.0F, -2.5F, 5.0F, 2.0F, 5.0F)
                .texOffs(32, 59).addBox(-3.5F, 6.0F, -5.0F, 7.0F, 3.0F, 8.0F),
                PartPose.offset(-4.0F, 15.0F, 5.0F));
        root.addOrReplaceChild("ArmLeft", CubeListBuilder.create()
                .texOffs(96, 34).addBox(-5.5F, -3.0F, -3.0F, 6.0F, 10.0F, 6.0F)
                .texOffs(62, 62).addBox(-6.0F, -4.0F, -3.5F, 7.0F, 4.0F, 7.0F)
                .texOffs(96, 18).addBox(-6.5F, 7.0F, -3.5F, 7.0F, 9.0F, 7.0F)
                .texOffs(0, 52).addBox(-7.0F, 9.0F, -4.0F, 8.0F, 3.0F, 8.0F)
                .texOffs(44, 47).addBox(-6.5F, 16.0F, -3.5F, 7.0F, 4.0F, 8.0F),
                PartPose.offsetAndRotation(8.0F, 4.0F, -6.0F, 0.0F, 3.141593F, 0.0F));
        root.addOrReplaceChild("ArmRight", CubeListBuilder.create()
                .texOffs(96, 34).addBox(-5.5F, -3.0F, -3.0F, 6.0F, 10.0F, 6.0F)
                .texOffs(62, 62).addBox(-6.0F, -4.0F, -3.5F, 7.0F, 4.0F, 7.0F)
                .texOffs(96, 18).addBox(-6.5F, 7.0F, -3.5F, 7.0F, 9.0F, 7.0F)
                .texOffs(0, 52).addBox(-7.0F, 9.0F, -4.0F, 8.0F, 3.0F, 8.0F)
                .texOffs(74, 50).addBox(-6.5F, 16.0F, -4.5F, 7.0F, 4.0F, 8.0F),
                PartPose.offset(-8.0F, 4.0F, -6.0F));
        root.addOrReplaceChild("BlockHolder", CubeListBuilder.create(),
                PartPose.offset(-8.0F, 4.0F, -6.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }


    /** @return the block-holder arm part, used by the held-item layer to position the thrown block. */
    public ModelPart getBlockHolder() {
        return this.blockHolder;
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;
        Trollager entity = (Trollager) PMRenderStateData.get(state);

        int animationState = entity.getAnimationState();
        float animVar = entity.getAnimVar();
        boolean isStone = entity.isStone();

        float speed = 1f;

        this.head.xRot = headPitch / (180F / (float) Math.PI);
        this.head.yRot = netHeadYaw / (180F / (float) Math.PI);

        this.legRight.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 0.8F * limbSwingAmount;
        this.legLeft.xRot = -Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 0.8F * limbSwingAmount;

        switch (animationState) {
            case 0: {
                // Idle and walking animations
                this.armLeft.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 0.8F * limbSwingAmount;
                this.armRight.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 0.8F * limbSwingAmount;
                this.armLeft.zRot = 0.0f;
                this.armRight.zRot = 0.0f;
                this.body.xRot = 0.9599311F;
                this.body.y = BODY_Y;
                this.armLeft.y = ARM_Y;
                this.armRight.y = ARM_Y;
                this.head.y = HEAD_Y;
                this.head.z = HEAD_Z;
                break;
            }
            case 1: {
                // Prepare throwing attack animation
                speed = 4f;
                if (animVar != 1) {
                    this.armLeft.xRot = (float) Mth.clampedLerp(0, 3.5f, animVar * speed);
                    this.armRight.xRot = (float) Mth.clampedLerp(0, -3.5f, animVar * speed);
                    this.blockHolder.xRot = (float) Mth.clampedLerp(0, -3.5f, animVar * speed);
                    this.armLeft.zRot = (float) Mth.clampedLerp(0.1, -0.22f, animVar * speed);
                    this.armRight.zRot = (float) Mth.clampedLerp(-0.1, 0.22f, animVar * speed);
                    this.armLeft.y = ARM_Y;
                    this.armRight.y = ARM_Y;

                    this.body.xRot = 0.9599311F;
                    this.body.y = BODY_Y;
                    this.head.y = HEAD_Y;
                    this.head.z = HEAD_Z;
                }
                break;
            }
            case 2: {
                // Perform Throwing animation
                speed = 8f;
                if (animVar != 1) {
                    this.armLeft.xRot = (float) Mth.clampedLerp(3.5f, 0, animVar * speed);
                    this.armRight.xRot = (float) Mth.clampedLerp(-3.5f, 0, animVar * speed);
                    this.blockHolder.xRot = (float) Mth.clampedLerp(-3.5f, 0, animVar * speed);
                    this.armLeft.zRot = (float) Mth.clampedLerp(-0.22, 0.1f, animVar * speed);
                    this.armRight.zRot = (float) Mth.clampedLerp(0.22, -0.1f, animVar * speed);
                    this.armLeft.y = ARM_Y;
                    this.armRight.y = ARM_Y;

                    this.body.xRot = 0.9599311F;
                    this.body.y = BODY_Y;
                    this.head.y = HEAD_Y;
                    this.head.z = HEAD_Z;
                    this.mouth.xRot = 0.15f;
                    this.mouth.zRot = 0.0f;
                }
                break;
            }
            case 3:
                // Prepare crushing attack animation
                speed = 3f;
                if (animVar != 1) {
                    this.armLeft.xRot = (float) Mth.clampedLerp(0, 3.5f, animVar * speed);
                    this.armRight.xRot = (float) Mth.clampedLerp(0, -3.5f, animVar * speed);
                    this.armLeft.zRot = (float) Mth.clampedLerp(0.1, -0.22f, animVar * speed);
                    this.armRight.zRot = (float) Mth.clampedLerp(-0.1, 0.22f, animVar * speed);
                    this.armLeft.y = ARM_Y;
                    this.armRight.y = ARM_Y;

                    this.body.xRot = 0.9599311F;
                    this.body.y = BODY_Y;
                    this.head.y = HEAD_Y;
                    this.head.z = HEAD_Z;
                }
                break;
            case 4:
                // Perform crushing attack animation
                speed = 12f;
                if (animVar != 1) {
                    this.armLeft.xRot = (float) Mth.clampedLerp(3.5f, 0.5f, animVar * speed);
                    this.armRight.xRot = (float) Mth.clampedLerp(-3.5F, -0.5F, animVar * speed);
                    this.armLeft.zRot = 0.0f;
                    this.armRight.zRot = 0.0f;
                    this.armLeft.y = ARM_Y + UNITS_PER_BLOCK * (float) Mth.clampedLerp(0F, 0.2F, animVar * speed);
                    this.armRight.y = ARM_Y + UNITS_PER_BLOCK * (float) Mth.clampedLerp(0F, 0.2F, animVar * speed);

                    this.body.xRot = (float) Mth.clampedLerp(0.9599311F, 1.32645F, animVar * speed);
                    this.body.y = BODY_Y + UNITS_PER_BLOCK * (float) Mth.clampedLerp(0F, 0.2F, animVar * speed);
                    this.head.y = HEAD_Y + UNITS_PER_BLOCK * (float) Mth.clampedLerp(0F, 0.2F, animVar * speed);
                    this.head.z = HEAD_Z + UNITS_PER_BLOCK * (float) Mth.clampedLerp(0F, -0.1F, animVar * speed);
                    this.mouth.xRot = 0.15f;
                    this.mouth.zRot = 0.0f;
                }
                break;
            case 5:
                // Recover from crushing attack animation
                speed = 10f;
                if (animVar != 1) {
                    this.armLeft.xRot = (float) Mth.clampedLerp(0.5f, 0.0f, animVar * speed);
                    this.armRight.xRot = (float) Mth.clampedLerp(-0.5F, 0.0F, animVar * speed);
                    this.armLeft.zRot = 0.0f;
                    this.armRight.zRot = 0.0f;
                    this.armLeft.y = ARM_Y + UNITS_PER_BLOCK * (float) Mth.clampedLerp(0.2F, 0.0F, animVar * speed);
                    this.armRight.y = ARM_Y + UNITS_PER_BLOCK * (float) Mth.clampedLerp(0.2F, 0.0F, animVar * speed);

                    this.body.xRot = (float) Mth.clampedLerp(1.32645F, 0.9599311F, animVar * speed);
                    this.body.y = BODY_Y + UNITS_PER_BLOCK * (float) Mth.clampedLerp(0.2F, 0.0F, animVar * speed);
                    this.head.y = HEAD_Y + UNITS_PER_BLOCK * (float) Mth.clampedLerp(0.2F, 0.0F, animVar * speed);
                    this.head.z = HEAD_Z + UNITS_PER_BLOCK * (float) Mth.clampedLerp(-0.1F, 0.0F, animVar * speed);
                }
                break;
            case 6:
                // Perform melee attack
                speed = 22f;
                if (animVar != 1) {
                    this.armLeft.xRot = (float) Mth.clampedLerp(0, 1.5f, animVar * speed);
                    this.armRight.xRot = (float) Mth.clampedLerp(0, -1.5f, animVar * speed);
                    this.armLeft.zRot = 0.0f;
                    this.armRight.zRot = 0.0f;
                    this.armLeft.y = ARM_Y;
                    this.armRight.y = ARM_Y;

                    this.body.xRot = 0.9599311F;
                    this.body.y = BODY_Y;
                    this.head.y = HEAD_Y;
                    this.head.z = HEAD_Z;
                }
                break;
            case 7:
                // Recover melee attack
                speed = 22f;
                if (animVar != 1) {
                    this.armLeft.xRot = (float) Mth.clampedLerp(1.5f, 0f, animVar * speed);
                    this.armRight.xRot = (float) Mth.clampedLerp(-1.5f, 0, animVar * speed);
                    this.armLeft.zRot = 0.0f;
                    this.armRight.zRot = 0.0f;
                    this.armLeft.y = ARM_Y;
                    this.armRight.y = ARM_Y;

                    this.body.xRot = 0.9599311F;
                    this.body.y = BODY_Y;
                    this.head.y = HEAD_Y;
                    this.head.z = HEAD_Z;
                }
                break;
            default:
                break;
        }

        if (animationState != 2 && animationState != 4 && !isStone) {
            idleMouth(entity.tickCount * 0.5F);
        }
    }

    private void idleMouth(float e) {
        this.mouth.x = 0.0F;
        this.mouth.y = 0.0F;
        this.mouth.z = 0.0F;

        this.mouth.xRot = Mth.sin(e) * 4.5F * 0.017453292F;
        this.mouth.yRot = 0.0F;
        this.mouth.zRot = Mth.cos(e) * 2.5F * 0.017453292F;
    }
}

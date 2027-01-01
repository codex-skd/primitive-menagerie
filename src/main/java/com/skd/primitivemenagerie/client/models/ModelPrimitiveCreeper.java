// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
// Original model by KodaichiZero (KodasCreepers); its geometry was replaced with a new mesh made for Primitive Menagerie.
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

import com.skd.primitivemenagerie.entity.monster.PrimitiveCreeper;

/**
 * Primitive creeper model, shared by every creeper variant of the mod. The rocket, festive and
 * support variants share part names, pivots and animation, and each one has its own mesh.
 *
 * <p>The original render method scaled the head and body down for children; in 1.21 that is handled
 * by the renderer, so this model only carries the geometry and the leg/head animation.</p>
 *
 * @author Daveyx0
 * @author KodaichiZero
 */
public class ModelPrimitiveCreeper extends EntityModel<LivingEntityRenderState> {

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightHindLeg;
    private final ModelPart leftHindLeg;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftFrontLeg;

    public ModelPrimitiveCreeper(ModelPart root) {
        super(root);
        this.root = root;
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightHindLeg = root.getChild("right_hind_leg");
        this.leftHindLeg = root.getChild("left_hind_leg");
        this.rightFrontLeg = root.getChild("right_front_leg");
        this.leftFrontLeg = root.getChild("left_front_leg");
    }

    public static LayerDefinition createRocketLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 7.0F, 7.0F)
                .texOffs(0, 32).addBox(-3.0F, -8.0F, -3.0F, 6.0F, 1.0F, 5.0F)
                .texOffs(22, 32).addBox(-4.0F, -8.25F, -5.0F, 8.0F, 3.0F, 1.0F)
                .texOffs(20, 23).addBox(-4.5F, -6.5F, -4.5F, 9.0F, 1.0F, 8.0F),
                PartPose.offset(0.0F, 6.0F, 0.0F));
        root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 6.0F, 6.0F)
                .texOffs(0, 14).addBox(-3.0F, 6.0F, -2.0F, 6.0F, 6.0F, 4.0F)
                .texOffs(22, 36).addBox(-1.0F, 1.0F, -4.0F, 2.0F, 3.0F, 1.0F)
                .texOffs(30, 12).addBox(-5.0F, 2.0F, 3.0F, 4.0F, 7.0F, 4.0F)
                .texOffs(52, 32).addBox(-4.0F, 0.0F, 4.0F, 2.0F, 2.0F, 2.0F)
                .texOffs(40, 32).addBox(-4.5F, 9.0F, 3.5F, 3.0F, 1.0F, 3.0F)
                .texOffs(54, 28).addBox(-4.0F, 10.0F, 4.0F, 2.0F, 2.0F, 2.0F)
                .texOffs(54, 22).addBox(-7.0F, 5.0F, 4.5F, 2.0F, 5.0F, 1.0F)
                .texOffs(30, 12).addBox(1.0F, 2.0F, 3.0F, 4.0F, 7.0F, 4.0F)
                .texOffs(52, 32).addBox(2.0F, 0.0F, 4.0F, 2.0F, 2.0F, 2.0F)
                .texOffs(40, 32).addBox(1.5F, 9.0F, 3.5F, 3.0F, 1.0F, 3.0F)
                .texOffs(54, 28).addBox(2.0F, 10.0F, 4.0F, 2.0F, 2.0F, 2.0F)
                .texOffs(54, 22).addBox(5.0F, 5.0F, 4.5F, 2.0F, 5.0F, 1.0F),
                PartPose.offset(0.0F, 6.0F, 0.0F));
        root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
                .texOffs(46, 12).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(28, 36).addBox(-2.0F, 4.0F, 2.0F, 4.0F, 2.0F, 1.0F),
                PartPose.offset(-2.0F, 18.0F, 4.0F));
        root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
                .texOffs(46, 12).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(28, 36).addBox(-2.0F, 4.0F, 2.0F, 4.0F, 2.0F, 1.0F),
                PartPose.offset(2.0F, 18.0F, 4.0F));
        root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
                .texOffs(46, 12).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(28, 36).addBox(-2.0F, 4.0F, -3.0F, 4.0F, 2.0F, 1.0F),
                PartPose.offset(-2.0F, 18.0F, -4.0F));
        root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
                .texOffs(46, 12).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(28, 36).addBox(-2.0F, 4.0F, -3.0F, 4.0F, 2.0F, 1.0F),
                PartPose.offset(2.0F, 18.0F, -4.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    public static LayerDefinition createFestiveLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 7.0F, 7.0F)
                .texOffs(36, 22).addBox(-3.0F, -8.0F, -3.0F, 6.0F, 1.0F, 6.0F)
                .texOffs(0, 24).addBox(-2.0F, -11.0F, -2.0F, 4.0F, 3.0F, 4.0F)
                .texOffs(44, 29).addBox(-1.0F, -13.0F, -1.0F, 2.0F, 2.0F, 2.0F),
                PartPose.offset(0.0F, 6.0F, 0.0F));
        root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 6.0F, 6.0F)
                .texOffs(0, 14).addBox(-3.0F, 6.0F, -2.0F, 6.0F, 6.0F, 4.0F)
                .texOffs(36, 29).addBox(-4.0F, 1.0F, -5.0F, 2.0F, 5.0F, 2.0F)
                .texOffs(16, 24).addBox(-3.5F, 0.0F, -4.5F, 1.0F, 1.0F, 1.0F)
                .texOffs(36, 29).addBox(-1.0F, 1.0F, -5.0F, 2.0F, 5.0F, 2.0F)
                .texOffs(16, 24).addBox(-0.5F, 0.0F, -4.5F, 1.0F, 1.0F, 1.0F)
                .texOffs(36, 29).addBox(2.0F, 1.0F, -5.0F, 2.0F, 5.0F, 2.0F)
                .texOffs(16, 24).addBox(2.5F, 0.0F, -4.5F, 1.0F, 1.0F, 1.0F)
                .texOffs(30, 12).addBox(-3.0F, 1.0F, 3.0F, 6.0F, 6.0F, 4.0F)
                .texOffs(52, 29).addBox(-2.0F, 0.0F, 4.0F, 4.0F, 1.0F, 2.0F),
                PartPose.offset(0.0F, 6.0F, 0.0F));
        root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
                .texOffs(20, 22).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(0, 31).addBox(-2.0F, 4.0F, 2.0F, 4.0F, 2.0F, 1.0F),
                PartPose.offset(-2.0F, 18.0F, 4.0F));
        root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
                .texOffs(20, 22).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(0, 31).addBox(-2.0F, 4.0F, 2.0F, 4.0F, 2.0F, 1.0F),
                PartPose.offset(2.0F, 18.0F, 4.0F));
        root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
                .texOffs(20, 22).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(0, 31).addBox(-2.0F, 4.0F, -3.0F, 4.0F, 2.0F, 1.0F),
                PartPose.offset(-2.0F, 18.0F, -4.0F));
        root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
                .texOffs(20, 22).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(0, 31).addBox(-2.0F, 4.0F, -3.0F, 4.0F, 2.0F, 1.0F),
                PartPose.offset(2.0F, 18.0F, -4.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    public static LayerDefinition createSupportLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(4, 0).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 7.0F, 7.0F)
                .texOffs(38, 30).addBox(-3.0F, -8.0F, -3.0F, 6.0F, 1.0F, 5.0F),
                PartPose.offset(0.0F, 6.0F, 0.0F));
        root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(34, 0).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 6.0F, 6.0F)
                .texOffs(34, 12).addBox(-3.0F, 6.0F, -2.0F, 6.0F, 6.0F, 4.0F)
                .texOffs(4, 14).addBox(-3.0F, 1.0F, 3.0F, 6.0F, 7.0F, 3.0F)
                .texOffs(0, 24).addBox(-3.5F, 0.5F, 2.75F, 7.0F, 3.0F, 4.0F)
                .texOffs(0, 0).addBox(-1.0F, -13.0F, 5.0F, 1.0F, 14.0F, 1.0F)
                .texOffs(38, 22).addBox(0.0F, -13.0F, 5.0F, 7.0F, 7.0F, 1.0F)
                .texOffs(28, 32).addBox(-1.5F, -14.0F, 4.5F, 2.0F, 1.0F, 2.0F)
                .texOffs(0, 31).addBox(-4.0F, 4.5F, -5.0F, 3.0F, 3.0F, 2.0F)
                .texOffs(10, 31).addBox(1.0F, 5.0F, -5.0F, 2.0F, 3.0F, 2.0F)
                .texOffs(60, 12).addBox(1.5F, 4.0F, -4.5F, 1.0F, 1.0F, 1.0F),
                PartPose.offset(0.0F, 6.0F, 0.0F));
        root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
                .texOffs(22, 22).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(18, 32).addBox(-2.0F, 4.0F, 2.0F, 4.0F, 2.0F, 1.0F),
                PartPose.offset(-2.0F, 18.0F, 4.0F));
        root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
                .texOffs(22, 22).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(18, 32).addBox(-2.0F, 4.0F, 2.0F, 4.0F, 2.0F, 1.0F),
                PartPose.offset(2.0F, 18.0F, 4.0F));
        root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
                .texOffs(22, 22).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(18, 32).addBox(-2.0F, 4.0F, -3.0F, 4.0F, 2.0F, 1.0F),
                PartPose.offset(-2.0F, 18.0F, -4.0F));
        root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
                .texOffs(22, 22).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F)
                .texOffs(18, 32).addBox(-2.0F, 4.0F, -3.0F, 4.0F, 2.0F, 1.0F),
                PartPose.offset(2.0F, 18.0F, -4.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }


    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;

        this.head.yRot = netHeadYaw * ((float) Math.PI / 180.0F);
        this.head.xRot = headPitch * ((float) Math.PI / 180.0F);
        this.rightHindLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
        this.leftHindLeg.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount;
        this.rightFrontLeg.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount;
        this.leftFrontLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
    }
}

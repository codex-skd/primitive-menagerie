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
import com.skd.primitivemenagerie.entity.passive.Dodo;

/**
 * Dodo model, mirroring the original {@code ModelDodo}. The child scaling performed by the original
 * render method is handled by the (not yet ported) renderer in 1.21.
 *
 * @author Daveyx0
 */
public class ModelDodo extends EntityModel<LivingEntityRenderState> {

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart neck;
    private final ModelPart beak;
    private final ModelPart wing1;
    private final ModelPart wing2;
    private final ModelPart leg1;
    private final ModelPart leg2;
    private final ModelPart feet1;
    private final ModelPart feet2;
    private final ModelPart tail;

    public ModelDodo(ModelPart root) {
        super(root);
        this.root = root;
        this.body = root.getChild("Body");
        this.neck = root.getChild("Neck");
        this.beak = root.getChild("Beak");
        this.wing1 = root.getChild("Wing1");
        this.wing2 = root.getChild("Wing2");
        this.leg1 = root.getChild("Leg1");
        this.leg2 = root.getChild("Leg2");
        this.feet1 = root.getChild("Feet1");
        this.feet2 = root.getChild("Feet2");
        this.tail = root.getChild("Tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("Body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.0F, -5.0F, -6.0F, 8.0F, 9.0F, 12.0F)
                .texOffs(0, 21).addBox(-5.0F, -3.5F, -4.5F, 10.0F, 7.0F, 9.0F)
                .texOffs(30, 41).addBox(-3.0F, -4.0F, -7.0F, 6.0F, 7.0F, 1.0F)
                .texOffs(0, 37).addBox(-3.0F, 3.25F, -5.0F, 6.0F, 1.0F, 9.0F)
                .texOffs(0, 47).addBox(-3.0F, -4.5F, 6.0F, 6.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, -0.1919862F, 0.0F, 0.0F));
        root.addOrReplaceChild("Neck", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-2.0F, -8.0F, -2.5F, 4.0F, 9.0F, 4.0F)
                .texOffs(40, 13).addBox(-2.5F, -11.5F, -4.0F, 5.0F, 5.0F, 6.0F)
                .texOffs(38, 33).addBox(-3.0F, -10.75F, -4.5F, 6.0F, 4.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 16.0F, -6.0F, -0.2443461F, 0.0F, 0.0F));
        root.addOrReplaceChild("Beak", CubeListBuilder.create()
                .texOffs(44, 41).addBox(-1.5F, -10.0F, -2.5F, 3.0F, 3.0F, 4.0F)
                .texOffs(26, 49).addBox(-1.0F, -9.5F, -4.5F, 2.0F, 3.0F, 2.0F)
                .texOffs(14, 47).addBox(-1.5F, -10.25F, -7.0F, 3.0F, 3.0F, 3.0F)
                .texOffs(22, 59).addBox(-1.0F, -7.25F, -7.25F, 2.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 16.0F, -6.0F, 0.2792527F, 0.0F, 0.0F));
        root.addOrReplaceChild("Wing1", CubeListBuilder.create()
                .texOffs(38, 24).addBox(0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 5.0F)
                .texOffs(0, 59).addBox(0.25F, 3.5F, 0.5F, 1.0F, 2.0F, 1.0F)
                .texOffs(60, 53).addBox(0.25F, 3.5F, 2.0F, 1.0F, 3.0F, 1.0F)
                .texOffs(4, 59).addBox(0.25F, 3.5F, 3.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(4.0F, 12.0F, -3.0F, -0.1919862F, 0.0F, 0.0F));
        root.addOrReplaceChild("Wing2", CubeListBuilder.create()
                .texOffs(38, 24).addBox(-1.5F, 0.0F, 0.0F, 1.0F, 4.0F, 5.0F)
                .texOffs(0, 59).addBox(-1.25F, 3.5F, 0.5F, 1.0F, 2.0F, 1.0F)
                .texOffs(60, 53).addBox(-1.25F, 3.5F, 2.0F, 1.0F, 3.0F, 1.0F)
                .texOffs(4, 59).addBox(-1.25F, 3.5F, 3.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(-4.0F, 12.0F, -3.0F, -0.1919862F, 0.0F, 0.0F));
        root.addOrReplaceChild("Leg1", CubeListBuilder.create()
                .texOffs(44, 48).addBox(-0.95F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F),
                PartPose.offset(2.0F, 20.0F, 0.0F));
        root.addOrReplaceChild("Feet1", CubeListBuilder.create()
                .texOffs(54, 58).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 1.0F, 2.0F)
                .texOffs(46, 58).addBox(-2.0F, 3.0F, -3.0F, 1.0F, 1.0F, 3.0F)
                .texOffs(46, 58).addBox(-0.5F, 3.0F, -4.0F, 1.0F, 1.0F, 3.0F)
                .texOffs(46, 58).addBox(1.0F, 3.0F, -3.0F, 1.0F, 1.0F, 3.0F)
                .texOffs(16, 58).addBox(-0.5F, 3.0F, 1.0F, 1.0F, 1.0F, 2.0F),
                PartPose.offset(2.0F, 20.0F, 0.0F));
        root.addOrReplaceChild("Leg2", CubeListBuilder.create()
                .texOffs(44, 48).addBox(-1.05F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F),
                PartPose.offset(-2.0F, 20.0F, 0.0F));
        root.addOrReplaceChild("Feet2", CubeListBuilder.create()
                .texOffs(54, 58).addBox(-1.0F, 3.0F, -1.0F, 2.0F, 1.0F, 2.0F)
                .texOffs(46, 58).addBox(-2.0F, 3.0F, -3.0F, 1.0F, 1.0F, 3.0F)
                .texOffs(46, 58).addBox(-0.5F, 3.0F, -4.0F, 1.0F, 1.0F, 3.0F)
                .texOffs(46, 58).addBox(1.0F, 3.0F, -3.0F, 1.0F, 1.0F, 3.0F)
                .texOffs(16, 58).addBox(-0.5F, 3.0F, 1.0F, 1.0F, 1.0F, 2.0F),
                PartPose.offset(-2.0F, 20.0F, 0.0F));
        PartDefinition Tail = root.addOrReplaceChild("Tail", CubeListBuilder.create()
                .texOffs(52, 48).addBox(-1.5F, -1.5F, 0.25F, 3.0F, 3.0F, 2.0F),
                PartPose.offset(0.0F, 13.0F, 5.0F));
        PartDefinition plumea1 = Tail.addOrReplaceChild("plumea1", CubeListBuilder.create()
                .texOffs(34, 49).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(-1.25F, -0.5F, 2.0F, 0.35F, -0.4F, 0.0F));
        PartDefinition plumea2 = plumea1.addOrReplaceChild("plumea2", CubeListBuilder.create()
                .texOffs(14, 53).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.75F, 0.0F, 0.0F));
        plumea2.addOrReplaceChild("plumea3", CubeListBuilder.create()
                .texOffs(38, 54).addBox(-0.4F, -0.5F, -0.5F, 1.0F, 1.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.75F, 0.0F, 0.0F));
        PartDefinition plumeb1 = Tail.addOrReplaceChild("plumeb1", CubeListBuilder.create()
                .texOffs(52, 53).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, -0.5F, 2.0F, 0.35F, 0.0F, 0.0F));
        PartDefinition plumeb2 = plumeb1.addOrReplaceChild("plumeb2", CubeListBuilder.create()
                .texOffs(0, 54).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.75F, 0.0F, 0.0F));
        plumeb2.addOrReplaceChild("plumeb3", CubeListBuilder.create()
                .texOffs(8, 58).addBox(-0.4F, -0.5F, -0.5F, 1.0F, 1.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.75F, 0.0F, 0.0F));
        PartDefinition plumec1 = Tail.addOrReplaceChild("plumec1", CubeListBuilder.create()
                .texOffs(22, 54).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(1.25F, -0.5F, 2.0F, 0.35F, 0.4F, 0.0F));
        PartDefinition plumec2 = plumec1.addOrReplaceChild("plumec2", CubeListBuilder.create()
                .texOffs(30, 54).addBox(-0.55F, -1.0F, -0.5F, 1.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.75F, 0.0F, 0.0F));
        plumec2.addOrReplaceChild("plumec3", CubeListBuilder.create()
                .texOffs(38, 58).addBox(-0.4F, -0.5F, -0.5F, 1.0F, 1.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.75F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }


    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;

        this.neck.xRot = headPitch / (220F / (float) Math.PI) - 0.2443461F;
        this.neck.yRot = netHeadYaw / (220F / (float) Math.PI);
        this.beak.xRot = headPitch / (220F / (float) Math.PI) + 0.2792527F;
        this.beak.yRot = netHeadYaw / (220F / (float) Math.PI);
        this.leg2.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
        this.leg1.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount;
        this.feet1.xRot = this.leg1.xRot;
        this.feet2.xRot = this.leg2.xRot;
        this.wing2.zRot = ageInTicks;
        this.wing1.zRot = -ageInTicks;
    }
}

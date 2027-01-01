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
import com.skd.primitivemenagerie.entity.passive.FilchLizard;

/**
 * Filch lizard model, mirroring the original {@code ModelFilchLizard}. The lizard raises its front
 * body and spreads its "filch" arms while holding an item, exactly as in the original.
 *
 * @author Daveyx0
 */
public class ModelFilchLizard extends EntityModel<LivingEntityRenderState> {

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart tail;
    private final ModelPart leg1;
    private final ModelPart leg2;
    private final ModelPart leg3;
    private final ModelPart leg4;
    private final ModelPart foldHead;
    private final ModelPart foldFilch1;
    private final ModelPart foldFilch2;

    public ModelFilchLizard(ModelPart root) {
        super(root);
        this.root = root;
        this.body = root.getChild("Body");
        this.head = root.getChild("Head");
        this.tail = root.getChild("Tail");
        this.leg1 = root.getChild("Leg1");
        this.leg2 = root.getChild("Leg2");
        this.leg3 = root.getChild("Leg3");
        this.leg4 = root.getChild("Leg4");
        this.foldHead = root.getChild("FoldHead");
        this.foldFilch1 = root.getChild("FoldFilch1");
        this.foldFilch2 = root.getChild("FoldFilch2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("Body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.0F, -1.75F, -6.0F, 4.0F, 3.0F, 12.0F)
                .texOffs(32, 0).addBox(-1.5F, 0.75F, -5.5F, 3.0F, 1.0F, 11.0F)
                .texOffs(32, 12).addBox(-0.5F, -2.25F, -4.5F, 1.0F, 1.0F, 10.0F),
                PartPose.ZERO);
        PartDefinition Tail = root.addOrReplaceChild("Tail", CubeListBuilder.create()
                .texOffs(26, 23).addBox(-1.45F, -1.0F, -0.5F, 3.0F, 2.0F, 5.0F),
                PartPose.ZERO);
        PartDefinition Tail2 = Tail.addOrReplaceChild("Tail2", CubeListBuilder.create()
                .texOffs(42, 23).addBox(-1.05F, -1.0F, -0.5F, 2.0F, 2.0F, 5.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.12F, 0.0F, 0.0F));
        PartDefinition Tail3 = Tail2.addOrReplaceChild("Tail3", CubeListBuilder.create()
                .texOffs(16, 30).addBox(-0.9F, -0.5F, -0.5F, 2.0F, 1.0F, 5.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.12F, 0.0F, 0.0F));
        Tail3.addOrReplaceChild("Tail4", CubeListBuilder.create()
                .texOffs(42, 30).addBox(-0.6F, -0.5F, -0.5F, 1.0F, 1.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.12F, 0.0F, 0.0F));
        root.addOrReplaceChild("Leg1", CubeListBuilder.create()
                .texOffs(52, 30).addBox(0.0F, -1.0F, -0.9F, 3.0F, 2.0F, 2.0F)
                .texOffs(52, 34).addBox(3.0F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("Leg2", CubeListBuilder.create()
                .texOffs(52, 30).addBox(-3.0F, -1.0F, -0.9F, 3.0F, 2.0F, 2.0F)
                .texOffs(52, 34).addBox(-4.0F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("Leg3", CubeListBuilder.create()
                .texOffs(52, 30).addBox(0.0F, -1.0F, -0.9F, 3.0F, 2.0F, 2.0F)
                .texOffs(52, 34).addBox(3.0F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("Leg4", CubeListBuilder.create()
                .texOffs(52, 30).addBox(-3.0F, -1.0F, -0.9F, 3.0F, 2.0F, 2.0F)
                .texOffs(52, 34).addBox(-4.0F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("FoldFilch1", CubeListBuilder.create()
                .texOffs(0, 15).addBox(1.5F, -1.65F, -0.25F, 1.0F, 3.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, 21.0F, -6.0F, 0.0F, 0.0349066F, 0.0F));
        root.addOrReplaceChild("FoldFilch2", CubeListBuilder.create()
                .texOffs(0, 15).addBox(-2.5F, -1.65F, -0.25F, 1.0F, 3.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, 21.0F, -6.0F, 0.0F, -0.0349066F, 0.0F));
        root.addOrReplaceChild("FoldHead", CubeListBuilder.create()
                .texOffs(0, 30).addBox(-2.05F, -1.0F, -3.0F, 4.0F, 2.0F, 4.0F)
                .texOffs(30, 30).addBox(-1.5F, -0.75F, -5.5F, 3.0F, 2.0F, 3.0F)
                .texOffs(0, 24).addBox(-2.05F, 1.0F, -4.75F, 4.0F, 1.0F, 5.0F)
                .texOffs(30, 35).addBox(1.75F, -1.25F, -2.75F, 1.0F, 2.0F, 2.0F)
                .texOffs(30, 35).addBox(-2.75F, -1.25F, -2.75F, 1.0F, 2.0F, 2.0F),
                PartPose.offset(0.0F, 21.0F, -6.0F));
        PartDefinition Head = root.addOrReplaceChild("Head", CubeListBuilder.create()
                .texOffs(0, 30).addBox(-2.05F, -3.0F, -3.0F, 4.0F, 2.0F, 4.0F)
                .texOffs(30, 30).addBox(-1.5F, -2.75F, -5.5F, 3.0F, 2.0F, 3.0F)
                .texOffs(0, 24).addBox(-2.05F, -1.0F, -4.75F, 4.0F, 1.0F, 5.0F)
                .texOffs(30, 35).addBox(1.75F, -3.25F, -2.75F, 1.0F, 2.0F, 2.0F)
                .texOffs(30, 35).addBox(-2.75F, -3.25F, -2.75F, 1.0F, 2.0F, 2.0F),
                PartPose.offset(0.0F, 12.0F, -1.0F));
        Head.addOrReplaceChild("Filch1", CubeListBuilder.create()
                .texOffs(14, 15).addBox(-2.5F, -9.0F, 0.0F, 5.0F, 8.0F, 1.0F)
                .texOffs(60, 34).addBox(-0.5F, -11.0F, 0.0F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -1.5F, -0.5F, -0.25F, 0.0F, 0.42F));
        Head.addOrReplaceChild("Filch2", CubeListBuilder.create()
                .texOffs(14, 15).addBox(-2.5F, -9.0F, 0.05F, 5.0F, 8.0F, 1.0F)
                .texOffs(60, 34).addBox(-0.5F, -11.0F, 0.05F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -1.5F, -0.5F, -0.25F, 0.0F, -0.42F));
        Head.addOrReplaceChild("Filch3", CubeListBuilder.create()
                .texOffs(14, 15).addBox(-2.5F, -9.0F, 0.0F, 5.0F, 8.0F, 1.0F)
                .texOffs(60, 34).addBox(-0.5F, -11.0F, 0.0F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -1.5F, -0.1F, -0.25F, 0.0F, 1.2F));
        Head.addOrReplaceChild("Filch4", CubeListBuilder.create()
                .texOffs(14, 15).addBox(-2.5F, -9.0F, 0.05F, 5.0F, 8.0F, 1.0F)
                .texOffs(60, 34).addBox(-0.5F, -11.0F, 0.05F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -1.5F, -0.1F, -0.25F, 0.0F, -1.2F));
        Head.addOrReplaceChild("Filch5", CubeListBuilder.create()
                .texOffs(14, 15).addBox(-2.5F, -9.0F, 0.0F, 5.0F, 8.0F, 1.0F)
                .texOffs(60, 34).addBox(-0.5F, -11.0F, 0.0F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -1.5F, 0.3F, -0.25F, 0.0F, 1.98F));
        Head.addOrReplaceChild("Filch6", CubeListBuilder.create()
                .texOffs(14, 15).addBox(-2.5F, -9.0F, 0.05F, 5.0F, 8.0F, 1.0F)
                .texOffs(60, 34).addBox(-0.5F, -11.0F, 0.05F, 1.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -1.5F, 0.3F, -0.25F, 0.0F, -1.98F));
        return LayerDefinition.create(mesh, 64, 64);
    }


    /** @return the front-right leg part, used by the held-item layer */
    public ModelPart getLeg1() {
        return this.leg1;
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;
        FilchLizard entity = (FilchLizard) PMRenderStateData.get(state);

        float pitch = headPitch * ((float) Math.PI / 180.0F);
        float yaw = netHeadYaw * ((float) Math.PI / 180.0F);
        float swing = Mth.cos(limbSwing * 0.6662F * 2.0F + (float) Math.PI) * 0.6F * limbSwingAmount;

        boolean holdingItem = !entity.getMainHandItem().isEmpty();
        this.head.visible = holdingItem;
        this.foldHead.visible = !holdingItem;
        this.foldFilch1.visible = !holdingItem;
        this.foldFilch2.visible = !holdingItem;

        if (holdingItem) {
            this.leg1.setPos(-2.0F, 13.0F, -1.0F);
            this.leg1.setRotation(0.0F, 1.047198F, 0.6981317F);
            this.leg2.setPos(2.0F, 13.0F, -1.0F);
            this.leg2.setRotation(0.0F, -1.047198F, -0.6981317F);
            this.leg3.setPos(2.0F, 20.0F, 5.0F);
            this.leg3.setRotation(0.0F, 0.0F, 1.396263F);
            this.leg4.setPos(-2.0F, 20.0F, 5.0F);
            this.leg4.setRotation(0.0F, 0.0F, -1.396263F);
            this.body.setPos(0.0F, 16.0F, 2.0F);
            this.body.setRotation(-0.9948377F, 0.0F, 0.0F);
            this.tail.setPos(0.0F, 20.0F, 6.0F);
            this.tail.setRotation(0.6806784F, 0.0F, 0.0F);

            this.head.xRot = pitch;
            this.head.yRot = yaw;
        } else {
            this.leg1.setPos(2.0F, 22.0F, -4.0F);
            this.leg1.setRotation(0.0F, 0.0F, 0.3839724F);
            this.leg2.setPos(-2.0F, 22.0F, -4.0F);
            this.leg2.setRotation(0.0F, 0.0F, -0.3839724F);
            this.leg3.setPos(2.0F, 22.0F, 5.0F);
            this.leg3.setRotation(0.0F, 0.0F, 0.3839724F);
            this.leg4.setPos(-2.0F, 22.0F, 5.0F);
            this.leg4.setRotation(0.0F, 0.0F, -0.3839724F);
            this.body.setPos(0.0F, 21.0F, 0.0F);
            this.body.setRotation(0.0F, 0.0F, 0.0F);
            this.tail.setPos(0.0F, 21.0F, 6.0F);
            this.tail.setRotation(0.0F, 0.0F, 0.0F);

            this.leg1.yRot = swing;
            this.leg2.yRot = -swing;

            this.foldHead.xRot = pitch;
            this.foldHead.yRot = yaw;
        }

        this.leg3.yRot = swing;
        this.leg4.yRot = swing;
        this.tail.yRot = -Mth.cos(limbSwing * 0.6662F * 2.0F + (float) Math.PI) * 0.2F * limbSwingAmount;
    }
}

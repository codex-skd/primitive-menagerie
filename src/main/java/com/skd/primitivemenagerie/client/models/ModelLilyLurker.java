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
import com.skd.primitivemenagerie.entity.monster.LilyLurker;

/**
 * Lily lurker model, mirroring the original {@code ModelLilyLurker}. The two root parts only show
 * while the entity holds an item, as in the original.
 *
 * @author Daveyx0
 */
public class ModelLilyLurker extends EntityModel<LivingEntityRenderState> {

    private final ModelPart root;
    private final ModelPart body1;
    private final ModelPart fin1;
    private final ModelPart fin2;
    private final ModelPart body2;
    private final ModelPart fin3;
    private final ModelPart fin4;
    private final ModelPart root1;
    private final ModelPart root2;

    public ModelLilyLurker(ModelPart root) {
        super(root);
        this.root = root;
        this.body1 = root.getChild("Body1");
        this.fin1 = root.getChild("Fin1");
        this.fin2 = root.getChild("Fin2");
        this.body2 = root.getChild("Body2");
        this.fin3 = root.getChild("Fin3");
        this.fin4 = root.getChild("Fin4");
        this.root1 = root.getChild("Root1");
        this.root2 = root.getChild("Root2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("Body1", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.5F, -1.5F, -4.5F, 9.0F, 3.0F, 9.0F)
                .texOffs(0, 12).addBox(-4.0F, 1.25F, -4.25F, 8.0F, 2.0F, 9.0F)
                .texOffs(36, 6).addBox(-3.5F, -2.25F, -1.0F, 7.0F, 1.0F, 5.0F)
                .texOffs(36, 0).addBox(-5.0F, 1.75F, -6.0F, 10.0F, 2.0F, 4.0F)
                .texOffs(0, 23).addBox(-3.0F, -2.75F, 0.5F, 2.0F, 1.0F, 3.0F)
                .texOffs(36, 23).addBox(1.0F, -2.75F, 1.5F, 2.0F, 1.0F, 2.0F)
                .texOffs(60, 17).addBox(-4.25F, 0.25F, -5.75F, 1.0F, 2.0F, 1.0F)
                .texOffs(60, 17).addBox(-2.375F, 0.25F, -5.75F, 1.0F, 2.0F, 1.0F)
                .texOffs(60, 17).addBox(-0.5F, 0.25F, -5.75F, 1.0F, 2.0F, 1.0F)
                .texOffs(60, 17).addBox(1.375F, 0.25F, -5.75F, 1.0F, 2.0F, 1.0F)
                .texOffs(60, 17).addBox(3.25F, 0.25F, -5.75F, 1.0F, 2.0F, 1.0F)
                .texOffs(44, 23).addBox(-3.25F, 1.0F, -5.25F, 1.0F, 1.0F, 1.0F)
                .texOffs(44, 23).addBox(-1.375F, 1.0F, -5.25F, 1.0F, 1.0F, 1.0F)
                .texOffs(44, 23).addBox(0.5F, 1.0F, -5.25F, 1.0F, 1.0F, 1.0F)
                .texOffs(44, 23).addBox(2.375F, 1.0F, -5.25F, 1.0F, 1.0F, 1.0F)
                .texOffs(10, 23).addBox(2.75F, -2.75F, -3.75F, 2.0F, 2.0F, 2.0F)
                .texOffs(52, 17).addBox(3.75F, 1.5F, 0.0F, 1.0F, 2.0F, 3.0F)
                .texOffs(10, 23).addBox(-4.75F, -2.75F, -3.75F, 2.0F, 2.0F, 2.0F)
                .texOffs(52, 17).addBox(-4.75F, 1.5F, 0.0F, 1.0F, 2.0F, 3.0F),
                PartPose.offset(0.0F, 20.0F, 0.0F));
        root.addOrReplaceChild("Fin1", CubeListBuilder.create()
                .texOffs(34, 18).addBox(0.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F)
                .texOffs(58, 22).addBox(4.0F, 0.0F, -2.25F, 2.0F, 1.0F, 1.0F)
                .texOffs(26, 26).addBox(4.0F, 0.0F, -0.5F, 3.0F, 1.0F, 1.0F)
                .texOffs(58, 22).addBox(4.0F, 0.0F, 1.25F, 2.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(3.0F, 22.0F, -1.0F, 0.0F, -0.6806784F, 0.0F));
        root.addOrReplaceChild("Fin2", CubeListBuilder.create()
                .texOffs(34, 18).addBox(0.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F)
                .texOffs(58, 22).addBox(4.0F, 0.0F, -2.25F, 2.0F, 1.0F, 1.0F)
                .texOffs(26, 26).addBox(4.0F, 0.0F, -0.5F, 3.0F, 1.0F, 1.0F)
                .texOffs(58, 22).addBox(4.0F, 0.0F, 1.25F, 2.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(-3.0F, 22.0F, -1.0F, 0.0F, -2.460914F, 0.0F));
        root.addOrReplaceChild("Body2", CubeListBuilder.create()
                .texOffs(34, 12).addBox(-3.0F, -1.8F, -0.5F, 6.0F, 3.0F, 3.0F)
                .texOffs(50, 22).addBox(-0.5F, -3.5F, -0.25F, 1.0F, 2.0F, 3.0F),
                PartPose.offset(0.0F, 22.0F, 5.0F));
        root.addOrReplaceChild("Fin3", CubeListBuilder.create()
                .texOffs(52, 12).addBox(0.0F, 0.0F, 0.0F, 2.0F, 1.0F, 4.0F)
                .texOffs(26, 23).addBox(0.0F, 0.0F, 4.0F, 3.0F, 1.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 22.0F, 7.0F, 0.0F, 0.4712389F, 0.0F));
        root.addOrReplaceChild("Fin4", CubeListBuilder.create()
                .texOffs(52, 12).addBox(-2.0F, 0.0F, 0.0F, 2.0F, 1.0F, 4.0F)
                .texOffs(26, 23).addBox(-3.0F, 0.0F, 4.0F, 3.0F, 1.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 22.0F, 7.0F, 0.0F, -0.4712389F, 0.0F));
        root.addOrReplaceChild("Root1", CubeListBuilder.create()
                .texOffs(60, 6).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 21.0F, -2.0F, -0.6981317F, 0.0F, 0.0F));
        root.addOrReplaceChild("Root2", CubeListBuilder.create()
                .texOffs(60, 6).addBox(-0.45F, -4.0F, -0.5F, 1.0F, 5.0F, 1.0F)
                .texOffs(18, 23).addBox(-1.0F, -0.75F, -1.75F, 2.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 16.5F, 1.0F, 0.3316126F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 32);
    }


    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;
        LilyLurker entity = (LilyLurker) PMRenderStateData.get(state);

        this.fin1.yRot = Mth.cos(limbSwing * 0.6662F * 2.0F + (float) Math.PI) * 0.6F * limbSwingAmount - 0.6806784F;
        this.fin2.yRot = -Mth.cos(limbSwing * 0.6662F * 2.0F + (float) Math.PI) * 0.6F * limbSwingAmount - 2.460914F;
        this.fin3.xRot = Mth.cos(limbSwing * 0.6662F * 2.0F + (float) Math.PI) * 0.6F * limbSwingAmount;
        this.fin4.xRot = Mth.cos(limbSwing * 0.6662F * 2.0F + (float) Math.PI) * 0.6F * limbSwingAmount;

        boolean holdingItem = !entity.getMainHandItem().isEmpty();
        this.root1.visible = holdingItem;
        this.root2.visible = holdingItem;
    }
}

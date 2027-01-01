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

import com.skd.primitivemenagerie.entity.monster.Mimic;

/**
 * Mimic chest model, mirroring the original {@code ModelMimic}.
 *
 * @author Daveyx0
 */
public class ModelMimic extends EntityModel<LivingEntityRenderState> {

    private final ModelPart root;
    private final ModelPart top;
    private final ModelPart lock;
    private final ModelPart bottom;
    private final ModelPart teeth;

    public ModelMimic(ModelPart root) {
        super(root);
        this.root = root;
        this.top = root.getChild("Top");
        this.lock = root.getChild("Lock");
        this.bottom = root.getChild("Bottom");
        this.teeth = root.getChild("Teeth");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("Top", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, -5.0F, -14.0F, 14.0F, 5.0F, 14.0F)
                .texOffs(20, 43).addBox(-5.95F, -0.5F, -13.0F, 12.0F, 1.0F, 10.0F)
                .texOffs(6, 0).addBox(-5.9F, 0.25F, -13.25F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(-3.2F, 0.25F, -13.25F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(-0.5F, 0.25F, -13.25F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(2.2F, 0.25F, -13.25F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(4.9F, 0.25F, -13.25F, 1.0F, 2.0F, 1.0F)
                .texOffs(10, 0).addBox(-4.55F, 0.25F, -12.9F, 1.0F, 1.0F, 1.0F)
                .texOffs(10, 0).addBox(-1.85F, 0.25F, -12.9F, 1.0F, 1.0F, 1.0F)
                .texOffs(10, 0).addBox(0.85F, 0.25F, -12.9F, 1.0F, 1.0F, 1.0F)
                .texOffs(10, 0).addBox(3.55F, 0.25F, -12.9F, 1.0F, 1.0F, 1.0F)
                .texOffs(6, 0).addBox(-6.15F, 0.25F, -10.6F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(-6.15F, 0.25F, -7.8F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(-6.15F, 0.25F, -5.0F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(5.15F, 0.25F, -10.6F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(5.15F, 0.25F, -7.8F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(5.15F, 0.25F, -5.0F, 1.0F, 2.0F, 1.0F)
                .texOffs(0, 5).addBox(1.5F, 0.25F, -8.75F, 3.0F, 1.0F, 3.0F)
                .texOffs(0, 5).addBox(-4.5F, 0.25F, -8.75F, 3.0F, 1.0F, 3.0F),
                PartPose.offset(0.0F, 15.0F, 7.0F));
        root.addOrReplaceChild("Lock", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.0F, -2.0F, -15.0F, 2.0F, 4.0F, 1.0F),
                PartPose.offset(0.0F, 15.0F, 7.0F));
        root.addOrReplaceChild("Bottom", CubeListBuilder.create()
                .texOffs(0, 19).addBox(-7.0F, 0.0F, -7.0F, 14.0F, 10.0F, 14.0F),
                PartPose.offset(0.0F, 14.0F, 0.0F));
        PartDefinition Teeth = root.addOrReplaceChild("Teeth", CubeListBuilder.create()
                .texOffs(20, 43).addBox(-6.0F, -0.5F, -6.0F, 12.0F, 1.0F, 10.0F)
                .texOffs(6, 0).addBox(-6.4F, -2.25F, -6.6F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(-4.1F, -2.25F, -6.6F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(3.1F, -2.25F, -6.6F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(5.4F, -2.25F, -6.6F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(-6.35F, -2.0F, -3.8F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(-6.35F, -2.0F, -1.0F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(-6.35F, -2.0F, 1.8F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(5.35F, -2.0F, -3.8F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(5.35F, -2.0F, -1.0F, 1.0F, 2.0F, 1.0F)
                .texOffs(6, 0).addBox(5.35F, -2.0F, 1.8F, 1.0F, 2.0F, 1.0F),
                PartPose.offset(0.0F, 14.0F, 0.0F));
        PartDefinition tongue = Teeth.addOrReplaceChild("tongue", CubeListBuilder.create()
                .texOffs(0, 53).addBox(-2.5F, -1.0F, -10.0F, 5.0F, 1.0F, 10.0F),
                PartPose.offset(0.0F, -0.5F, 3.0F));
        PartDefinition tongueTip = tongue.addOrReplaceChild("tongueTip", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-2.0F, 0.0F, -5.0F, 4.0F, 1.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, -1.0F, -10.0F, 0.95F, 0.0F, 0.0F));
        tongueTip.addOrReplaceChild("tongueEnd", CubeListBuilder.create()
                .texOffs(42, 7).addBox(-1.5F, 0.05F, -2.0F, 3.0F, 1.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -5.0F, 0.5F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }


    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;

        this.top.xRot = ageInTicks;
        this.lock.xRot = ageInTicks;
    }
}

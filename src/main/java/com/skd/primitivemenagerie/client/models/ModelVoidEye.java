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

import com.skd.primitivemenagerie.entity.monster.VoidEye;

/**
 * Void eye model, mirroring the original {@code ModelVoidEye(boolean)}. The original could hide the
 * two body shells (used by the "seen" overlay layer); all parts share this single layer in 1.21 and
 * the renderer/layer toggle their visibility.
 *
 * @author Daveyx0
 */
public class ModelVoidEye extends EntityModel<LivingEntityRenderState> {

    private final ModelPart root;
    private final ModelPart body1;
    private final ModelPart body2;
    private final ModelPart eye;

    public ModelVoidEye(ModelPart root) {
        super(root);
        this.root = root;
        this.body1 = root.getChild("body1");
        this.body2 = root.getChild("body2");
        this.eye = root.getChild("eye");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body1", CubeListBuilder.create()
                .texOffs(0, 17).addBox(-6.0F, -6.0F, -3.25F, 12.0F, 2.0F, 2.0F)
                .texOffs(0, 17).addBox(-6.0F, 4.0F, -3.25F, 12.0F, 2.0F, 2.0F)
                .texOffs(32, 0).addBox(-6.0F, -4.0F, -3.25F, 2.0F, 8.0F, 2.0F)
                .texOffs(32, 0).addBox(4.0F, -4.0F, -3.25F, 2.0F, 8.0F, 2.0F)
                .texOffs(0, 12).addBox(-1.0F, -7.0F, -3.5F, 2.0F, 2.0F, 3.0F)
                .texOffs(0, 12).addBox(-1.0F, 5.0F, -3.5F, 2.0F, 2.0F, 3.0F),
                PartPose.offset(0.0F, 17.0F, 0.0F));
        root.addOrReplaceChild("body2", CubeListBuilder.create()
                .texOffs(10, 13).addBox(-7.0F, -7.0F, 2.0F, 14.0F, 2.0F, 2.0F)
                .texOffs(10, 13).addBox(-7.0F, 5.0F, 2.0F, 14.0F, 2.0F, 2.0F)
                .texOffs(24, 0).addBox(-7.0F, -5.0F, 2.0F, 2.0F, 10.0F, 2.0F)
                .texOffs(24, 0).addBox(5.0F, -5.0F, 2.0F, 2.0F, 10.0F, 2.0F)
                .texOffs(40, 7).addBox(-1.5F, -8.5F, 1.5F, 3.0F, 3.0F, 3.0F)
                .texOffs(40, 7).addBox(-1.5F, 5.5F, 1.5F, 3.0F, 3.0F, 3.0F)
                .texOffs(40, 7).addBox(-8.5F, -1.5F, 1.5F, 3.0F, 3.0F, 3.0F)
                .texOffs(40, 7).addBox(5.5F, -1.5F, 1.5F, 3.0F, 3.0F, 3.0F)
                .texOffs(40, 0).addBox(-6.0F, -6.0F, 4.0F, 2.0F, 2.0F, 5.0F)
                .texOffs(40, 0).addBox(-6.0F, 4.0F, 4.0F, 2.0F, 2.0F, 5.0F)
                .texOffs(40, 0).addBox(4.0F, -6.0F, 4.0F, 2.0F, 2.0F, 5.0F)
                .texOffs(40, 0).addBox(4.0F, 4.0F, 4.0F, 2.0F, 2.0F, 5.0F)
                .texOffs(42, 13).addBox(-5.5F, -5.5F, 9.0F, 1.0F, 1.0F, 3.0F)
                .texOffs(42, 13).addBox(-5.5F, 4.5F, 9.0F, 1.0F, 1.0F, 3.0F)
                .texOffs(42, 13).addBox(4.5F, -5.5F, 9.0F, 1.0F, 1.0F, 3.0F)
                .texOffs(42, 13).addBox(4.5F, 4.5F, 9.0F, 1.0F, 1.0F, 3.0F),
                PartPose.offset(0.0F, 17.0F, 0.0F));
        root.addOrReplaceChild("eye", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(52, 7).addBox(-2.0F, -2.0F, 3.0F, 4.0F, 4.0F, 2.0F),
                PartPose.offset(0.0F, 17.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }


    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;

        this.body1.zRot -= 0.0075F;
        this.body2.zRot += 0.0075F;
        this.eye.yRot = netHeadYaw / 57.29578F;
        this.eye.xRot = headPitch / 57.29578F;
    }
}

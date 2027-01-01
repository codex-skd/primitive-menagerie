// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
// Original model by KodaichiZero (brain slime); its geometry was replaced with a new mesh made for Primitive Menagerie.
package com.skd.primitivemenagerie.client.models;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

import com.skd.primitivemenagerie.entity.monster.BrainSlime;

/**
 * Brain slime model. The original {@code ModelBrainSlime(int)} selected between the outer gel shell
 * and the inner body with eyes depending on the passed texture offset; both variants live in this
 * single layer in 1.21 so the renderer can toggle their visibility.
 *
 * <p>TODO(entity-phase): the renderer must hide {@code cube} for the inner model and hide
 * {@code inner_cube}/{@code right_eye}/{@code left_eye}/{@code mouth} for the outer gel layer, exactly
 * like the vanilla {@code SlimeRenderer}.</p>
 *
 * @author Daveyx0
 * @author KodaichiZero
 */
public class ModelBrainSlime extends EntityModel<LivingEntityRenderState> {

    private final ModelPart root;
    private final ModelPart cube;
    private final ModelPart innerCube;
    private final ModelPart rightEye;
    private final ModelPart leftEye;
    private final ModelPart mouth;

    public ModelBrainSlime(ModelPart root) {
        super(root);
        this.root = root;
        this.cube = root.getChild("cube");
        this.innerCube = root.getChild("inner_cube");
        this.rightEye = root.getChild("right_eye");
        this.leftEye = root.getChild("left_eye");
        this.mouth = root.getChild("mouth");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("cube", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.0F, 18.0F, -4.0F, 8.0F, 6.0F, 8.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("inner_cube", CubeListBuilder.create()
                .texOffs(32, 12).addBox(-3.5F, 14.0F, -3.5F, 3.0F, 5.0F, 7.0F)
                .texOffs(32, 0).addBox(0.5F, 14.0F, -3.5F, 3.0F, 5.0F, 7.0F)
                .texOffs(14, 20).addBox(-2.75F, 13.0F, -2.5F, 2.0F, 1.0F, 5.0F)
                .texOffs(14, 14).addBox(0.75F, 13.0F, -2.5F, 2.0F, 1.0F, 5.0F)
                .texOffs(52, 7).addBox(-3.75F, 15.25F, -2.0F, 1.0F, 3.0F, 4.0F)
                .texOffs(52, 0).addBox(2.75F, 15.25F, -2.0F, 1.0F, 3.0F, 4.0F)
                .texOffs(28, 24).addBox(-3.0F, 14.75F, -4.25F, 2.0F, 2.0F, 1.0F)
                .texOffs(8, 24).addBox(1.0F, 14.75F, -4.25F, 2.0F, 2.0F, 1.0F)
                .texOffs(0, 14).addBox(-0.5F, 14.5F, -3.0F, 1.0F, 4.0F, 6.0F)
                .texOffs(52, 20).addBox(-2.0F, 16.25F, 2.25F, 4.0F, 3.0F, 2.0F)
                .texOffs(52, 14).addBox(-1.0F, 19.0F, -1.0F, 2.0F, 4.0F, 2.0F)
                .texOffs(34, 24).addBox(-2.5F, 22.25F, -0.5F, 5.0F, 1.0F, 1.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("right_eye", CubeListBuilder.create()
                .texOffs(0, 24).addBox(-3.25F, 20.0F, -3.75F, 2.0F, 2.0F, 2.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("left_eye", CubeListBuilder.create()
                .texOffs(0, 24).addBox(1.25F, 20.0F, -3.75F, 2.0F, 2.0F, 2.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("mouth", CubeListBuilder.create()
                .texOffs(46, 24).addBox(-1.0F, 22.0F, -3.75F, 2.0F, 1.0F, 1.0F),
                PartPose.ZERO);
        return LayerDefinition.create(mesh, 64, 32);
    }


    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;

        // No animation in the original.
    }
}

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
import com.skd.primitivemenagerie.entity.passive.GroveSprite;

/**
 * Grove sprite model, mirroring the original {@code ModelGroveSprite}. The original built a stump
 * variant or a leaves variant depending on a constructor argument; both share this single layer in
 * 1.21 so the renderer and the leaves overlay layer can toggle their parts.
 *
 * <p>TODO(entity-phase): the renderer must hide {@code bipedHeadwear}/{@code stem} and show the
 * {@code leaf0..2} parts for the leaves layer (original {@code ModelGroveSprite(1)}), and read
 * {@code EntityGroveSprite.isBegging()}. The leaves' render-time pivot rotation performed by the
 * original with GL calls cannot be represented in a static layer and is left to the renderer.</p>
 *
 * @author Daveyx0
 */
public class ModelGroveSprite extends EntityModel<LivingEntityRenderState> {

    private final ModelPart root;
    private final ModelPart bipedHead;
    private final ModelPart bipedBody;
    private final ModelPart bipedHeadwear;
    private final ModelPart bipedRightArm;
    private final ModelPart bipedLeftArm;
    private final ModelPart bipedRightLeg;
    private final ModelPart bipedLeftLeg;
    private final ModelPart stem;
    private final ModelPart[] leaf = new ModelPart[3];

    public ModelGroveSprite(ModelPart root) {
        super(root);
        this.root = root;
        this.bipedHead = root.getChild("bipedHead");
        this.bipedBody = root.getChild("bipedBody");
        this.bipedHeadwear = root.getChild("bipedHeadwear");
        this.bipedRightArm = root.getChild("bipedRightArm");
        this.bipedLeftArm = root.getChild("bipedLeftArm");
        this.bipedRightLeg = root.getChild("bipedRightLeg");
        this.bipedLeftLeg = root.getChild("bipedLeftLeg");
        this.stem = root.getChild("stem");
        for (int i = 0; i < this.leaf.length; i++) {
            this.leaf[i] = root.getChild("leaf" + i);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition bipedHead = root.addOrReplaceChild("bipedHead", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                .texOffs(14, 21).addBox(-3.5F, -4.75F, -3.5F, 7.0F, 1.0F, 1.0F)
                .texOffs(30, 21).addBox(-1.0F, -3.0F, -4.0F, 2.0F, 1.0F, 1.0F)
                .texOffs(4, 21).addBox(-3.0F, -8.0F, -3.0F, 2.0F, 2.0F, 1.0F)
                .texOffs(0, 22).addBox(2.0F, -7.0F, -3.0F, 1.0F, 1.0F, 1.0F)
                .texOffs(46, 15).addBox(2.0F, -8.0F, -2.0F, 1.0F, 2.0F, 3.0F)
                .texOffs(8, 17).addBox(-3.0F, -7.0F, 0.0F, 1.0F, 1.0F, 3.0F)
                .texOffs(54, 19).addBox(-1.0F, -8.0F, 2.0F, 3.0F, 2.0F, 1.0F)
                .texOffs(0, 12).addBox(-3.25F, -6.25F, -1.5F, 1.0F, 3.0F, 3.0F)
                .texOffs(24, 17).addBox(1.25F, -6.5F, 1.25F, 2.0F, 2.0F, 2.0F),
                PartPose.offset(0.0F, -1.0F, 0.0F));
        bipedHead.addOrReplaceChild("twigL", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-0.5F, -3.5F, -0.6F, 1.0F, 4.0F, 1.0F)
                .texOffs(54, 15).addBox(-1.5F, -5.5F, -1.0F, 3.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, -4.0F, 0.5F, 0.0F, 0.0F, 0.7F));
        bipedHead.addOrReplaceChild("twigR", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-0.5F, -3.5F, -0.6F, 1.0F, 4.0F, 1.0F)
                .texOffs(54, 15).addBox(-1.5F, -5.5F, -1.0F, 3.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, -4.0F, 0.5F, 0.0F, 0.0F, -0.7F));
        root.addOrReplaceChild("bipedBody", CubeListBuilder.create()
                .texOffs(24, 0).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 6.0F, 4.0F)
                .texOffs(42, 8).addBox(-3.0F, 0.25F, -2.5F, 3.0F, 2.0F, 5.0F)
                .texOffs(0, 18).addBox(0.0F, 1.5F, -2.4F, 1.0F, 3.0F, 1.0F),
                PartPose.offset(0.0F, -0.9375F, 0.0F));
        root.addOrReplaceChild("bipedHeadwear", CubeListBuilder.create()
                .texOffs(16, 17).addBox(-1.5F, -4.0F, 2.5F, 3.0F, 3.0F, 1.0F),
                PartPose.offset(0.0F, -1.0F, 0.0F));
        root.addOrReplaceChild("bipedRightArm", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-2.0F, -1.0F, -1.5F, 3.0F, 5.0F, 3.0F)
                .texOffs(36, 20).addBox(-1.75F, -1.75F, -1.0F, 2.0F, 1.0F, 2.0F)
                .texOffs(52, 22).addBox(0.0F, 4.0F, -1.5F, 1.0F, 1.0F, 1.0F)
                .texOffs(10, 21).addBox(-2.0F, 4.0F, -1.5F, 1.0F, 2.0F, 1.0F)
                .texOffs(52, 22).addBox(-1.0F, 4.0F, 0.5F, 1.0F, 1.0F, 1.0F),
                PartPose.offset(-3.5F, 0.0F, 0.0F));
        root.addOrReplaceChild("bipedLeftArm", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-1.0F, -1.0F, -1.5F, 3.0F, 5.0F, 3.0F)
                .texOffs(36, 20).addBox(-0.25F, -1.75F, -1.0F, 2.0F, 1.0F, 2.0F)
                .texOffs(52, 22).addBox(-1.0F, 4.0F, -1.5F, 1.0F, 1.0F, 1.0F)
                .texOffs(10, 21).addBox(1.0F, 4.0F, -1.5F, 1.0F, 2.0F, 1.0F)
                .texOffs(52, 22).addBox(0.0F, 4.0F, 0.5F, 1.0F, 1.0F, 1.0F),
                PartPose.offset(3.5F, 0.0F, 0.0F));
        root.addOrReplaceChild("bipedRightLeg", CubeListBuilder.create()
                .texOffs(24, 10).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F)
                .texOffs(36, 15).addBox(0.25F, 3.5F, -2.75F, 1.0F, 1.0F, 4.0F)
                .texOffs(36, 15).addBox(-2.0F, 3.5F, -2.25F, 1.0F, 1.0F, 4.0F),
                PartPose.offset(-1.5F, 5.0F, 0.0F));
        root.addOrReplaceChild("bipedLeftLeg", CubeListBuilder.create()
                .texOffs(24, 10).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F)
                .texOffs(36, 15).addBox(-1.25F, 3.5F, -2.75F, 1.0F, 1.0F, 4.0F)
                .texOffs(36, 15).addBox(1.0F, 3.5F, -2.25F, 1.0F, 1.0F, 4.0F),
                PartPose.offset(1.5F, 5.0F, 0.0F));
        root.addOrReplaceChild("stem", CubeListBuilder.create()
                .texOffs(32, 17).addBox(-0.5F, -9.0F, -0.5F, 1.0F, 3.0F, 1.0F),
                PartPose.offset(0.0F, -1.0F, 0.0F));
        root.addOrReplaceChild("leaf0", CubeListBuilder.create()
                .texOffs(8, 12).addBox(-1.5F, -9.5F, -3.5F, 3.0F, 1.0F, 4.0F)
                .texOffs(44, 20).addBox(-1.0F, -9.25F, -5.5F, 2.0F, 1.0F, 2.0F),
                PartPose.offset(0.0F, -1.0F, 0.0F));
        root.addOrReplaceChild("leaf1", CubeListBuilder.create()
                .texOffs(8, 12).addBox(-1.5F, -9.4F, -3.5F, 3.0F, 1.0F, 4.0F)
                .texOffs(44, 20).addBox(-1.0F, -9.15F, -5.5F, 2.0F, 1.0F, 2.0F),
                PartPose.offset(0.0F, -1.0F, 0.0F));
        root.addOrReplaceChild("leaf2", CubeListBuilder.create()
                .texOffs(8, 12).addBox(-1.5F, -9.3F, -3.5F, 3.0F, 1.0F, 4.0F)
                .texOffs(44, 20).addBox(-1.0F, -9.05F, -5.5F, 2.0F, 1.0F, 2.0F),
                PartPose.offset(0.0F, -1.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 32);
    }


    /** @return the right arm part, used by the held-item layer */
    public ModelPart getRightArm() {
        return this.bipedRightArm;
    }

    /**
     * Selects the stump variant (original {@code ModelGroveSprite(0)}) or the leaves variant
     * (original {@code ModelGroveSprite(1)}) for this model instance. The renderer uses a stump
     * instance for the body and the two overlay layers use a stump and a leaves instance.
     */
    public void setVariant(boolean leavesVariant) {
        for (int i = 0; i < this.leaf.length; i++) {
            this.leaf[i].visible = leavesVariant;
        }

        this.bipedHeadwear.visible = !leavesVariant;
        this.bipedRightArm.visible = !leavesVariant;
        this.bipedLeftArm.visible = !leavesVariant;
        this.bipedRightLeg.visible = !leavesVariant;
        this.bipedLeftLeg.visible = !leavesVariant;
        this.stem.visible = !leavesVariant;
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;
        GroveSprite entity = (GroveSprite) PMRenderStateData.get(state);

        this.bipedHead.yRot = netHeadYaw / 57.29578F;
        this.bipedHead.xRot = headPitch / 57.29578F;

        // Stump variant (original render == 0).
        this.stem.yRot = this.bipedHeadwear.yRot = this.bipedHead.yRot;
        this.stem.xRot = this.bipedHeadwear.xRot = this.bipedHead.xRot;

        this.bipedLeftArm.xRot = Mth.cos(limbSwing * 0.6662F * 2.0F + (float) Math.PI) * 0.8F * limbSwingAmount;
        this.bipedRightArm.xRot = -Mth.cos(limbSwing * 0.6662F * 2.0F + (float) Math.PI) * 0.8F * limbSwingAmount;
        this.bipedRightLeg.xRot = Mth.cos(limbSwing * 0.6662F * 2.0F + (float) Math.PI) * 0.8F * limbSwingAmount;
        this.bipedLeftLeg.xRot = -Mth.cos(limbSwing * 0.6662F * 2.0F + (float) Math.PI) * 0.8F * limbSwingAmount;

        if (entity.isBegging()) {
            this.bipedRightArm.xRot = -1.3F;
        }

        // Leaves variant (original render == 1): a static spin per leaf index.
        for (int i = 0; i < this.leaf.length; i++) {
            this.leaf[i].yRot = 2.0F * ((float) i + 1.0F);
            this.leaf[i].xRot = 0.0F;
        }
    }
}

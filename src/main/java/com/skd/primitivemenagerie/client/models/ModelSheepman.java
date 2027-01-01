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
import com.skd.primitivemenagerie.entity.passive.Sheepman;

/**
 * Sheepman model, mirroring the original {@code ModelSheepman}. The original built two variants
 * (wool and sheared) with a constructor argument; both live in this single layer in 1.21.
 *
 * <p>TODO(entity-phase): the renderer (and the wool overlay layer) must toggle the {@code *Wool} and
 * {@code FoldedArms} parts against the regular body depending on the entity's sheared/child state;
 * the arms are only shown when sheared. The original also used the render scale factor (0.0625F) for
 * the head pitch rotation, kept here.</p>
 *
 * @author Daveyx0
 */
public class ModelSheepman extends EntityModel<LivingEntityRenderState> {

    /** True when this instance is the wool overlay (original {@code ModelSheepman(1)}). */
    private boolean woolVariant;

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart headWool;
    private final ModelPart body;
    private final ModelPart legLeft;
    private final ModelPart legRight;
    private final ModelPart armLeft;
    private final ModelPart armRight;
    private final ModelPart bodyWool;
    private final ModelPart legLeftWool;
    private final ModelPart legRightWool;
    private final ModelPart foldedArms;

    public ModelSheepman(ModelPart root) {
        super(root);
        this.root = root;
        this.head = root.getChild("Head");
        this.headWool = root.getChild("HeadWool");
        this.body = root.getChild("Body");
        this.legLeft = root.getChild("LegLeft");
        this.legRight = root.getChild("LegRight");
        this.armLeft = root.getChild("ArmLeft");
        this.armRight = root.getChild("ArmRight");
        this.bodyWool = root.getChild("BodyWool");
        this.legLeftWool = root.getChild("LegLeftWool");
        this.legRightWool = root.getChild("LegRightWool");
        this.foldedArms = root.getChild("FoldedArms");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition Head = root.addOrReplaceChild("Head", CubeListBuilder.create()
                .texOffs(74, 14).addBox(-3.0F, -6.0F, -5.0F, 6.0F, 6.0F, 7.0F)
                .texOffs(18, 38).addBox(-2.0F, -3.5F, -8.0F, 4.0F, 3.0F, 4.0F)
                .texOffs(108, 43).addBox(2.25F, -7.0F, -1.25F, 3.0F, 3.0F, 3.0F)
                .texOffs(34, 44).addBox(3.75F, -6.75F, 1.5F, 2.0F, 3.0F, 3.0F)
                .texOffs(120, 43).addBox(4.0F, -4.25F, 2.0F, 2.0F, 3.0F, 2.0F)
                .texOffs(82, 44).addBox(4.25F, -2.0F, -0.25F, 2.0F, 2.0F, 3.0F)
                .texOffs(120, 48).addBox(4.5F, -2.5F, -2.0F, 2.0F, 2.0F, 2.0F)
                .texOffs(50, 49).addBox(4.75F, -3.75F, -2.5F, 1.0F, 2.0F, 1.0F)
                .texOffs(44, 49).addBox(2.25F, -5.0F, -4.5F, 1.0F, 1.0F, 2.0F)
                .texOffs(108, 43).addBox(-5.25F, -7.0F, -1.25F, 3.0F, 3.0F, 3.0F)
                .texOffs(34, 44).addBox(-5.75F, -6.75F, 1.5F, 2.0F, 3.0F, 3.0F)
                .texOffs(120, 43).addBox(-6.0F, -4.25F, 2.0F, 2.0F, 3.0F, 2.0F)
                .texOffs(82, 44).addBox(-6.25F, -2.0F, -0.25F, 2.0F, 2.0F, 3.0F)
                .texOffs(120, 48).addBox(-6.5F, -2.5F, -2.0F, 2.0F, 2.0F, 2.0F)
                .texOffs(50, 49).addBox(-5.75F, -3.75F, -2.5F, 1.0F, 2.0F, 1.0F)
                .texOffs(44, 49).addBox(-3.25F, -5.0F, -4.5F, 1.0F, 1.0F, 2.0F),
                PartPose.offset(0.0F, 2.0F, 0.0F));
        Head.addOrReplaceChild("earL", CubeListBuilder.create()
                .texOffs(12, 49).addBox(0.0F, -0.5F, -1.0F, 3.0F, 1.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, -3.75F, -2.0F, 0.0F, 0.0F, 0.35F));
        Head.addOrReplaceChild("earR", CubeListBuilder.create()
                .texOffs(12, 49).addBox(-3.0F, -0.5F, -1.0F, 3.0F, 1.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, -3.75F, -2.0F, 0.0F, 0.0F, -0.35F));
        root.addOrReplaceChild("HeadWool", CubeListBuilder.create()
                .texOffs(0, 29).addBox(-3.5F, -7.5F, -3.5F, 7.0F, 3.0F, 6.0F)
                .texOffs(0, 38).addBox(-3.5F, -4.5F, 0.6F, 7.0F, 5.0F, 2.0F)
                .texOffs(64, 44).addBox(-2.5F, -8.25F, -2.5F, 5.0F, 1.0F, 4.0F)
                .texOffs(22, 49).addBox(-2.0F, -7.0F, -4.5F, 4.0F, 2.0F, 1.0F)
                .texOffs(0, 45).addBox(-2.5F, -6.0F, 2.0F, 5.0F, 4.0F, 1.0F),
                PartPose.offset(0.0F, 2.0F, 0.0F));
        root.addOrReplaceChild("Body", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-4.0F, 0.0F, -2.5F, 8.0F, 12.0F, 5.0F)
                .texOffs(74, 0).addBox(-4.5F, 0.5F, -3.0F, 9.0F, 8.0F, 6.0F)
                .texOffs(98, 36).addBox(-4.5F, 8.5F, -3.0F, 9.0F, 1.0F, 6.0F)
                .texOffs(68, 37).addBox(-2.95F, -0.75F, -3.7F, 6.0F, 1.0F, 6.0F)
                .texOffs(22, 45).addBox(-1.0F, 0.0F, -4.75F, 2.0F, 2.0F, 2.0F),
                PartPose.offset(0.0F, 2.0F, 0.0F));
        root.addOrReplaceChild("BodyWool", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5.0F, 2.9F, -4.0F, 10.0F, 9.0F, 8.0F)
                .texOffs(0, 17).addBox(-5.5F, -1.25F, -3.6F, 11.0F, 5.0F, 7.0F)
                .texOffs(100, 14).addBox(-3.5F, 7.0F, -4.5F, 4.0F, 3.0F, 9.0F)
                .texOffs(36, 17).addBox(1.1F, 4.5F, -4.5F, 3.0F, 3.0F, 9.0F)
                .texOffs(40, 37).addBox(-5.55F, 5.4F, -2.0F, 11.0F, 4.0F, 3.0F),
                PartPose.offset(0.0F, 2.0F, 0.0F));
        root.addOrReplaceChild("LegLeft", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F)
                .texOffs(92, 43).addBox(-2.0F, 10.0F, -2.5F, 4.0F, 2.0F, 4.0F),
                PartPose.offset(2.0F, 12.0F, 0.0F));
        root.addOrReplaceChild("ArmLeft", CubeListBuilder.create()
                .texOffs(62, 0).addBox(0.0F, 0.0F, -1.5F, 3.0F, 12.0F, 3.0F),
                PartPose.offset(4.0F, 2.0F, 0.0F));
        root.addOrReplaceChild("LegLeftWool", CubeListBuilder.create()
                .texOffs(100, 26).addBox(2.05F, -0.25F, -2.55F, 4.0F, 5.0F, 5.0F),
                PartPose.offset(-2.0F, 12.0F, 0.0F));
        root.addOrReplaceChild("LegRight", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F)
                .texOffs(92, 43).addBox(-2.0F, 10.0F, -2.5F, 4.0F, 2.0F, 4.0F),
                PartPose.offset(-2.0F, 12.0F, 0.0F));
        root.addOrReplaceChild("ArmRight", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-3.0F, 0.0F, -1.5F, 3.0F, 12.0F, 3.0F),
                PartPose.offset(-4.0F, 2.0F, 0.0F));
        root.addOrReplaceChild("LegRightWool", CubeListBuilder.create()
                .texOffs(100, 26).addBox(-2.05F, -0.25F, -2.55F, 4.0F, 5.0F, 5.0F),
                PartPose.offset(-2.0F, 12.0F, 0.0F));
        root.addOrReplaceChild("FoldedArms", CubeListBuilder.create()
                .texOffs(60, 27).addBox(-7.0F, -0.5F, -7.5F, 14.0F, 5.0F, 5.0F)
                .texOffs(26, 29).addBox(4.0F, -0.5F, -2.5F, 3.0F, 5.0F, 4.0F)
                .texOffs(26, 29).addBox(-7.0F, -0.5F, -2.5F, 3.0F, 5.0F, 4.0F)
                .texOffs(12, 45).addBox(-5.5F, 0.25F, -8.0F, 4.0F, 3.0F, 1.0F)
                .texOffs(12, 45).addBox(1.0F, 1.0F, -8.0F, 4.0F, 3.0F, 1.0F)
                .texOffs(44, 44).addBox(-3.0F, -1.0F, -7.0F, 6.0F, 1.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.5235988F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }


    /**
     * Selects the skin variant (original {@code ModelSheepman(0)}) or the wool overlay variant
     * (original {@code ModelSheepman(1)}).
     */
    public void setWoolVariant(boolean wool) {
        this.woolVariant = wool;

        this.foldedArms.visible = wool;
        this.headWool.visible = wool;
        this.bodyWool.visible = wool;
        this.legLeftWool.visible = wool;
        this.legRightWool.visible = wool;

        this.head.visible = !wool;
        this.body.visible = !wool;
        this.legLeft.visible = !wool;
        this.legRight.visible = !wool;
        this.armLeft.visible = !wool;
        this.armRight.visible = !wool;
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;
        Sheepman entity = (Sheepman) PMRenderStateData.get(state);

        this.head.yRot = netHeadYaw * ((float) Math.PI / 180.0F);
        this.head.xRot = headPitch * ((float) Math.PI / 180.0F);
        this.headWool.yRot = this.head.yRot;
        this.headWool.xRot = this.head.xRot;

        this.legRight.xRot = Mth.cos(limbSwing * 0.6662F * 2.0F + 0.0F) * 0.6F * limbSwingAmount;
        this.legLeft.xRot = -Mth.cos(limbSwing * 0.6662F * 2.0F + 0.0F) * 0.6F * limbSwingAmount;
        this.legRightWool.xRot = this.legRight.xRot;
        this.legLeftWool.xRot = this.legLeft.xRot;

        this.armRight.xRot = -Mth.cos(limbSwing * 0.6662F * 2.0F + 0.0F) * 0.6F * limbSwingAmount;
        this.armLeft.xRot = Mth.cos(limbSwing * 0.6662F * 2.0F + 0.0F) * 0.6F * limbSwingAmount;

        // The skin variant only shows the arms while the sheepman is sheared.
        if (!this.woolVariant) {
            this.armLeft.visible = entity.getSheared();
            this.armRight.visible = entity.getSheared();
        }
    }
}

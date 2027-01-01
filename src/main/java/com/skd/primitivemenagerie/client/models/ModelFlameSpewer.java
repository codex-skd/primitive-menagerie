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
import com.skd.primitivemenagerie.entity.monster.FlameSpewer;

/**
 * Flame spewer model, mirroring the original {@code ModelFlameSpewer}. Only the regular (non-lava)
 * variant is represented here; the lava skin is a separate render layer with different UVs.
 *
 * @author Daveyx0
 */
public class ModelFlameSpewer extends EntityModel<LivingEntityRenderState> {

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart mouth;
    private final ModelPart[] tentacles = new ModelPart[8];
    private final float[] offset = new float[8];

    public ModelFlameSpewer(ModelPart root) {
        super(root);
        this.root = root;
        this.body = root.getChild("body");
        this.mouth = root.getChild("mouth");
        for (int i = 0; i < this.tentacles.length; i++) {
            this.tentacles[i] = root.getChild("tentacle" + i);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, -8.0F, -7.0F, 14.0F, 8.0F, 14.0F)
                .texOffs(56, 0).addBox(-6.0F, -12.0F, -6.0F, 12.0F, 4.0F, 12.0F)
                .texOffs(32, 22).addBox(-5.0F, -16.0F, -5.0F, 10.0F, 4.0F, 2.0F)
                .texOffs(32, 22).addBox(-5.0F, -16.0F, 3.0F, 10.0F, 4.0F, 2.0F)
                .texOffs(104, 11).addBox(-5.0F, -16.0F, -3.0F, 2.0F, 4.0F, 6.0F)
                .texOffs(104, 11).addBox(3.0F, -16.0F, -3.0F, 2.0F, 4.0F, 6.0F)
                .texOffs(84, 21).addBox(-3.0F, -14.5F, -3.0F, 6.0F, 3.0F, 6.0F)
                .texOffs(44, 29).addBox(-7.5F, -9.0F, -7.5F, 5.0F, 2.0F, 3.0F)
                .texOffs(44, 29).addBox(2.5F, -9.0F, -7.5F, 5.0F, 2.0F, 3.0F),
                PartPose.offset(0.0F, 21.0F, 0.0F));
        root.addOrReplaceChild("mouth", CubeListBuilder.create()
                .texOffs(0, 22).addBox(-2.5F, -6.0F, -10.0F, 5.0F, 5.0F, 4.0F)
                .texOffs(18, 22).addBox(-3.0F, -6.5F, -11.0F, 6.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.1570796F, 0.0F, 0.0F));
        for (int i = 0; i < 8; i++) {
            PartDefinition tentacle = root.addOrReplaceChild("tentacle" + i, CubeListBuilder.create()
                    .texOffs(56, 16).addBox(-2.5F, 0.0F, -12.0F, 5.0F, 4.0F, 9.0F),
                    PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, 0.4537856F, (float) Math.toRadians(22.5 + 45 * i), 0.0F));
            PartDefinition mid = tentacle.addOrReplaceChild("mid", CubeListBuilder.create()
                    .texOffs(104, 0).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 3.0F, 8.0F),
                    PartPose.offsetAndRotation(0.0F, 0.5F, -12.0F, 0.13F, 0.0F, 0.0F));
            PartDefinition tip = mid.addOrReplaceChild("tip", CubeListBuilder.create()
                    .texOffs(108, 21).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 2.0F, 7.0F),
                    PartPose.offsetAndRotation(0.0F, 0.5F, -8.0F, -0.75F, 0.0F, 0.0F));
            tip.addOrReplaceChild("end", CubeListBuilder.create()
                    .texOffs(32, 28).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 2.0F, 4.0F),
                    PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, -0.75F, 0.0F, 0.0F));
        }
        return LayerDefinition.create(mesh, 128, 64);
    }

    /**
     * Lava-skin variant of the layer, mirroring the original {@code ModelFlameSpewer(32, 512, true,
     * true)}: same geometry with the lava texture offsets ({@code 32x512}, mouth {@code 16,0},
     * tentacles {@code 0,16}).
     */
    public static LayerDefinition createLavaLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.0F, -8.0F, -7.0F, 14.0F, 8.0F, 14.0F)
                .texOffs(5, 32).addBox(-6.0F, -12.0F, -6.0F, 12.0F, 4.0F, 12.0F)
                .texOffs(10, 64).addBox(-5.0F, -16.0F, -5.0F, 10.0F, 4.0F, 2.0F)
                .texOffs(10, 64).addBox(-5.0F, -16.0F, 3.0F, 10.0F, 4.0F, 2.0F)
                .texOffs(15, 96).addBox(-5.0F, -16.0F, -3.0F, 2.0F, 4.0F, 6.0F)
                .texOffs(15, 96).addBox(3.0F, -16.0F, -3.0F, 2.0F, 4.0F, 6.0F)
                .texOffs(4, 128).addBox(-3.0F, -14.5F, -3.0F, 6.0F, 3.0F, 6.0F)
                .texOffs(9, 160).addBox(-7.5F, -9.0F, -7.5F, 5.0F, 2.0F, 3.0F)
                .texOffs(9, 160).addBox(2.5F, -9.0F, -7.5F, 5.0F, 2.0F, 3.0F),
                PartPose.offset(0.0F, 21.0F, 0.0F));
        root.addOrReplaceChild("mouth", CubeListBuilder.create()
                .texOffs(14, 192).addBox(-2.5F, -6.0F, -10.0F, 5.0F, 5.0F, 4.0F)
                .texOffs(3, 224).addBox(-3.0F, -6.5F, -11.0F, 6.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.1570796F, 0.0F, 0.0F));
        for (int i = 0; i < 8; i++) {
            PartDefinition tentacle = root.addOrReplaceChild("tentacle" + i, CubeListBuilder.create()
                    .texOffs(8, 256).addBox(-2.5F, 0.0F, -12.0F, 5.0F, 4.0F, 9.0F),
                    PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, 0.4537856F, (float) Math.toRadians(22.5 + 45 * i), 0.0F));
            PartDefinition mid = tentacle.addOrReplaceChild("mid", CubeListBuilder.create()
                    .texOffs(13, 288).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 3.0F, 8.0F),
                    PartPose.offsetAndRotation(0.0F, 0.5F, -12.0F, 0.13F, 0.0F, 0.0F));
            PartDefinition tip = mid.addOrReplaceChild("tip", CubeListBuilder.create()
                    .texOffs(2, 320).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 2.0F, 7.0F),
                    PartPose.offsetAndRotation(0.0F, 0.5F, -8.0F, -0.75F, 0.0F, 0.0F));
            tip.addOrReplaceChild("end", CubeListBuilder.create()
                    .texOffs(7, 352).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 2.0F, 4.0F),
                    PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, -0.75F, 0.0F, 0.0F));
        }
        return LayerDefinition.create(mesh, 32, 512);
    }


    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;
        FlameSpewer entity = (FlameSpewer) PMRenderStateData.get(state);

        this.body.yRot = netHeadYaw / (180F / (float) Math.PI);
        this.mouth.yRot = this.body.yRot;

        // The original render() scaled the body by the attack signal and the mouth with a subtle bob.
        float f = 1.0F + entity.getAttackSignal();
        this.body.y = 21.0F + (-f + 0.9F) * 16.0F;
        this.body.xScale = this.body.yScale = this.body.zScale = f;

        float e = Mth.sin((float) entity.tickCount * 0.5F) * 0.03F + 1.0F;
        this.mouth.y = 21.0F + (-0.1F) * 16.0F;
        this.mouth.xScale = this.mouth.yScale = this.mouth.zScale = e;

        boolean inDanger = entity.isInDanger();
        for (int i = 0; i < this.tentacles.length; i++) {
            if (this.offset[i] == 0.0F) {
                this.offset[i] = (entity.getRandom().nextFloat() - entity.getRandom().nextFloat()) + 0.01F;
            }

            if (inDanger) {
                idleTentacle(this.tentacles[i], entity.tickCount * 0.75F + this.offset[i], 10F);
            } else {
                idleTentacle(this.tentacles[i], entity.tickCount * 0.15F + this.offset[i], 4F);
            }
        }
    }

    private static void idleTentacle(ModelPart model, float e, float f) {
        model.xRot = Mth.sin(e) * f * 0.017453292F;
    }
}

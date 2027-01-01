// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to NeoForge 1.21.1).
package com.skd.primitivemenagerie.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.layer.LayerHeldItemCustom;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.monster.SkeletonWarrior;

import net.minecraft.client.model.SkeletonModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;

/**
 * Skeleton Warrior renderer, ported from {@code RenderSkeletonWarrior}. Uses the custom skeleton
 * warrior mesh, the vanilla armour layers and the mod texture. The spawned leather helmet is kept
 * equipped but not drawn.
 *
 * @author Daveyx0
 */
public class RenderSkeletonWarrior extends HumanoidMobRenderer<SkeletonWarrior, SkeletonModel<SkeletonWarrior>> {

    private static final ResourceLocation SKELETON_WARRIOR_TEXTURE =
            PMReference.id("textures/entity/skeletonwarrior/skeletonwarrior.png");

    public RenderSkeletonWarrior(EntityRendererProvider.Context context) {
        super(context, new SkeletonModel<>(context.bakeLayer(PMModelLayers.SKELETON_WARRIOR)), 0.5F);
        this.addLayer(new SkeletonArmorLayer(this,
                new SkeletonModel<>(context.bakeLayer(ModelLayers.SKELETON_INNER_ARMOR)),
                new SkeletonModel<>(context.bakeLayer(ModelLayers.SKELETON_OUTER_ARMOR)),
                context));
        this.addLayer(new LayerHeldItemCustom<>(this));
    }

    @Override
    public ResourceLocation getTextureLocation(SkeletonWarrior entity) {
        return SKELETON_WARRIOR_TEXTURE;
    }

    @Override
    protected boolean isShaking(SkeletonWarrior entity) {
        return entity.isShaking();
    }

    private static class SkeletonArmorLayer extends HumanoidArmorLayer<SkeletonWarrior,
            SkeletonModel<SkeletonWarrior>, SkeletonModel<SkeletonWarrior>> {

        private boolean hideHelmet;

        SkeletonArmorLayer(RenderSkeletonWarrior renderer, SkeletonModel<SkeletonWarrior> innerModel,
                SkeletonModel<SkeletonWarrior> outerModel, EntityRendererProvider.Context context) {
            super(renderer, innerModel, outerModel, context.getModelManager());
        }

        @Override
        public void render(PoseStack pose, MultiBufferSource buffer, int packedLight, SkeletonWarrior entity,
                float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw,
                float headPitch) {
            this.hideHelmet = entity.getItemBySlot(EquipmentSlot.HEAD).is(Items.LEATHER_HELMET);
            super.render(pose, buffer, packedLight, entity, limbSwing, limbSwingAmount, partialTick, ageInTicks,
                    netHeadYaw, headPitch);
        }

        @Override
        protected void setPartVisibility(SkeletonModel<SkeletonWarrior> model, EquipmentSlot slot) {
            super.setPartVisibility(model, slot);

            if (slot == EquipmentSlot.HEAD && this.hideHelmet) {
                model.setAllVisible(false);
            }
        }
    }
}

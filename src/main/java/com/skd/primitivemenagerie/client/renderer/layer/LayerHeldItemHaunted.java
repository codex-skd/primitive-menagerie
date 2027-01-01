// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import com.skd.primitivemenagerie.client.models.ModelEmpty;
import com.skd.primitivemenagerie.client.renderer.PMRenderStateData;
import com.skd.primitivemenagerie.entity.monster.HauntedTool;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/**
 * Renders the tool floating in front of the Haunted Tool, ported from {@code LayerHeldItemHaunted}.
 *
 * @author Daveyx0
 */
public class LayerHeldItemHaunted extends RenderLayer<LivingEntityRenderState, ModelEmpty> {

    public LayerHeldItemHaunted(RenderLayerParent<LivingEntityRenderState, ModelEmpty> parent) {
        super(parent);
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector collector, int packedLight, LivingEntityRenderState state,
            float yRot, float xRot) {
        HauntedTool entity = (HauntedTool) PMRenderStateData.get(state);
        ItemStack stack = entity.getMainHandItem();

        if (stack.isEmpty()) {
            return;
        }

        float partialTick = net.minecraft.util.Mth.frac(state.ageInTicks);
        float f1 = entity.floatinge + (entity.floatingb - entity.floatinge) * partialTick;
        float f2 = entity.floatingd + (entity.floatingc - entity.floatingd) * partialTick;
        float f3 = (Mth.sin(f1) + 0.5F) * f2 * 1.5F;
        float offsetY = f3 + 0.5F;

        pose.pushPose();
        pose.translate(0.0F, 0.0F, -0.75F);
        pose.translate(0.0F, offsetY - 1.0F, 0.0F);
        pose.mulPose(Axis.XP.rotationDegrees(180.0F));
        pose.mulPose(Axis.XP.rotationDegrees(45.0F));

        if (stack.getItem() instanceof BlockItem) {
            pose.translate(0.0F, 0.0625F, -0.25F);
            pose.scale(0.375F, -0.375F, 0.375F);
        } else {
            pose.translate(0.0F, -1.35F, 0.0F);
            pose.scale(0.7F, 0.7F, 0.7F);
        }

        ItemStackRenderState renderState = new ItemStackRenderState();
        Minecraft.getInstance().getItemModelResolver().updateForLiving(renderState, stack,
                ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, entity);
        renderState.submit(pose, collector, packedLight, OverlayTexture.NO_OVERLAY, 0);
        pose.popPose();
    }
}

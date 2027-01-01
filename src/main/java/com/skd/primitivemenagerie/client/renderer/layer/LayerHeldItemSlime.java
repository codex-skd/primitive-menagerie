// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import com.skd.primitivemenagerie.client.models.ModelTreasureSlime;
import com.skd.primitivemenagerie.client.renderer.PMRenderStateData;
import com.skd.primitivemenagerie.entity.monster.TreasureSlime;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/**
 * Renders the item held by the Treasure Slime, ported from {@code LayerHeldItemSlime}. The original
 * had a separate branch for "full 3D" items; in 26.3 that concept is gone, so tools and blocks are
 * distinguished only by the block branch.
 *
 * @author Daveyx0
 */
public class LayerHeldItemSlime extends RenderLayer<LivingEntityRenderState, ModelTreasureSlime> {

    public LayerHeldItemSlime(RenderLayerParent<LivingEntityRenderState, ModelTreasureSlime> parent) {
        super(parent);
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector collector, int packedLight, LivingEntityRenderState state,
            float yRot, float xRot) {
        TreasureSlime entity = (TreasureSlime) PMRenderStateData.get(state);
        ItemStack stack = entity.getMainHandItem();

        if (stack.isEmpty()) {
            return;
        }

        pose.pushPose();
        pose.mulPose(Axis.XP.rotationDegrees(180.0F));

        if (stack.getItem() instanceof BlockItem) {
            pose.translate(0.0F, -1.15F, 0.0F);
            pose.scale(0.525F, -0.525F, 0.525F);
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

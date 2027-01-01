// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.ModelFlameSpewer;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.PMRenderStateData;
import com.skd.primitivemenagerie.entity.monster.FlameSpewer;

import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

/**
 * Lava skin layer for the Flame Spewer, ported from {@code LayerLavaSkin}. The original bound a
 * dynamic texture built from the lava sprite; here the vanilla {@code lava_flow} texture is used
 * directly, with the texture scroll animation omitted ({@code TODO(verify)}).
 *
 * @author Daveyx0
 */
public class LayerLavaSkin extends RenderLayer<LivingEntityRenderState, ModelFlameSpewer> {

    private static final Identifier LAVA_TEXTURE =
            Identifier.withDefaultNamespace("textures/block/lava_flow.png");

    private final ModelFlameSpewer lavaModel;

    public LayerLavaSkin(RenderLayerParent<LivingEntityRenderState, ModelFlameSpewer> parent, EntityModelSet modelSet) {
        super(parent);
        this.lavaModel = new ModelFlameSpewer(modelSet.bakeLayer(PMModelLayers.FLAME_SPEWER_LAVA));
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector collector, int packedLight, LivingEntityRenderState state,
            float yRot, float xRot) {
        FlameSpewer entity = (FlameSpewer) PMRenderStateData.get(state);
        float alpha = Math.clamp((10.0F - entity.getAttackTime()) / 10.0F, 0.0F, 1.0F);

        if (alpha <= 0.0F) {
            return;
        }

        int tint = ((int) (alpha * 255.0F) << 24) | 0xFFFFFF;
        this.lavaModel.setupAnim(state);
        collector.order(1).submitModel(this.lavaModel, state, pose, RenderTypes.entityTranslucent(LAVA_TEXTURE),
                packedLight, LivingEntityRenderer.getOverlayCoords(state, 0.0F), tint, null, state.outlineColor, null);
    }
}

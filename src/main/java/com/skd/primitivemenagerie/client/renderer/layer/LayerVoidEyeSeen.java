// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.ModelVoidEye;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.core.PMReference;

import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

/**
 * "Seen" overlay layer for the Void Eye, ported from {@code LayerVoidEyeSeen}. Only the eye shell is
 * drawn, with an additive glow, matching the original {@code ModelVoidEye(false)}.
 *
 * @author Daveyx0
 */
public class LayerVoidEyeSeen extends RenderLayer<LivingEntityRenderState, ModelVoidEye> {

    private static final Identifier SEEN_TEXTURE = PMReference.id("textures/entity/voideye/voideye_seen.png");

    private final ModelVoidEye model;

    public LayerVoidEyeSeen(RenderLayerParent<LivingEntityRenderState, ModelVoidEye> parent, EntityModelSet modelSet) {
        super(parent);
        this.model = new ModelVoidEye(modelSet.bakeLayer(PMModelLayers.VOID_EYE));
        this.model.root().getChild("body1").visible = false;
        this.model.root().getChild("body2").visible = false;
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector collector, int packedLight, LivingEntityRenderState state,
            float yRot, float xRot) {
        this.model.setupAnim(state);
        collector.order(1).submitModel(this.model, state, pose, RenderTypes.eyes(SEEN_TEXTURE),
                packedLight, OverlayTexture.NO_OVERLAY, -1, null, state.outlineColor, null);
    }
}

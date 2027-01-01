// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.ModelMimic;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.core.PMReference;

import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

/**
 * Mimic mouth layer, ported from {@code LayerMimicMouth}. Draws the mod chest texture over the model.
 *
 * @author Daveyx0
 */
public class LayerMimicMouth extends RenderLayer<LivingEntityRenderState, ModelMimic> {

    private static final Identifier MOUTH_TEXTURE = PMReference.id("textures/entity/mimic/chest.png");

    private final ModelMimic model;

    public LayerMimicMouth(RenderLayerParent<LivingEntityRenderState, ModelMimic> parent, EntityModelSet modelSet) {
        super(parent);
        this.model = new ModelMimic(modelSet.bakeLayer(PMModelLayers.MIMIC));
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector collector, int packedLight, LivingEntityRenderState state,
            float yRot, float xRot) {
        this.model.setupAnim(state);
        collector.order(1).submitModel(this.model, state, pose, RenderTypes.entityCutout(MOUTH_TEXTURE),
                packedLight, LivingEntityRenderer.getOverlayCoords(state, 0.0F), -1, null, state.outlineColor, null);
    }
}

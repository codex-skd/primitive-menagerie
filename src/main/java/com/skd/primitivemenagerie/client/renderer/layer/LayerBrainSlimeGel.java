// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.ModelBrainSlime;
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
 * Translucent gel shell layer for the Brain Slime, ported from {@code LayerBrainSlimeGel}.
 *
 * @author Daveyx0
 */
public class LayerBrainSlimeGel extends RenderLayer<LivingEntityRenderState, ModelBrainSlime> {

    private static final Identifier SLIME_TEXTURES = PMReference.id("textures/entity/brainslime/slime_brain.png");

    private final ModelBrainSlime model;

    public LayerBrainSlimeGel(RenderLayerParent<LivingEntityRenderState, ModelBrainSlime> parent, EntityModelSet modelSet) {
        super(parent);
        this.model = new ModelBrainSlime(modelSet.bakeLayer(PMModelLayers.BRAIN_SLIME));
        this.model.root().getChild("cube").visible = true;
        this.model.root().getChild("inner_cube").visible = false;
        this.model.root().getChild("right_eye").visible = false;
        this.model.root().getChild("left_eye").visible = false;
        this.model.root().getChild("mouth").visible = false;
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector collector, int packedLight, LivingEntityRenderState state,
            float yRot, float xRot) {
        if (state.isInvisible) {
            return;
        }

        this.model.setupAnim(state);
        collector.order(1).submitModel(this.model, state, pose, RenderTypes.entityTranslucent(SLIME_TEXTURES),
                packedLight, LivingEntityRenderer.getOverlayCoords(state, 0.0F), -1, null, state.outlineColor, null);
    }
}

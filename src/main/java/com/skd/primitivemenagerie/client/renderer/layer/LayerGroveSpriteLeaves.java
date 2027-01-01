// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.ModelGroveSprite;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.PMRenderStateData;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.passive.GroveSprite;

import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

/**
 * Grove Sprite leaves layer, ported from {@code LayerGroveSpriteLeaves}. Draws the leaves variant of
 * the model tinted with the entity's leaf color.
 *
 * @author Daveyx0
 */
public class LayerGroveSpriteLeaves extends RenderLayer<LivingEntityRenderState, ModelGroveSprite> {

    private static final Identifier GROVELEAF_TEXTURES = PMReference.id("textures/entity/grovesprite/groveleaf.png");
    private static final Identifier GROVELEAF_CINDER_TEXTURES = PMReference.id("textures/entity/grovesprite/cinderleaf.png");

    private final ModelGroveSprite model;

    public LayerGroveSpriteLeaves(RenderLayerParent<LivingEntityRenderState, ModelGroveSprite> parent, EntityModelSet modelSet) {
        super(parent);
        this.model = new ModelGroveSprite(modelSet.bakeLayer(PMModelLayers.GROVE_SPRITE));
        this.model.setVariant(true);
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector collector, int packedLight, LivingEntityRenderState state,
            float yRot, float xRot) {
        GroveSprite entity = (GroveSprite) PMRenderStateData.get(state);
        float[] rgb = entity.getLeavesRGB();
        Identifier texture = entity.isCinderSprite() ? GROVELEAF_CINDER_TEXTURES : GROVELEAF_TEXTURES;
        int tint = 0xFF000000 | ((int) rgb[0] << 16) | ((int) rgb[1] << 8) | (int) rgb[2];

        this.model.setupAnim(state);
        collector.order(1).submitModel(this.model, state, pose, RenderTypes.entityCutout(texture),
                packedLight, LivingEntityRenderer.getOverlayCoords(state, 0.0F), tint, null, state.outlineColor, null);
    }
}

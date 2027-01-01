// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.ModelTreasureSlime;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.PMRenderStateData;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.monster.TreasureSlime;

import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

/**
 * Coloured gel shell layer for the Treasure Slime, ported from {@code LayerTreasureSlimeGel}. The
 * shell is tinted with the slime's item-derived RGB colour (the original also had a rainbow dye and
 * an enchantment glint, which are not ported — {@code TODO(verify)}).
 *
 * @author Daveyx0
 */
public class LayerTreasureSlimeGel extends RenderLayer<LivingEntityRenderState, ModelTreasureSlime> {

    private static final Identifier SLIME_TEXTURES = PMReference.id("textures/entity/treasureslime/slime_treasure.png");

    private final ModelTreasureSlime model;

    public LayerTreasureSlimeGel(RenderLayerParent<LivingEntityRenderState, ModelTreasureSlime> parent, EntityModelSet modelSet) {
        super(parent);
        this.model = new ModelTreasureSlime(modelSet.bakeLayer(PMModelLayers.TREASURE_SLIME));
        this.model.root().getChild("cube").visible = true;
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

        TreasureSlime entity = (TreasureSlime) PMRenderStateData.get(state);
        float[] rgb = entity.getSkinRGB();
        int tint = 0xFF000000 | ((int) rgb[0] << 16) | ((int) rgb[1] << 8) | (int) rgb[2];
        this.model.setupAnim(state);
        collector.order(1).submitModel(this.model, state, pose, RenderTypes.entityTranslucent(SLIME_TEXTURES),
                packedLight, LivingEntityRenderer.getOverlayCoords(state, 0.0F), tint, null, state.outlineColor, null);
    }
}

// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.ModelSheepman;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.PMRenderStateData;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.passive.Sheepman;

import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;

/**
 * Sheepman wool layer, ported from {@code LayerSheepmanWool}. Draws the wool overlay tinted with the
 * sheepman's fleece color (or a rainbow cycle for a sheepman named {@code jeb_}).
 *
 * @author Daveyx0
 */
public class LayerSheepmanWool extends RenderLayer<LivingEntityRenderState, ModelSheepman> {

    private static final Identifier TEXTURE = PMReference.id("textures/entity/villager/sheepman.png");

    private final ModelSheepman model;

    public LayerSheepmanWool(RenderLayerParent<LivingEntityRenderState, ModelSheepman> parent, EntityModelSet modelSet) {
        super(parent);
        this.model = new ModelSheepman(modelSet.bakeLayer(PMModelLayers.SHEEPMAN));
        this.model.setWoolVariant(true);
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector collector, int packedLight, LivingEntityRenderState state,
            float yRot, float xRot) {
        Sheepman entity = (Sheepman) PMRenderStateData.get(state);

        if (entity.getSheared() || state.isInvisible) {
            return;
        }

        float partialTick = net.minecraft.util.Mth.frac(state.ageInTicks);
        float r;
        float g;
        float b;

        if (entity.hasCustomName() && "jeb_".equals(entity.getCustomName().getString())) {
            int i = entity.tickCount / 25 + entity.getId();
            int j = DyeColor.values().length;
            int k = i % j;
            int l = (i + 1) % j;
            float f = ((float) (entity.tickCount % 25) + partialTick) / 25.0F;
            int c1 = DyeColor.byId(k).getTextureDiffuseColor();
            int c2 = DyeColor.byId(l).getTextureDiffuseColor();
            r = (((c1 >> 16) & 255) * (1.0F - f) + ((c2 >> 16) & 255) * f) / 255.0F;
            g = (((c1 >> 8) & 255) * (1.0F - f) + ((c2 >> 8) & 255) * f) / 255.0F;
            b = ((c1 & 255) * (1.0F - f) + (c2 & 255) * f) / 255.0F;
        } else {
            int color = entity.getFleeceColor().getTextureDiffuseColor();
            r = ((color >> 16) & 255) / 255.0F;
            g = ((color >> 8) & 255) / 255.0F;
            b = (color & 255) / 255.0F;
        }

        int tint = 0xFF000000 | ((int) (r * 255.0F) << 16) | ((int) (g * 255.0F) << 8) | (int) (b * 255.0F);
        this.model.setupAnim(state);
        collector.order(1).submitModel(this.model, state, pose, RenderTypes.entityCutout(TEXTURE),
                packedLight, LivingEntityRenderer.getOverlayCoords(state, 0.0F), tint, null, state.outlineColor, null);
    }
}

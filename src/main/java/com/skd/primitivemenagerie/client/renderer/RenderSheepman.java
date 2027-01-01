// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.ModelSheepman;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.layer.LayerSheepmanWool;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.passive.Sheepman;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

/**
 * Sheepman renderer, ported from {@code RenderSheepman}. Uses the skin model as its base and a wool
 * overlay layer.
 *
 * @author Daveyx0
 */
public class RenderSheepman extends MobRenderer<Sheepman, LivingEntityRenderState, ModelSheepman> {

    private static final Identifier SHEEPMAN_TEXTURE = PMReference.id("textures/entity/villager/sheepman.png");

    public RenderSheepman(EntityRendererProvider.Context context) {
        super(context, new ModelSheepman(context.bakeLayer(PMModelLayers.SHEEPMAN)), 0.5F);
        this.model.setWoolVariant(false);
        this.addLayer(new LayerSheepmanWool(this, context.getModelSet()));
    }

    @Override
    public void extractRenderState(Sheepman entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        PMRenderStateData.set(state, entity);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return SHEEPMAN_TEXTURE;
    }

    @Override
    protected void scale(LivingEntityRenderState state, PoseStack pose) {
        float f = 0.9375F;

        if (state.isBaby) {
            f *= 0.5F;
        }

        pose.scale(f, f, f);
    }
}

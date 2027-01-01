// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.ModelLostMiner;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.layer.LayerHeldItemCustom;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.passive.LostMiner;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

/**
 * Lost Miner renderer, ported from {@code RenderLostMiner}. The model already contains the mining
 * helmet, matching the original.
 *
 * @author Daveyx0
 */
public class RenderLostMiner extends MobRenderer<LostMiner, LivingEntityRenderState, ModelLostMiner> {

    private static final Identifier LOST_MINER_TEXTURES = PMReference.id("textures/entity/villager/lostminer.png");

    public RenderLostMiner(EntityRendererProvider.Context context) {
        super(context, new ModelLostMiner(context.bakeLayer(PMModelLayers.LOST_MINER)), 0.5F);
        this.addLayer(new LayerHeldItemCustom<>(this));
    }

    @Override
    public void extractRenderState(LostMiner entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        PMRenderStateData.set(state, entity);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return LOST_MINER_TEXTURES;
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

// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.ModelTravelingMerchant;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.passive.TravelingMerchant;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

/**
 * Traveling Merchant renderer, ported from {@code RenderTravelingMerchant}.
 *
 * @author Daveyx0
 */
public class RenderTravelingMerchant extends MobRenderer<TravelingMerchant, LivingEntityRenderState, ModelTravelingMerchant> {

    private static final Identifier TRAVELINGMERCHANT_TEXTURE = PMReference.id("textures/entity/villager/travelingmerchant.png");

    public RenderTravelingMerchant(EntityRendererProvider.Context context) {
        super(context, new ModelTravelingMerchant(context.bakeLayer(PMModelLayers.TRAVELING_MERCHANT)), 0.5F);
    }

    @Override
    public void extractRenderState(TravelingMerchant entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        PMRenderStateData.set(state, entity);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TRAVELINGMERCHANT_TEXTURE;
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

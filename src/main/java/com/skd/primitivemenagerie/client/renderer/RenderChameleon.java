// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.ModelChameleon;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.passive.Chameleon;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

/**
 * Chameleon renderer, ported from {@code RenderChameleon}. Applies the entity's shifting skin color
 * as a vertex tint and halves the size of babies (`TODO(verify)` for the exact original scale).
 *
 * @author Daveyx0
 */
public class RenderChameleon extends MobRenderer<Chameleon, LivingEntityRenderState, ModelChameleon> {

    private static final Identifier CHAMELEON_TEXTURES = PMReference.id("textures/entity/chameleon/chameleon.png");

    public RenderChameleon(EntityRendererProvider.Context context) {
        super(context, new ModelChameleon(context.bakeLayer(PMModelLayers.CHAMELEON)), 0.4F);
    }

    @Override
    public void extractRenderState(Chameleon entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        PMRenderStateData.set(state, entity);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return CHAMELEON_TEXTURES;
    }

    @Override
    protected int getModelTint(LivingEntityRenderState state) {
        Chameleon entity = (Chameleon) PMRenderStateData.get(state);
        float[] rgb = entity.getSkinRGB();
        return 0xFF000000 | ((int) rgb[0] << 16) | ((int) rgb[1] << 8) | (int) rgb[2];
    }

    @Override
    protected void scale(LivingEntityRenderState state, PoseStack pose) {
        if (state.isBaby) {
            pose.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

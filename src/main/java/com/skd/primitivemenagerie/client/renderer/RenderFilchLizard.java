// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.skd.primitivemenagerie.client.models.ModelFilchLizard;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.layer.LayerHeldItemCustom;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.passive.FilchLizard;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

/**
 * Filch Lizard renderer, ported from {@code RenderFilchLizard}.
 *
 * @author Daveyx0
 */
public class RenderFilchLizard extends MobRenderer<FilchLizard, LivingEntityRenderState, ModelFilchLizard> {

    private static final Identifier FILCHLIZARD_TEXTURES = PMReference.id("textures/entity/filchlizard/filchlizard.png");

    public RenderFilchLizard(EntityRendererProvider.Context context) {
        super(context, new ModelFilchLizard(context.bakeLayer(PMModelLayers.FILCH_LIZARD)), 0.4F);
        this.addLayer(new LayerHeldItemCustom<>(this));
    }

    @Override
    public void extractRenderState(FilchLizard entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        PMRenderStateData.set(state, entity);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return FILCHLIZARD_TEXTURES;
    }
}

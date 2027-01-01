// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.skd.primitivemenagerie.client.models.ModelYeti;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.monster.Yeti;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

/**
 * Yeti renderer, ported from {@code RenderYeti}.
 *
 * @author Daveyx0
 */
public class RenderYeti extends MobRenderer<Yeti, LivingEntityRenderState, ModelYeti> {

    private static final Identifier TEXTURE = PMReference.id("textures/entity/yeti/yeti.png");

    public RenderYeti(EntityRendererProvider.Context context) {
        super(context, new ModelYeti(context.bakeLayer(PMModelLayers.YETI)), 0.5F);
    }

    @Override
    public void extractRenderState(Yeti entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        PMRenderStateData.set(state, entity);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }
}

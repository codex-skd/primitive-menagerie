// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.skd.primitivemenagerie.client.models.ModelEmpty;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.layer.LayerHeldItemHaunted;
import com.skd.primitivemenagerie.entity.monster.HauntedTool;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

/**
 * Haunted Tool renderer, ported from {@code RenderHauntedTool}. The tool itself is drawn by
 * {@link LayerHeldItemHaunted}; the model is empty and the vanilla pickaxe texture is only a
 * fake icon used by map mods.
 *
 * @author Daveyx0
 */
public class RenderHauntedTool extends MobRenderer<HauntedTool, LivingEntityRenderState, ModelEmpty> {

    private static final Identifier FAKE_TEXTURE =
            Identifier.withDefaultNamespace("textures/item/iron_pickaxe.png");

    public RenderHauntedTool(EntityRendererProvider.Context context) {
        super(context, new ModelEmpty(context.bakeLayer(PMModelLayers.EMPTY)), 0.2F);
        this.addLayer(new LayerHeldItemHaunted(this));
    }

    @Override
    public void extractRenderState(HauntedTool entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        PMRenderStateData.set(state, entity);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return FAKE_TEXTURE;
    }
}

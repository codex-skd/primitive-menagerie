// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.skd.primitivemenagerie.client.models.ModelGoblin;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.monster.Goblin;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.resources.Identifier;

/**
 * Goblin renderer, ported from {@code RenderGoblin}. Uses the mod's goblin model.
 *
 * @author Daveyx0
 */
public class RenderGoblin extends MobRenderer<Goblin, ArmedEntityRenderState, ModelGoblin> {

    private static final Identifier GOBLIN_TEXTURE = PMReference.id("textures/entity/goblin/goblin.png");

    private final ItemModelResolver itemModelResolver;

    public RenderGoblin(EntityRendererProvider.Context context) {
        super(context, new ModelGoblin(context.bakeLayer(PMModelLayers.GOBLIN)), 0.5F);
        this.itemModelResolver = context.getItemModelResolver();
        this.addLayer(new ItemInHandLayer<>(this));
    }

    @Override
    public ArmedEntityRenderState createRenderState() {
        return new ArmedEntityRenderState();
    }

    @Override
    public void extractRenderState(Goblin entity, ArmedEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        PMRenderStateData.set(state, entity);
        ArmedEntityRenderState.extractArmedEntityRenderState(entity, state, this.itemModelResolver, partialTicks);
    }

    @Override
    public Identifier getTextureLocation(ArmedEntityRenderState state) {
        return GOBLIN_TEXTURE;
    }
}

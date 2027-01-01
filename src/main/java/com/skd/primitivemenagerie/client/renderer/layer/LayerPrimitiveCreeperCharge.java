// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer.layer;

import com.skd.primitivemenagerie.client.models.ModelPrimitiveCreeper;
import com.skd.primitivemenagerie.client.renderer.PMRenderStateData;
import com.skd.primitivemenagerie.entity.monster.PrimitiveCreeper;

import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EnergySwirlLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

/**
 * Charged creeper aura layer, ported from {@code LayerPrimitiveCreeperCharge}. It bakes the vanilla
 * creeper armour mesh because the vanilla creeper_armor texture is laid out for that mesh; the part
 * names match the mod's creeper model.
 *
 * @author Daveyx0
 */
public class LayerPrimitiveCreeperCharge extends EnergySwirlLayer<LivingEntityRenderState, ModelPrimitiveCreeper> {

    private static final Identifier POWER_LOCATION =
            Identifier.withDefaultNamespace("textures/entity/creeper/creeper_armor.png");

    private final ModelPrimitiveCreeper model;

    public LayerPrimitiveCreeperCharge(RenderLayerParent<LivingEntityRenderState, ModelPrimitiveCreeper> parent,
            EntityModelSet modelSet) {
        super(parent);
        this.model = new ModelPrimitiveCreeper(modelSet.bakeLayer(ModelLayers.CREEPER_ARMOR));
    }

    @Override
    protected boolean isPowered(LivingEntityRenderState state) {
        PrimitiveCreeper creeper = (PrimitiveCreeper) PMRenderStateData.get(state);
        return creeper != null && creeper.isPowered();
    }

    @Override
    protected float xOffset(float tick) {
        return tick * 0.01F;
    }

    @Override
    protected Identifier getTextureLocation() {
        return POWER_LOCATION;
    }

    @Override
    protected ModelPrimitiveCreeper model() {
        return this.model;
    }
}

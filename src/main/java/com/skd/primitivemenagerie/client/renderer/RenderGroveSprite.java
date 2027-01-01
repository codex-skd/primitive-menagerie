// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.ModelGroveSprite;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.layer.LayerGroveSpriteLeaves;
import com.skd.primitivemenagerie.client.renderer.layer.LayerGroveSpriteStump;
import com.skd.primitivemenagerie.client.renderer.layer.LayerHeldItemCustom;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.passive.GroveSprite;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

/**
 * Grove Sprite renderer, ported from {@code RenderGroveSprite}. Uses the stump variant of the model
 * plus the held-item, leaves and stump overlay layers. The body is tinted with the log color.
 *
 * @author Daveyx0
 */
public class RenderGroveSprite extends MobRenderer<GroveSprite, LivingEntityRenderState, ModelGroveSprite> {

    private static final Identifier GROVEBASE_TEXTURES = PMReference.id("textures/entity/grovesprite/grovebase.png");
    private static final Identifier GROVEBASE_CINDER_TEXTURES = PMReference.id("textures/entity/grovesprite/grovecinder.png");

    public RenderGroveSprite(EntityRendererProvider.Context context) {
        super(context, new ModelGroveSprite(context.bakeLayer(PMModelLayers.GROVE_SPRITE)), 0.3F);
        this.model.setVariant(false);
        this.addLayer(new LayerHeldItemCustom<>(this));
        this.addLayer(new LayerGroveSpriteLeaves(this, context.getModelSet()));
        this.addLayer(new LayerGroveSpriteStump(this, context.getModelSet()));
    }

    @Override
    public void extractRenderState(GroveSprite entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        PMRenderStateData.set(state, entity);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        GroveSprite entity = (GroveSprite) PMRenderStateData.get(state);
        return entity.isCinderSprite() ? GROVEBASE_CINDER_TEXTURES : GROVEBASE_TEXTURES;
    }

    @Override
    protected int getModelTint(LivingEntityRenderState state) {
        GroveSprite entity = (GroveSprite) PMRenderStateData.get(state);
        float[] rgb = entity.getLogRGB();
        return 0xFF000000 | ((int) rgb[0] << 16) | ((int) rgb[1] << 8) | (int) rgb[2];
    }

    @Override
    protected void scale(LivingEntityRenderState state, PoseStack pose) {
        pose.translate(0.0F, 0.9F, 0.0F);
    }
}

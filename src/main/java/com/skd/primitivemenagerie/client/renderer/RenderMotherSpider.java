// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.layer.LayerPrimitiveSpiderEyes;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.monster.MotherSpider;

import net.minecraft.client.model.monster.spider.SpiderModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

/**
 * Mother spider renderer, ported from {@code RenderMotherSpider}. Uses the mod's spider family mesh
 * with the vanilla spider model animation, the mod texture and glowing eyes.
 *
 * @author Daveyx0
 */
public class RenderMotherSpider extends MobRenderer<MotherSpider, LivingEntityRenderState, SpiderModel> {

    private static final Identifier MOTHER_SPIDER_TEXTURE = PMReference.id("textures/entity/spiderfamily/motherspider.png");

    public RenderMotherSpider(EntityRendererProvider.Context context) {
        super(context, new SpiderModel(context.bakeLayer(PMModelLayers.SPIDER_FAMILY)), 0.3F);
        this.addLayer(new LayerPrimitiveSpiderEyes(this));
    }

    @Override
    public void extractRenderState(MotherSpider entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        PMRenderStateData.set(state, entity);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    protected float getFlipDegrees() {
        return 180.0F;
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return MOTHER_SPIDER_TEXTURE;
    }
}

// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.layer.LayerBabySpiderEyes;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.monster.BabySpider;

import net.minecraft.client.model.monster.spider.SpiderModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

/**
 * Baby spider renderer, ported from {@code RenderBabySpider}. The vanilla spider model animates the
 * mod's spider family mesh scaled by the growth level, and the texture switches to the adult spider
 * one at full growth.
 *
 * @author Daveyx0
 */
public class RenderBabySpider extends MobRenderer<BabySpider, LivingEntityRenderState, SpiderModel> {

    private static final Identifier BABY_SPIDER_TEXTURE = PMReference.id("textures/entity/spiderfamily/babyspider.png");
    private static final Identifier SPIDER_TEXTURE = PMReference.id("textures/entity/spiderfamily/spider.png");

    public RenderBabySpider(EntityRendererProvider.Context context) {
        super(context, new SpiderModel(context.bakeLayer(PMModelLayers.SPIDER_FAMILY)), 0.3F);
        this.addLayer(new LayerBabySpiderEyes(this));
    }

    @Override
    public void extractRenderState(BabySpider entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        PMRenderStateData.set(state, entity);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    protected void scale(LivingEntityRenderState state, PoseStack pose) {
        BabySpider spider = (BabySpider) PMRenderStateData.get(state);
        float scale = switch (Mth.clamp(spider.getGrowthLevel(), 0, 5)) {
            case 0 -> 0.5F;
            case 1 -> 0.6F;
            case 2 -> 0.7F;
            case 3 -> 0.8F;
            case 4 -> 0.9F;
            default -> 1.0F;
        };
        pose.scale(scale, scale, scale);
    }

    @Override
    protected float getFlipDegrees() {
        return 180.0F;
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        BabySpider spider = (BabySpider) PMRenderStateData.get(state);
        return spider.getGrowthLevel() >= 5 ? SPIDER_TEXTURE : BABY_SPIDER_TEXTURE;
    }
}

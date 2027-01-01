// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer.layer;

import com.skd.primitivemenagerie.core.PMReference;

import net.minecraft.client.model.monster.spider.SpiderModel;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;

/**
 * Glowing eyes layer for the primitive spiders, ported from {@code LayerPrimitiveSpiderEyes}.
 *
 * @author Daveyx0
 */
public class LayerPrimitiveSpiderEyes extends EyesLayer<LivingEntityRenderState, SpiderModel> {

    private static final RenderType SPIDER_EYES = RenderTypes.eyes(PMReference.id("textures/entity/spider_eyes.png"));

    public LayerPrimitiveSpiderEyes(RenderLayerParent<LivingEntityRenderState, SpiderModel> parent) {
        super(parent);
    }

    @Override
    public RenderType renderType() {
        return SPIDER_EYES;
    }
}

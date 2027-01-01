// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to NeoForge 1.21.1).
package com.skd.primitivemenagerie.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.ModelTreasureSlime;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.layer.LayerHeldItemSlime;
import com.skd.primitivemenagerie.client.renderer.layer.LayerTreasureSlimeGel;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.monster.TreasureSlime;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

/**
 * Treasure Slime renderer, ported from {@code RenderTreasureSlime}. The main model draws the eyes and
 * mouth; the coloured gel shell is a render layer and the held item is drawn by another layer.
 *
 * <p>Simplification: the per-item enchanted glint of the original layer is not ported
 * ({@code TODO(verify)}).</p>
 *
 * @author Daveyx0
 */
public class RenderTreasureSlime extends MobRenderer<TreasureSlime, LivingEntityRenderState, ModelTreasureSlime> {

    private static final Identifier SLIME_TEXTURES = PMReference.id("textures/entity/treasureslime/slime_treasure.png");

    public RenderTreasureSlime(EntityRendererProvider.Context context) {
        super(context, new ModelTreasureSlime(context.bakeLayer(PMModelLayers.TREASURE_SLIME)), 0.25F);
        this.getModel().root().getChild("cube").visible = false;
        this.addLayer(new LayerHeldItemSlime(this));
        this.addLayer(new LayerTreasureSlimeGel(this, context.getModelSet()));
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public void extractRenderState(TreasureSlime entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        // Stored here because the shadow radius is read before the global render state modifier runs.
        state.setRenderData(PMRenderStateData.ENTITY, entity);
    }

    @Override
    protected float getShadowRadius(LivingEntityRenderState state) {
        TreasureSlime entity = (TreasureSlime) PMRenderStateData.get(state);
        return 0.25F * (float) entity.getSize();
    }

    @Override
    protected void scale(LivingEntityRenderState state, PoseStack pose) {
        TreasureSlime entity = (TreasureSlime) PMRenderStateData.get(state);
        float partialTick = state.partialTick;
        pose.scale(0.999F, 0.999F, 0.999F);

        float size = (float) entity.getSize();
        float squish = Mth.lerp(partialTick, entity.oSquish, entity.squish) / (size * 0.5F + 1.0F);
        float inverse = 1.0F / (squish + 1.0F);
        pose.scale(inverse * size, 1.0F / inverse * size, inverse * size);
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return SLIME_TEXTURES;
    }
}

// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.skd.primitivemenagerie.client.models.ModelHarpy;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.monster.Harpy;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

/**
 * Harpy renderer, ported from {@code RenderHarpy}. The bob factor is the custom wing flap used by the
 * original model.
 *
 * @author Daveyx0
 */
public class RenderHarpy extends MobRenderer<Harpy, LivingEntityRenderState, ModelHarpy> {

    private static final Identifier HARPY_TEXTURE = PMReference.id("textures/entity/harpy/harpy.png");

    public RenderHarpy(EntityRendererProvider.Context context) {
        super(context, new ModelHarpy(context.bakeLayer(PMModelLayers.HARPY)), 0.5F);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public void extractRenderState(Harpy entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        PMRenderStateData.set(state, entity);
        // The 1.21 getBob() hook was removed; it fed the model animation age, so keep its value.
        float flap = entity.oFlap + (entity.flap - entity.oFlap) * partialTicks;
        float flapSpeed = entity.oFlapSpeed + (entity.flapSpeed - entity.oFlapSpeed) * partialTicks;
        state.ageInTicks = (Mth.sin(flap) + 1.0F) * flapSpeed;
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return HARPY_TEXTURE;
    }
}

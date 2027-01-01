// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.client.models.ModelDodo;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.passive.Dodo;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

/**
 * Dodo renderer, ported from {@code RenderDodo}. Babies are scaled down in the renderer.
 *
 * @author Daveyx0
 */
public class RenderDodo extends MobRenderer<Dodo, LivingEntityRenderState, ModelDodo> {

    private static final Identifier DODO_TEXTURES = PMReference.id("textures/entity/rareanimals/dodo.png");

    public RenderDodo(EntityRendererProvider.Context context) {
        super(context, new ModelDodo(context.bakeLayer(PMModelLayers.DODO)), 0.4F);
    }

    @Override
    public void extractRenderState(Dodo entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        PMRenderStateData.set(state, entity);
        // The model reads the wing angle from the animation age, like the 1.21 getBob() hook did.
        float flap = Mth.lerp(partialTicks, entity.oFlap, entity.flap);
        float speed = Mth.lerp(partialTicks, entity.oFlapSpeed, entity.flapSpeed);
        state.ageInTicks = (Mth.sin(flap) + 1.0F) * speed;
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return DODO_TEXTURES;
    }

    @Override
    protected void scale(LivingEntityRenderState state, PoseStack pose) {
        if (state.isBaby) {
            pose.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

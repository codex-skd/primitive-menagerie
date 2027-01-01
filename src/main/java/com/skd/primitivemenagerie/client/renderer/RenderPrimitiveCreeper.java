// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import com.skd.primitivemenagerie.client.models.ModelPrimitiveCreeper;
import com.skd.primitivemenagerie.client.renderer.layer.LayerPrimitiveCreeperCharge;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.monster.FestiveCreeper;
import com.skd.primitivemenagerie.entity.monster.PrimitiveCreeper;
import com.skd.primitivemenagerie.entity.monster.RocketCreeper;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

/**
 * Renderer for every primitive creeper variant, ported from {@code RenderPrimitiveCreeper}. The
 * texture is picked by the concrete entity type and the swell/rocket transforms match the original.
 *
 * <p>Simplification: the original scaled the head/body of children separately; here baby creepers are
 * uniformly scaled, which is only relevant for the thrown-egg spawns added in P6.</p>
 *
 * @author Daveyx0
 */
public class RenderPrimitiveCreeper extends MobRenderer<PrimitiveCreeper, LivingEntityRenderState, ModelPrimitiveCreeper> {

    private static final Identifier ROCKET_TEXTURE = PMReference.id("textures/entity/rocketcreeper/rocketcreeper.png");
    private static final Identifier FESTIVE_TEXTURE = PMReference.id("textures/entity/festivecreeper/festivecreeper.png");
    private static final Identifier SUPPORT_TEXTURE = PMReference.id("textures/entity/supportcreeper/supportcreeper.png");

    public RenderPrimitiveCreeper(EntityRendererProvider.Context context, ModelLayerLocation layer) {
        super(context, new ModelPrimitiveCreeper(context.bakeLayer(layer)), 0.5F);
        this.addLayer(new LayerPrimitiveCreeperCharge(this, context.getModelSet()));
    }

    @Override
    public void extractRenderState(PrimitiveCreeper entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        PMRenderStateData.set(state, entity);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    protected void scale(LivingEntityRenderState state, PoseStack pose) {
        PrimitiveCreeper creeper = (PrimitiveCreeper) PMRenderStateData.get(state);
        float partialTick = net.minecraft.util.Mth.frac(state.ageInTicks);
        float f = creeper.getSwelling(partialTick);
        float f1 = 1.0F + Mth.sin(f * 100.0F) * f * 0.01F;
        f = Mth.clamp(f, 0.0F, 1.0F);
        f = f * f;
        f = f * f;
        float f2 = (1.0F + f * 0.4F) * f1;
        float f3 = (1.0F + f * 0.1F) / f1;
        pose.scale(f2, f3, f2);

        if (creeper.isBaby()) {
            pose.scale(0.5F, 0.5F, 0.5F);
        }

        if (creeper instanceof RocketCreeper rocket && !rocket.onGround() && rocket.isRocket()) {
            double motionY = rocket.getDeltaMovement().y;

            if (motionY > 0.1D && motionY < 0.5D) {
                pose.mulPose(Axis.XN.rotationDegrees(25.0F));
            } else {
                pose.mulPose(Axis.XN.rotationDegrees((float) (motionY * 175D)));
            }
        }
    }

    @Override
    protected float getWhiteOverlayProgress(LivingEntityRenderState state) {
        PrimitiveCreeper creeper = (PrimitiveCreeper) PMRenderStateData.get(state);
        float f = creeper.getSwelling(net.minecraft.util.Mth.frac(state.ageInTicks));
        return (int) (f * 10.0F) % 2 == 0 ? 0.0F : Mth.clamp(f, 0.5F, 1.0F);
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        PrimitiveCreeper creeper = (PrimitiveCreeper) PMRenderStateData.get(state);

        if (creeper instanceof FestiveCreeper) {
            return FESTIVE_TEXTURE;
        } else if (creeper instanceof RocketCreeper) {
            return ROCKET_TEXTURE;
        }

        return SUPPORT_TEXTURE;
    }
}

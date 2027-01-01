// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import java.util.Calendar;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import com.skd.primitivemenagerie.client.models.ModelMimic;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.layer.LayerMimicMouth;
import com.skd.primitivemenagerie.entity.monster.Mimic;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

/**
 * Mimic renderer, ported from {@code RenderMimic}. It uses the vanilla chest textures (with the
 * christmas variant in late December) and tilts while airborne.
 *
 * @author Daveyx0
 */
public class RenderMimic extends MobRenderer<Mimic, LivingEntityRenderState, ModelMimic> {

    private static final Identifier CHEST_TEXTURES =
            Identifier.withDefaultNamespace("textures/entity/chest/normal.png");
    private static final Identifier CHEST_CHRISTMAS_TEXTURES =
            Identifier.withDefaultNamespace("textures/entity/chest/christmas.png");

    private final boolean isChristmas;

    public RenderMimic(EntityRendererProvider.Context context) {
        super(context, new ModelMimic(context.bakeLayer(PMModelLayers.MIMIC)), 0.45F);
        this.addLayer(new LayerMimicMouth(this, context.getModelSet()));

        Calendar calendar = Calendar.getInstance();
        this.isChristmas = calendar.get(Calendar.MONTH) + 1 == 12
                && calendar.get(Calendar.DAY_OF_MONTH) >= 24
                && calendar.get(Calendar.DAY_OF_MONTH) <= 26;
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public void extractRenderState(Mimic entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        PMRenderStateData.set(state, entity);
        // The 1.21 getBob() hook was removed; it fed the model animation age, so keep its value.
        float f1 = entity.nomminge + (entity.nommingb - entity.nomminge) * partialTicks;
        float f2 = entity.nommingd + (entity.nommingc - entity.nommingd) * partialTicks;
        state.ageInTicks = (Mth.sin(f1) + 0.2F) * f2 + entity.rotation;
    }

    @Override
    protected void setupRotations(LivingEntityRenderState state, PoseStack pose, float bodyRot, float entityScale) {
        super.setupRotations(state, pose, bodyRot, entityScale);
        Mimic entity = (Mimic) PMRenderStateData.get(state);

        if (!entity.onGround()) {
            if (entity.getDeltaMovement().y > 0.1D && entity.getDeltaMovement().y < 0.5D) {
                pose.mulPose(Axis.XP.rotationDegrees(-25.0F));
            } else {
                pose.mulPose(Axis.XP.rotationDegrees((float) (entity.getDeltaMovement().y * 70.0D)));
            }
        }
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return this.isChristmas ? CHEST_CHRISTMAS_TEXTURES : CHEST_TEXTURES;
    }
}

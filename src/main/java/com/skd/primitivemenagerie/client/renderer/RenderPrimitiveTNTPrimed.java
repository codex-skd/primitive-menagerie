// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import com.skd.primitivemenagerie.entity.item.PrimitiveTNTPrimed;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.TntRenderer;
import net.minecraft.client.renderer.entity.state.TntRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Blocks;

/**
 * Primed primitive TNT renderer, ported from {@code RenderPrimitiveTNTPrimed}. It scales up as the
 * fuse runs out and shrinks the smaller (strength &lt; 3) charge.
 *
 * <p>Simplification: the flickering white overlay of the original is not ported ({@code TODO(verify)}).</p>
 *
 * @author Daveyx0
 */
public class RenderPrimitiveTNTPrimed extends EntityRenderer<PrimitiveTNTPrimed, RenderPrimitiveTNTPrimed.State> {

    private final BlockModelResolver blockModelResolver;

    public RenderPrimitiveTNTPrimed(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.5F;
        this.blockModelResolver = context.getBlockModelResolver();
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(PrimitiveTNTPrimed entity, State state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.fuseRemainingInTicks = (float) entity.getFuse() - partialTicks + 1.0F;
        state.strength = entity.getStrength();
        this.blockModelResolver.update(state.blockState, Blocks.TNT.defaultBlockState(), TntRenderer.BLOCK_DISPLAY_CONTEXT);
    }

    @Override
    public void submit(State state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
        pose.pushPose();
        pose.translate(0.0F, 0.5F, 0.0F);

        float remaining = state.fuseRemainingInTicks;

        if (remaining < 10.0F) {
            float f = 1.0F - remaining / 10.0F;
            f = Mth.clamp(f, 0.0F, 1.0F);
            f = f * f;
            f = f * f;
            float f1 = 1.0F + f * 0.3F;
            pose.scale(f1, f1, f1);
        }

        pose.mulPose(Axis.YP.rotationDegrees(-90.0F));
        pose.translate(-0.5F, -0.5F, 0.5F);

        if (state.strength < 3.0F) {
            pose.scale(0.5F, 0.5F, 0.5F);
        }

        state.blockState.submit(pose, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);

        pose.popPose();
        super.submit(state, pose, collector, camera);
    }

    /** Render state of the primed primitive TNT. */
    public static class State extends TntRenderState {
        public float strength;
    }
}

// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.3).
package com.skd.primitivemenagerie.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.entity.item.ThrownBlock;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.FallingBlockRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Thrown block renderer, ported from {@code RenderThownBlock}. The block state is read from the world
 * at the entity origin, matching the original.
 *
 * @author Daveyx0
 */
public class RenderThrownBlock extends EntityRenderer<ThrownBlock, RenderThrownBlock.State> {

    public RenderThrownBlock(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.5F;
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(ThrownBlock entity, State state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        BlockState blockState = entity.level().getBlockState(entity.getOrigin());
        state.shouldRender = blockState != entity.level().getBlockState(entity.blockPosition());
        BlockPos pos = BlockPos.containing(entity.getX(), entity.getBoundingBox().maxY, entity.getZ());
        state.movingBlockRenderState.randomSeedPos = entity.getOrigin();
        state.movingBlockRenderState.blockPos = pos;
        state.movingBlockRenderState.blockState = blockState;
        if (entity.level() instanceof ClientLevel clientLevel) {
            state.movingBlockRenderState.biome = clientLevel.getBiome(pos);
            state.movingBlockRenderState.cardinalLighting = clientLevel.cardinalLighting();
            state.movingBlockRenderState.lightEngine = clientLevel.getLightEngine();
        }
    }

    @Override
    public void submit(State state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
        if (state.shouldRender && state.movingBlockRenderState.blockState.getRenderShape() == RenderShape.MODEL) {
            pose.pushPose();
            pose.translate(-0.5D, 0.0D, -0.5D);
            collector.submitMovingBlock(pose, state.movingBlockRenderState, state.outlineColor);
            pose.popPose();
            super.submit(state, pose, collector, camera);
        }
    }

    /** Render state of the thrown block. */
    public static class State extends FallingBlockRenderState {
        public boolean shouldRender;
    }
}

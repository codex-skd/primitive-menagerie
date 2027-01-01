// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 1.21.1).
package com.skd.primitivemenagerie.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import com.skd.primitivemenagerie.entity.item.ThrownBlock;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Thrown block renderer, ported from {@code RenderThownBlock}. The block state is read from the world
 * at the entity origin, matching the original.
 *
 * @author Daveyx0
 */
public class RenderThrownBlock extends EntityRenderer<ThrownBlock> {

    private final BlockRenderDispatcher dispatcher;

    public RenderThrownBlock(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.5F;
        this.dispatcher = context.getBlockRenderDispatcher();
    }

    @Override
    public void render(ThrownBlock entity, float entityYaw, float partialTick, PoseStack pose, MultiBufferSource buffer,
            int packedLight) {
        BlockState state = entity.level().getBlockState(entity.getOrigin());

        if (state.getRenderShape() == RenderShape.MODEL) {
            Level level = entity.level();

            if (state != level.getBlockState(entity.blockPosition())) {
                pose.pushPose();
                pose.translate(-0.5D, 0.0D, -0.5D);
                // TODO(verify): vanilla 1.21.1 BlockRenderDispatcher#renderSingleBlock signature.
                this.dispatcher.renderSingleBlock(state, pose, buffer, packedLight, OverlayTexture.NO_OVERLAY);
                pose.popPose();
                super.render(entity, entityYaw, partialTick, pose, buffer, packedLight);
            }
        }
    }

    @Override
    public ResourceLocation getTextureLocation(ThrownBlock entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }
}

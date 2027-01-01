// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import com.mojang.blaze3d.vertex.VertexConsumer;

/**
 * Helper that used to wrap a {@link VertexConsumer} and override the per-vertex color, replacing the
 * 1.12 {@code GlStateManager.color} calls of the original renderers and layers. In 26.3 model tints
 * are passed directly to the render submission, so this helper is now a pass-through kept for
 * compatibility.
 *
 * @author Daveyx0
 */
public final class PMTint {

    private PMTint() {}

    /** @return the given consumer unchanged */
    public static VertexConsumer color(VertexConsumer delegate, float r, float g, float b, float a) {
        return delegate;
    }
}

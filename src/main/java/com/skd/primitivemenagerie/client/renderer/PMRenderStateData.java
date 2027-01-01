// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to NeoForge 1.21.1).
package com.skd.primitivemenagerie.client.renderer;

import javax.annotation.Nullable;

import com.skd.primitivemenagerie.core.PMReference;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.entity.LivingEntity;

/**
 * Render-state data helper. Since 26.1 renderers and layers only receive a render state, so the
 * entity is stored on the state by a render state modifier and read back here.
 *
 * @author Daveyx0
 */
public final class PMRenderStateData {

    /** Key under which the render state modifier stores the living entity being rendered. */
    public static final ContextKey<LivingEntity> ENTITY =
            new ContextKey<>(PMReference.id("render_entity"));

    private PMRenderStateData() {}

    /** @return the entity stored on the render state, or {@code null} if none was stored */
    @Nullable
    public static LivingEntity get(EntityRenderState state) {
        return state.getRenderData(ENTITY);
    }
}

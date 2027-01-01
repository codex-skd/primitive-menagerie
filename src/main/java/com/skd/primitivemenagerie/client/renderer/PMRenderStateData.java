// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.LivingEntity;

/**
 * Render-state data helper. Since 26.1 renderers and layers only receive a render state. Fabric has no
 * render state modifier hook nor render data on the state (the NeoForge line stores the entity there), so
 * each renderer records the entity for its state in {@code extractRenderState} and it is read back here.
 *
 * @author Daveyx0
 */
public final class PMRenderStateData {

    private static final Map<EntityRenderState, LivingEntity> ENTITIES = Collections.synchronizedMap(new WeakHashMap<>());

    private PMRenderStateData() {}

    /** Records the entity a render state was extracted from. */
    public static void set(EntityRenderState state, LivingEntity entity) {
        ENTITIES.put(state, entity);
    }

    /** @return the entity stored for the render state, or {@code null} if none was stored */
    @Nullable
    public static LivingEntity get(EntityRenderState state) {
        return ENTITIES.get(state);
    }
}

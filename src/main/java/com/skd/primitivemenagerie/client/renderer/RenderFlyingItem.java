// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.client.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ItemSupplier;

/**
 * Renders a thrown entity as a flat item, ported from {@code RenderFlyingItem}. Used for the
 * primitive egg projectile. In 26.3 the vanilla {@link ThrownItemRenderer} already implements the
 * state-based flat-item rendering, so this renderer simply reuses it.
 *
 * @author Daveyx0
 */
public class RenderFlyingItem<T extends Entity & ItemSupplier> extends ThrownItemRenderer<T> {

    public RenderFlyingItem(EntityRendererProvider.Context context) {
        super(context);
    }
}

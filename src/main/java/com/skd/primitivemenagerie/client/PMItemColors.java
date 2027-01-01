// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 1.21.1).
package com.skd.primitivemenagerie.client;

import com.skd.primitivemenagerie.core.PMItems;
import com.skd.primitivemenagerie.item.ItemCamouflageArmor;
import com.skd.primitivemenagerie.item.ItemGroveSpriteSap;

import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.util.FastColor;

/**
 * Client-only item color handlers. The camouflage armor and the wonder sap are tinted from their
 * data components, replacing the 1.12 built-in {@code ItemColor} behaviour.
 *
 * @author Daveyx0
 */
public final class PMItemColors {

    private PMItemColors() {}

    /** Registers the item color handlers (client only). */
    public static void register() {
        ColorProviderRegistry.ITEM.register(
                (stack, tintIndex) -> tintIndex > 0 ? -1 : FastColor.ARGB32.opaque(ItemCamouflageArmor.getColor(stack)),
                PMItems.CAMOUFLAGE_HELMET.get(),
                PMItems.CAMOUFLAGE_CHEST.get(),
                PMItems.CAMOUFLAGE_LEGS.get(),
                PMItems.CAMOUFLAGE_BOOTS.get());

        ColorProviderRegistry.ITEM.register(
                (stack, tintIndex) -> FastColor.ARGB32.opaque(ItemGroveSpriteSap.getColor(stack)),
                PMItems.WONDER_SAP.get());
    }
}

// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to NeoForge 1.21.1).
package com.skd.primitivemenagerie.client;

import com.mojang.serialization.MapCodec;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.item.ItemCamouflageArmor;
import com.skd.primitivemenagerie.item.ItemGroveSpriteSap;

import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import javax.annotation.Nullable;

/**
 * Client-only item tint sources. In 26.3 item colors are declared per model through
 * {@code ItemTintSource}s instead of the removed item color handlers; the camouflage armor and the
 * wonder sap use the sources registered here.
 *
 * @author Daveyx0
 */
public final class PMItemColors {

    /** The camouflage color of a camouflage armor piece. */
    public static final ItemTintSource CAMOUFLAGE = new CamouflageTint();

    /** The tint color of a wonder sap. */
    public static final ItemTintSource SAP = new SapTint();

    private PMItemColors() {}

    /** Registers the item tint sources on the mod event bus (client only). */
    public static void onRegisterItemTintSources(RegisterColorHandlersEvent.ItemTintSources event) {
        event.register(PMReference.id("camouflage"), CamouflageTint.MAP_CODEC);
        event.register(PMReference.id("sap"), SapTint.MAP_CODEC);
    }

    /** Tints a camouflage armor piece with its packed camouflage color. */
    public record CamouflageTint() implements ItemTintSource {

        public static final MapCodec<CamouflageTint> MAP_CODEC = MapCodec.unit(CamouflageTint::new);

        @Override
        public int calculate(ItemStack stack, @Nullable ClientLevel level, @Nullable LivingEntity entity) {
            return 0xFF000000 | (ItemCamouflageArmor.getColor(stack) & 0xFFFFFF);
        }

        @Override
        public MapCodec<CamouflageTint> type() {
            return MAP_CODEC;
        }
    }

    /** Tints a wonder sap with its stored crystal color. */
    public record SapTint() implements ItemTintSource {

        public static final MapCodec<SapTint> MAP_CODEC = MapCodec.unit(SapTint::new);

        @Override
        public int calculate(ItemStack stack, @Nullable ClientLevel level, @Nullable LivingEntity entity) {
            return 0xFF000000 | (ItemGroveSpriteSap.getColor(stack) & 0xFFFFFF);
        }

        @Override
        public MapCodec<SapTint> type() {
            return MAP_CODEC;
        }
    }
}

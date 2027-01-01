// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 26.1.2).
package com.skd.primitivemenagerie.core;

import com.skd.mobweavecore.core.RegistryHolder;
import com.skd.primitivemenagerie.world.gen.MimicChestFeature;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;

/**
 * Feature registry of the mod, replacing the original {@code PrimitiveMobsMapGen} world generator.
 * In 26.2 the feature itself is registered in the {@code worldgen/feature} registry and the
 * configured feature lives in {@code data/primitive_menagerie/worldgen/configured_feature/}.
 *
 * @author Daveyx0
 */
public final class PMFeatures {

    /** Places a marker mimic chest on a cave floor. */
    public static final RegistryHolder<Feature<?>> MIMIC_CHEST =
            register("mimic_chest", new MimicChestFeature());

    private PMFeatures() {}

    /** Forces class initialisation so the entry above is registered. */
    public static void register() {}

    private static RegistryHolder<Feature<?>> register(String name, Feature<?> feature) {
        net.minecraft.resources.Identifier id = PMReference.id(name);
        Registry.register(BuiltInRegistries.FEATURE, id, feature);
        return new RegistryHolder<>(id, feature);
    }
}

// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 26.3).
package com.skd.primitivemenagerie.core;

import com.mojang.serialization.MapCodec;
import com.skd.mobweavecore.core.RegistryHolder;
import com.skd.primitivemenagerie.world.gen.MimicChestFeature;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;

/**
 * Feature registry of the mod, replacing the original {@code PrimitiveMobsMapGen} world generator.
 * In 26.3 features are data-driven: the registry holds the feature type codecs and the configured
 * feature itself lives in {@code data/primitive_menagerie/worldgen/feature/}.
 *
 * @author Daveyx0
 */
public final class PMFeatures {

    /** Places a marker mimic chest on a cave floor. */
    public static final RegistryHolder<MapCodec<? extends Feature>> MIMIC_CHEST =
            register("mimic_chest", MimicChestFeature.CODEC);

    private PMFeatures() {}

    /** Forces class initialisation so the entry above is registered. */
    public static void register() {}

    @SuppressWarnings("unchecked")
    private static <T extends Feature> RegistryHolder<MapCodec<? extends Feature>> register(String name, MapCodec<T> codec) {
        net.minecraft.resources.Identifier id = PMReference.id(name);
        Registry.register((Registry<MapCodec<? extends Feature>>) (Registry<?>) BuiltInRegistries.FEATURE_TYPE, id, codec);
        return new RegistryHolder<>(id, (MapCodec<? extends Feature>) codec);
    }
}

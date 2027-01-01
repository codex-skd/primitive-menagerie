// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to NeoForge 1.21.1).
package com.skd.primitivemenagerie.core;

import com.mojang.serialization.MapCodec;
import com.skd.primitivemenagerie.world.gen.MimicChestFeature;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Feature registry of the mod, replacing the original {@code PrimitiveMobsMapGen} world generator.
 * In 26.3 features are data-driven: the registry holds the feature type codecs and the configured
 * feature itself lives in {@code data/primitive_menagerie/worldgen/feature/}.
 *
 * @author Daveyx0
 */
public final class PMFeatures {

    public static final DeferredRegister<MapCodec<? extends Feature>> FEATURE_TYPES =
            DeferredRegister.create(BuiltInRegistries.FEATURE_TYPE, PMReference.MODID);

    /** Places a marker mimic chest on a cave floor. */
    public static final DeferredHolder<MapCodec<? extends Feature>, MapCodec<? extends Feature>> MIMIC_CHEST =
            FEATURE_TYPES.register("mimic_chest", () -> MimicChestFeature.CODEC);

    private PMFeatures() {}

    /** Forces class initialisation so the deferred entries above are created. */
    public static void register() {}
}

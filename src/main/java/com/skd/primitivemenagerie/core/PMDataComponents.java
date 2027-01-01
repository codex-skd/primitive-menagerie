// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 26.1.2).
package com.skd.primitivemenagerie.core;

import com.mojang.serialization.Codec;
import com.skd.mobweavecore.core.RegistryHolder;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

/**
 * Data components of the mod. In 1.12 the camouflage armor and the wonder sap stored their state in
 * the item's NBT tag; 1.21 replaces raw NBT with typed data components.
 *
 * @author Daveyx0
 */
public final class PMDataComponents {

    public static final RegistryHolder<DataComponentType<Integer>> CAMOUFLAGE_COLOR =
            register("camouflage_color", Codec.INT, ByteBufCodecs.VAR_INT);
    public static final RegistryHolder<DataComponentType<Boolean>> CAMOUFLAGE_DISABLED =
            register("camouflage_disabled", Codec.BOOL, ByteBufCodecs.BOOL);
    public static final RegistryHolder<DataComponentType<String>> CAMOUFLAGE_BLOCK =
            register("camouflage_block", Codec.STRING, ByteBufCodecs.STRING_UTF8);
    public static final RegistryHolder<DataComponentType<String>> SAP_LOG =
            register("sap_log", Codec.STRING, ByteBufCodecs.STRING_UTF8);
    public static final RegistryHolder<DataComponentType<Integer>> SAP_COLOR =
            register("sap_color", Codec.INT, ByteBufCodecs.VAR_INT);

    private PMDataComponents() {}

    /** Forces class initialisation so the entries above are registered. */
    public static void register() {}

    private static <T> RegistryHolder<DataComponentType<T>> register(
            String name, Codec<T> codec, StreamCodec<? super net.minecraft.network.RegistryFriendlyByteBuf, T> streamCodec) {
        Identifier id = PMReference.id(name);
        DataComponentType<T> type = DataComponentType.<T>builder()
                .persistent(codec)
                .networkSynchronized(streamCodec)
                .build();
        Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, id, type);
        return new RegistryHolder<>(id, type);
    }
}

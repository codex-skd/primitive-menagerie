// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 26.1.2).
package com.skd.primitivemenagerie.core;

import java.util.Optional;
import java.util.UUID;

import com.skd.mobweavecore.core.RegistryHolder;

import net.minecraft.core.UUIDUtil;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.syncher.EntityDataSerializer;

/**
 * Entity data serializer registry of the mod, providing the custom synced data serializers used by
 * the entities (for example the optional victim UUID of the brain slime).
 *
 * @author Daveyx0
 */
public final class PMEntityDataSerializers {

    /** Synced serializer for an optional {@link UUID} value. */
    public static final RegistryHolder<EntityDataSerializer<Optional<UUID>>> OPTIONAL_UUID =
            register("optional_uuid",
                    EntityDataSerializer.forValueType(ByteBufCodecs.optional(UUIDUtil.STREAM_CODEC)));

    private PMEntityDataSerializers() {}

    /** Forces class initialisation so the entry above is registered. */
    public static void register() {}

    private static <T> RegistryHolder<EntityDataSerializer<T>> register(String name, EntityDataSerializer<T> serializer) {
        net.minecraft.resources.Identifier id = PMReference.id(name);
        net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityDataRegistry.register(id, serializer);
        return new RegistryHolder<>(id, serializer);
    }
}

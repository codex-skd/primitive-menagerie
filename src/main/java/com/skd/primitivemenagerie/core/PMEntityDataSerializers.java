// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.core;

import java.util.Optional;
import java.util.UUID;

import net.minecraft.core.UUIDUtil;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Entity data serializer registry of the mod, providing the custom synced data serializers used by
 * the entities (for example the optional victim UUID of the brain slime).
 *
 * @author Daveyx0
 */
public final class PMEntityDataSerializers {

    public static final DeferredRegister<EntityDataSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.ENTITY_DATA_SERIALIZERS, PMReference.MODID);

    /** Synced serializer for an optional {@link UUID} value. */
    public static final RegistryObject<EntityDataSerializer<Optional<UUID>>> OPTIONAL_UUID =
            SERIALIZERS.register("optional_uuid",
                    () -> EntityDataSerializer.forValueType(ByteBufCodecs.optional(UUIDUtil.STREAM_CODEC)));

    private PMEntityDataSerializers() {}

    /** Forces class initialisation so the deferred entries above are created. */
    public static void register() {}
}

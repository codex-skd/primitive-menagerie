// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 26.1.2).
package com.skd.primitivemenagerie.core;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

import com.skd.mobweavecore.core.RegistryHolder;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

/**
 * All registries of the mod. On Fabric everything is registered eagerly through
 * {@link Registry#register}, so the holder objects expose the registered value immediately.
 *
 * @author Daveyx0
 */
public final class PMRegistries {

    private static final int DEFAULT_TRACKING_RANGE = 80;
    private static final int DEFAULT_UPDATE_INTERVAL = 3;

    /** Attribute suppliers keyed by the entity type holder they belong to. */
    private static final Map<RegistryHolder<?>, Supplier<AttributeSupplier.Builder>> ATTRIBUTES = new LinkedHashMap<>();

    private PMRegistries() {}

    /** Registers every registry of the mod and forces the item, entity, sound and data registry classes to initialise. */
    public static void register() {
        PMDataComponents.register();
        PMEntityDataSerializers.register();
        PMRecipes.register();
        PMFeatures.register();

        // Register the villager professions of the mod.
        PMVillagerProfessions.register();

        // Force the item registry class to initialise so its entries are registered.
        PMItems.register();
        // Force the entity registry class to initialise so its entries are registered.
        PMEntities.register();
        // Force the sound event class to initialise so its entries are registered.
        PMSoundEvents.register();
    }

    /**
     * Registers an entity type without attributes.
     */
    public static <T extends Mob> RegistryHolder<EntityType<T>> registerEntity(
            String name, EntityType.EntityFactory<T> factory, MobCategory category, float width, float height) {
        return registerEntity(name, factory, category, width, height, null);
    }

    /**
     * Registers an entity type and records the supplied attribute builder, applied through
     * {@link FabricDefaultAttributeRegistry}.
     */
    public static <T extends Mob> RegistryHolder<EntityType<T>> registerEntity(
            String name, EntityType.EntityFactory<T> factory, MobCategory category, float width, float height,
            Supplier<AttributeSupplier.Builder> attributes) {
        Identifier id = PMReference.id(name);
        EntityType<T> type = EntityType.Builder.of(factory, category)
                .sized(width, height)
                .clientTrackingRange(DEFAULT_TRACKING_RANGE)
                .updateInterval(DEFAULT_UPDATE_INTERVAL)
                .build(ResourceKey.create(Registries.ENTITY_TYPE, id));
        Registry.register(BuiltInRegistries.ENTITY_TYPE, id, type);
        RegistryHolder<EntityType<T>> holder = new RegistryHolder<>(id, type);

        if (attributes != null) {
            ATTRIBUTES.put(holder, attributes);
            FabricDefaultAttributeRegistry.register(type, attributes.get().build());
        }

        return holder;
    }

    /**
     * Registers an entity type without attributes or spawn egg, for non-{@link Mob} entities such as
     * projectiles. Tracking parameters mirror the original {@code addCustomEntities(...)} values.
     */
    public static <T extends Entity> RegistryHolder<EntityType<T>> registerSimpleEntity(
            String name, EntityType.EntityFactory<T> factory, MobCategory category, float width, float height,
            int trackingRange, int updateInterval) {
        Identifier id = PMReference.id(name);
        EntityType<T> type = EntityType.Builder.of(factory, category)
                .sized(width, height)
                .clientTrackingRange(trackingRange)
                .updateInterval(updateInterval)
                .build(ResourceKey.create(Registries.ENTITY_TYPE, id));
        Registry.register(BuiltInRegistries.ENTITY_TYPE, id, type);
        return new RegistryHolder<>(id, type);
    }

    /**
     * Registers a spawn egg item for an entity type using the two egg colours declared by the
     * original {@code PrimitiveMobsEntityRegistry}. The item name is {@code <entityName>_spawn_egg}.
     */
    @SuppressWarnings("unchecked")
    public static <T extends Mob> RegistryHolder<Item> registerSpawnEgg(
            String entityName, RegistryHolder<EntityType<T>> type,
            int backgroundEggColor, int foregroundEggColor) {
        Identifier id = PMReference.id(entityName + "_spawn_egg");
        Item item = new SpawnEggItem(new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .spawnEgg((EntityType<? extends Mob>) type.get()));
        Registry.register(BuiltInRegistries.ITEM, id, item);
        return new RegistryHolder<>(id, item);
    }

    /**
     * Convenience helper registering an entity type together with its attribute builder and spawn
     * egg, mirroring the original {@code addEntities(...)} signature.
     */
    public static <T extends Mob> RegistryHolder<EntityType<T>> registerMob(
            String name, EntityType.EntityFactory<T> factory, MobCategory category, float width, float height,
            Supplier<AttributeSupplier.Builder> attributes, int backgroundEggColor, int foregroundEggColor) {
        RegistryHolder<EntityType<T>> holder = registerEntity(name, factory, category, width, height, attributes);
        registerSpawnEgg(name, holder, backgroundEggColor, foregroundEggColor);
        return holder;
    }

    /** Registers an item built from properties that already carry the item id. */
    public static RegistryHolder<Item> registerItem(String name, Function<Item.Properties, ? extends Item> factory) {
        Identifier id = PMReference.id(name);
        Item item = factory.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id)));
        Registry.register(BuiltInRegistries.ITEM, id, item);
        return new RegistryHolder<>(id, item);
    }

    /** Registers a sound event in this mod's namespace. */
    public static RegistryHolder<SoundEvent> registerSound(String name) {
        Identifier id = PMReference.id(name);
        SoundEvent event = SoundEvent.createVariableRangeEvent(id);
        Registry.register(BuiltInRegistries.SOUND_EVENT, id, event);
        return new RegistryHolder<>(id, event);
    }

    /** @return the recorded attribute builders, keyed by their entity type holder */
    public static Map<RegistryHolder<?>, Supplier<AttributeSupplier.Builder>> getAttributes() {
        return ATTRIBUTES;
    }
}

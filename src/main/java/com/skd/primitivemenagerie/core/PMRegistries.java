// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to NeoForge 1.21.1).
package com.skd.primitivemenagerie.core;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

import com.skd.primitivemenagerie.PrimitiveMenagerie;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * All deferred registries of the mod, replacing the original {@code PrimitiveMobsEntityRegistry}
 * plus the item/sound registration of the original core package. Everything is registered on the
 * mod event bus.
 *
 * <p>Entity types may be registered with an {@link AttributeSupplier.Builder}; the recorded
 * supplier is applied when {@link EntityAttributeCreationEvent} fires, so the individual entity
 * classes only have to expose their {@code createAttributes()} method in later phases.</p>
 *
 * @author Daveyx0
 */
public final class PMRegistries {

    /** Registry of every entity type of the mod. */
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, PMReference.MODID);

    /** Registry of the base items of the mod. */
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, PMReference.MODID);

    /** Registry of the sound events of the mod. */
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, PMReference.MODID);

    private static final int DEFAULT_TRACKING_RANGE = 80;
    private static final int DEFAULT_UPDATE_INTERVAL = 3;

    /** Attribute suppliers keyed by the entity type holder they belong to. */
    private static final Map<RegistryObject<EntityType<?>>, Supplier<AttributeSupplier.Builder>> ATTRIBUTES = new LinkedHashMap<>();

    private PMRegistries() {}

    /** Registers every deferred registry and the attribute-creation listener on the mod event bus. */
    public static void register(IEventBus modEventBus) {
        // The armor material is filled before the items that reference it.
        PMItems.ARMOR_MATERIALS.register(modEventBus);
        ENTITIES.register(modEventBus);
        ITEMS.register(modEventBus);
        SOUNDS.register(modEventBus);
        PMDataComponents.COMPONENTS.register(modEventBus);
        PMRecipes.SERIALIZERS.register(modEventBus);
        PMFeatures.FEATURES.register(modEventBus);
        modEventBus.addListener(PMRegistries::onEntityAttributeCreation);

        // Register the villager professions of the mod and their trade listener.
        PMVillagerProfessions.register(modEventBus);

        // Force the item registry class to initialise so its deferred entries are created.
        PMItems.register();
        // Force the entity registry class to initialise so its deferred entries are created.
        PMEntities.register();
        // Force the sound event class to initialise so its deferred entries are created.
        PMSoundEvents.register();
    }

    /**
     * Registers an entity type without attributes.
     *
     * @param name     registry name
     * @param factory  entity factory
     * @param category creature category
     * @param width    entity width
     * @param height   entity height
     */
    public static <T extends Mob> RegistryObject<EntityType<T>> registerEntity(
            String name, EntityType.EntityFactory<T> factory, MobCategory category, float width, float height) {
        return registerEntity(name, factory, category, width, height, null);
    }

    /**
     * Registers an entity type and records the supplied attribute builder so it is applied on
     * {@link EntityAttributeCreationEvent}. Pass {@code null} for an entity without attributes.
     *
     * <p>The builder is supplied lazily: evaluating it during registry filling would touch Forge
     * attributes that are not bound yet.</p>
     */
    public static <T extends Mob> RegistryObject<EntityType<T>> registerEntity(
            String name, EntityType.EntityFactory<T> factory, MobCategory category, float width, float height,
            Supplier<AttributeSupplier.Builder> attributes) {
        RegistryObject<EntityType<T>> holder = ENTITIES.register(name,
                () -> EntityType.Builder.of(factory, category)
                        .sized(width, height)
                        .clientTrackingRange(DEFAULT_TRACKING_RANGE)
                        .updateInterval(DEFAULT_UPDATE_INTERVAL)
                        .build(PMReference.MODID + ":" + name));

        if (attributes != null) {
            @SuppressWarnings("unchecked")
            RegistryObject<EntityType<?>> key = (RegistryObject<EntityType<?>>) (RegistryObject<?>) holder;
            ATTRIBUTES.put(key, attributes);
        }

        return holder;
    }

    /**
     * Registers an entity type without attributes or spawn egg, for non-{@link Mob} entities such as
     * projectiles. Tracking parameters mirror the original {@code addCustomEntities(...)} values.
     */
    public static <T extends Entity> RegistryObject<EntityType<T>> registerSimpleEntity(
            String name, EntityType.EntityFactory<T> factory, MobCategory category, float width, float height,
            int trackingRange, int updateInterval) {
        return ENTITIES.register(name, () -> EntityType.Builder.of(factory, category)
                .sized(width, height)
                .clientTrackingRange(trackingRange)
                .updateInterval(updateInterval)
                .build(PMReference.MODID + ":" + name));
    }

    /**
     * Registers a spawn egg item for an entity type using the two egg colours declared by the
     * original {@code PrimitiveMobsEntityRegistry}. The item name is {@code <entityName>_spawn_egg}.
     */
    public static <T extends Mob> RegistryObject<SpawnEggItem> registerSpawnEgg(
            String entityName, RegistryObject<EntityType<T>> type,
            int backgroundEggColor, int foregroundEggColor) {
        return ITEMS.register(entityName + "_spawn_egg", () -> new ForgeSpawnEggItem(
                () -> type.get(), backgroundEggColor, foregroundEggColor, new Item.Properties()));
    }

    /**
     * Convenience helper registering an entity type together with its attribute builder and spawn
     * egg, mirroring the original {@code addEntities(...)} signature.
     */
    public static <T extends Mob> RegistryObject<EntityType<T>> registerMob(
            String name, EntityType.EntityFactory<T> factory, MobCategory category, float width, float height,
            Supplier<AttributeSupplier.Builder> attributes, int backgroundEggColor, int foregroundEggColor) {
        RegistryObject<EntityType<T>> holder = registerEntity(name, factory, category, width, height, attributes);
        registerSpawnEgg(name, holder, backgroundEggColor, foregroundEggColor);
        return holder;
    }

    /** @return the recorded attribute builders, keyed by their entity type holder */
    public static Map<RegistryObject<EntityType<?>>, Supplier<AttributeSupplier.Builder>> getAttributes() {
        return ATTRIBUTES;
    }

    private static void onEntityAttributeCreation(EntityAttributeCreationEvent event) {
        ATTRIBUTES.forEach((holder, supplier) -> {
            @SuppressWarnings("unchecked")
            EntityType<? extends LivingEntity> type = (EntityType<? extends LivingEntity>) holder.get();
            event.put(type, supplier.get().build());
        });

        PrimitiveMenagerie.LOGGER.debug("Registered {} entity attribute suppliers", ATTRIBUTES.size());
    }
}

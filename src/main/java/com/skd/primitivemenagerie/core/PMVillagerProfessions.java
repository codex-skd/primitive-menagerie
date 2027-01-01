// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 26.1.2).
package com.skd.primitivemenagerie.core;

import com.google.common.collect.ImmutableSet;
import com.skd.mobweavecore.core.RegistryHolder;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.item.trading.TradeSet;

/**
 * Villager professions of the mod, ported from {@code PrimitiveMobsVillagerProfessions}.
 *
 * @author Daveyx0
 */
public final class PMVillagerProfessions {

    public static final RegistryHolder<VillagerProfession> MINER = register("miner", true);
    public static final RegistryHolder<VillagerProfession> MERCHANT = register("merchant", true);
    public static final RegistryHolder<VillagerProfession> FAKE_MERCHANT = register("fakemerchant", true);
    public static final RegistryHolder<VillagerProfession> SHEEPMAN_SCAVENGER = register("sheepman_scavenger", true);
    public static final RegistryHolder<VillagerProfession> SHEEPMAN_ALCHEMIST = register("sheepman_alchemist", true);
    public static final RegistryHolder<VillagerProfession> SHEEPMAN_THIEF = register("sheepman_thief", true);

    private PMVillagerProfessions() {}

    private static RegistryHolder<VillagerProfession> register(String name, boolean hasTrades) {
        Identifier id = PMReference.id(name);
        VillagerProfession profession = new VillagerProfession(
                Component.literal(name),
                PoiType.NONE,
                PoiType.NONE,
                ImmutableSet.of(),
                ImmutableSet.of(),
                null,
                hasTrades ? tradeSets(name) : Int2ObjectMaps.emptyMap());
        Registry.register(BuiltInRegistries.VILLAGER_PROFESSION, id, profession);
        return new RegistryHolder<>(id, profession);
    }

    private static Int2ObjectMap<ResourceKey<TradeSet>> tradeSets(String name) {
        Int2ObjectMap<ResourceKey<TradeSet>> sets = new Int2ObjectOpenHashMap<>();
        for (int level = 1; level <= 4; level++) {
            sets.put(level, ResourceKey.create(Registries.TRADE_SET, PMReference.id(name + "/level_" + level)));
        }
        return sets;
    }

    /** @return the registry holder of a profession, as required by {@code VillagerData#withProfession} */
    public static Holder<VillagerProfession> holder(RegistryHolder<VillagerProfession> profession) {
        return BuiltInRegistries.VILLAGER_PROFESSION.wrapAsHolder(profession.get());
    }

    /** Forces class initialisation so the entries above are registered. */
    public static void register() {}
}

// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.core;

import com.google.common.collect.ImmutableSet;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.item.trading.TradeSet;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

/**
 * Villager professions of the mod, ported from {@code PrimitiveMobsVillagerProfessions}.
 *
 * <p>The original Forge 1.12 professions had no point of interest: the Lost Miner, Sheepman and
 * Traveling Merchant simply set their own profession on spawn. The 26.3 {@link VillagerProfession}
 * therefore uses {@link PoiType#NONE} for both job-site predicates, so vanilla villagers never claim
 * these professions; the ported entities assign them directly.</p>
 *
 * <p>Since 26.3 villager trades are data driven: every level of a profession points at a
 * {@link TradeSet} datapack entry under {@code data/primitive_menagerie/trade_set/}, whose trades are
 * stored under {@code data/primitive_menagerie/villager_trade/}. The original per-level trade lists
 * are preserved there.</p>
 *
 * <p>Simplification: the original trade prices were ranges ({@code PriceInfo}) and the Traveling
 * Merchant randomised its stock; here a representative fixed price per listing is used.</p>
 *
 * @author Daveyx0
 */
public final class PMVillagerProfessions {

    public static final DeferredRegister<VillagerProfession> PROFESSIONS =
            DeferredRegister.create(ForgeRegistries.VILLAGER_PROFESSIONS, PMReference.MODID);

    public static final RegistryObject<VillagerProfession> MINER =
            register("miner", true);
    public static final RegistryObject<VillagerProfession> MERCHANT =
            register("merchant", true);
    public static final RegistryObject<VillagerProfession> FAKE_MERCHANT =
            register("fakemerchant", true);
    public static final RegistryObject<VillagerProfession> SHEEPMAN_SCAVENGER =
            register("sheepman_scavenger", true);
    public static final RegistryObject<VillagerProfession> SHEEPMAN_ALCHEMIST =
            register("sheepman_alchemist", true);
    public static final RegistryObject<VillagerProfession> SHEEPMAN_THIEF =
            register("sheepman_thief", true);

    private PMVillagerProfessions() {}

    private static RegistryObject<VillagerProfession> register(String name, boolean hasTrades) {
        return PROFESSIONS.register(name, () -> new VillagerProfession(
                Component.literal(name),
                PoiType.NONE,
                PoiType.NONE,
                ImmutableSet.of(),
                ImmutableSet.of(),
                null,
                hasTrades ? tradeSets(name) : Int2ObjectMaps.emptyMap()));
    }

    /** Builds the level-to-trade-set map of a profession that trades on levels 1 to 4. */
    private static Int2ObjectMap<ResourceKey<TradeSet>> tradeSets(String name) {
        Int2ObjectMap<ResourceKey<TradeSet>> sets = new Int2ObjectOpenHashMap<>();

        for (int level = 1; level <= 4; level++) {
            sets.put(level, ResourceKey.create(Registries.TRADE_SET, PMReference.id(name + "/level_" + level)));
        }

        return sets;
    }

    /** @return the registry holder of a profession, as required by {@code VillagerData#withProfession} */
    public static Holder<VillagerProfession> holder(RegistryObject<VillagerProfession> profession) {
        return BuiltInRegistries.VILLAGER_PROFESSION.getOrThrow(profession.getKey());
    }

    /** Registers the deferred registry on the mod event bus. */
    public static void register(BusGroup modBusGroup) {
        PROFESSIONS.register(modBusGroup);
    }
}

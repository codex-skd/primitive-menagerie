// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 1.21.1).
package com.skd.primitivemenagerie.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import com.google.common.collect.ImmutableSet;
import com.skd.mobweavecore.core.RegistryHolder;

import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades.ItemListing;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;

/**
 * Villager professions of the mod, ported from {@code PrimitiveMobsVillagerProfessions}.
 *
 * <p>The original Forge 1.12 professions had no point of interest: the Lost Miner, Sheepman and
 * Traveling Merchant simply set their own profession on spawn. The 1.21 {@link VillagerProfession}
 * therefore uses {@link PoiType#NONE} for both job-site predicates, so vanilla villagers never claim
 * these professions; the ported entities assign them directly. The trade lists are added through
 * Fabric's {@link TradeOfferHelper}.</p>
 *
 * <p>Simplification: the original trade prices were ranges ({@code PriceInfo}) and the Traveling
 * Merchant randomised its stock; here a representative fixed price per listing is used and the
 * merchant's offers are driven by the standard villager trade map ({@code TODO(verify)}).</p>
 *
 * @author Daveyx0
 */
public final class PMVillagerProfessions {

    public static final RegistryHolder<VillagerProfession> MINER = register("miner");
    public static final RegistryHolder<VillagerProfession> MERCHANT = register("merchant");
    public static final RegistryHolder<VillagerProfession> FAKE_MERCHANT = register("fakemerchant");
    public static final RegistryHolder<VillagerProfession> SHEEPMAN_SCAVENGER = register("sheepman_scavenger");
    public static final RegistryHolder<VillagerProfession> SHEEPMAN_ALCHEMIST = register("sheepman_alchemist");
    public static final RegistryHolder<VillagerProfession> SHEEPMAN_THIEF = register("sheepman_thief");

    private static final int MAX_USES = 12;
    private static final int XP = 5;

    private PMVillagerProfessions() {}

    private static RegistryHolder<VillagerProfession> register(String name) {
        ResourceLocation id = PMReference.id(name);
        VillagerProfession profession = new VillagerProfession(name, PoiType.NONE, PoiType.NONE,
                ImmutableSet.of(), ImmutableSet.of(), null);
        Registry.register(BuiltInRegistries.VILLAGER_PROFESSION, id, profession);
        return new RegistryHolder<>(id, profession);
    }

    /** Registers the villager professions and their trade lists. */
    public static void register() {
        registerOffers(MINER, PMVillagerProfessions::addMinerTrades);
        registerOffers(MERCHANT, PMVillagerProfessions::addMerchantTrades);
        registerOffers(FAKE_MERCHANT, PMVillagerProfessions::addMerchantTrades);
        registerOffers(SHEEPMAN_SCAVENGER, PMVillagerProfessions::addScavengerTrades);
        registerOffers(SHEEPMAN_ALCHEMIST, PMVillagerProfessions::addAlchemistTrades);
        registerOffers(SHEEPMAN_THIEF, PMVillagerProfessions::addThiefTrades);
    }

    private static void registerOffers(RegistryHolder<VillagerProfession> profession,
            Consumer<Map<Integer, List<ItemListing>>> filler) {
        Map<Integer, List<ItemListing>> trades = new HashMap<>();

        for (int level = 1; level <= 4; level++) {
            trades.put(level, new ArrayList<>());
        }

        filler.accept(trades);

        for (int level = 1; level <= 4; level++) {
            List<ItemListing> listings = List.copyOf(trades.get(level));
            TradeOfferHelper.registerVillagerOffers(profession.get(), level, offers -> offers.addAll(listings));
        }
    }

    private static void offer(Map<Integer, List<ItemListing>> trades, int level, ItemStack cost, ItemStack result) {
        trades.get(level).add(new PMItemListing(cost, result));
    }

    /** Local replacement for NeoForge's {@code BasicItemListing}. */
    private record PMItemListing(ItemStack cost, ItemStack result) implements ItemListing {

        @Override
        public MerchantOffer getOffer(Entity trader, RandomSource random) {
            // TODO(verify): 1.21.1 MerchantOffer/ItemCost constructor.
            return new MerchantOffer(new ItemCost(this.cost.getItem(), this.cost.getCount()),
                    this.result.copy(), MAX_USES, XP, 0.05F);
        }
    }

    private static ItemStack emerald(int count) {
        return new ItemStack(Items.EMERALD, count);
    }

    private static ItemStack gold(int count) {
        return new ItemStack(Items.GOLD_INGOT, count);
    }

    // -----------------------------------------------------------------------------------------
    // Miner
    // -----------------------------------------------------------------------------------------
    private static void addMinerTrades(Map<Integer, List<ItemListing>> t) {
        offer(t, 1, new ItemStack(Items.COAL, 14), emerald(1));
        offer(t, 2, new ItemStack(Items.IRON_ORE, 6), emerald(1));
        offer(t, 2, new ItemStack(Items.GOLD_ORE, 7), emerald(1));
        offer(t, 3, new ItemStack(Items.OBSIDIAN, 1), emerald(1));

        offer(t, 1, new ItemStack(Items.COBBLESTONE, 45), emerald(1));
        offer(t, 2, new ItemStack(Items.STONE, 10), emerald(1));
        offer(t, 2, new ItemStack(Items.GRANITE, 10), emerald(1));
        offer(t, 2, new ItemStack(Items.ANDESITE, 10), emerald(1));
        offer(t, 3, new ItemStack(Items.STONE, 15), emerald(1));
        offer(t, 4, new ItemStack(Items.OBSIDIAN, 1), emerald(1));

        offer(t, 1, new ItemStack(Items.LAPIS_LAZULI, 3), emerald(1));
        offer(t, 2, new ItemStack(Items.REDSTONE, 3), emerald(1));
        offer(t, 2, new ItemStack(Items.QUARTZ, 3), emerald(1));
        offer(t, 3, emerald(2), new ItemStack(Items.DIAMOND, 1));
    }

    // -----------------------------------------------------------------------------------------
    // Traveling / fake merchant
    // -----------------------------------------------------------------------------------------
    private static void addMerchantTrades(Map<Integer, List<ItemListing>> t) {
        // Level 1: sell food for emeralds.
        offer(t, 1, emerald(1), new ItemStack(Items.CARROT, 10));
        offer(t, 1, emerald(1), new ItemStack(Items.BREAD, 4));
        offer(t, 1, emerald(1), new ItemStack(Items.APPLE, 4));
        offer(t, 1, emerald(1), new ItemStack(Items.COOKED_BEEF, 4));
        offer(t, 1, emerald(1), new ItemStack(Items.COOKED_CHICKEN, 5));
        offer(t, 1, emerald(1), new ItemStack(Items.COOKED_COD, 3));
        offer(t, 1, emerald(1), new ItemStack(Items.COOKED_PORKCHOP, 4));
        offer(t, 1, emerald(1), new ItemStack(Items.COOKED_RABBIT, 3));

        // Level 2: buy items for emeralds.
        offer(t, 2, new ItemStack(Items.PUMPKIN_SEEDS, 8), emerald(1));
        offer(t, 2, new ItemStack(Items.MELON_SEEDS, 8), emerald(1));
        offer(t, 2, new ItemStack(Items.GOLD_INGOT, 8), emerald(1));
        offer(t, 2, new ItemStack(Items.ARROW, 10), emerald(1));
        offer(t, 2, new ItemStack(Items.SLIME_BALL, 4), emerald(1));
        offer(t, 2, new ItemStack(Items.LIGHT_BLUE_DYE, 6), emerald(1));
        offer(t, 2, new ItemStack(Items.BEETROOT, 10), emerald(1));
        offer(t, 2, new ItemStack(Items.PAPER, 26), emerald(1));
        offer(t, 2, new ItemStack(Items.FLINT, 8), emerald(1));
        offer(t, 2, new ItemStack(Items.SNOWBALL, 14), emerald(1));

        // Level 3.
        offer(t, 3, new ItemStack(Items.BONE, 8), emerald(1));
        offer(t, 3, new ItemStack(Items.FIRE_CHARGE, 8), emerald(1));
        offer(t, 3, new ItemStack(Items.IRON_INGOT, 7), emerald(1));
        offer(t, 3, new ItemStack(Items.ARROW, 10), emerald(1));
        offer(t, 3, new ItemStack(Items.STRING, 15), emerald(1));
        offer(t, 3, new ItemStack(Items.CLAY_BALL, 6), emerald(1));
        offer(t, 3, new ItemStack(Items.RABBIT_FOOT, 2), emerald(1));
        offer(t, 3, new ItemStack(Items.REDSTONE, 3), emerald(1));
        offer(t, 3, new ItemStack(Items.BLAZE_POWDER, 4), emerald(1));
        offer(t, 3, new ItemStack(Items.BOOK, 4), emerald(1));

        // Level 4.
        offer(t, 4, new ItemStack(Items.ENDER_PEARL, 1), emerald(1));
        offer(t, 4, emerald(1), new ItemStack(Items.EXPERIENCE_BOTTLE, 1));
        offer(t, 4, emerald(2), new ItemStack(Items.DIAMOND, 1));
        offer(t, 4, emerald(2), new ItemStack(Items.GHAST_TEAR, 1));
        offer(t, 4, new ItemStack(Items.PRISMARINE_CRYSTALS, 4), emerald(1));
        offer(t, 4, new ItemStack(Items.NAME_TAG, 5), emerald(1));
        offer(t, 4, new ItemStack(Items.TIPPED_ARROW, 10), emerald(1));
        offer(t, 4, emerald(4), new ItemStack(Items.SADDLE, 1));
        offer(t, 4, new ItemStack(Items.CHORUS_FRUIT, 2), emerald(1));
        offer(t, 4, emerald(1), new ItemStack(Items.GOLDEN_APPLE, 1));

        // Poisoned tipped arrow, replacing the original "poison" potion arrow.
        t.get(4).add(new PMItemListing(new ItemStack(Items.TIPPED_ARROW, 10),
                PotionContents.createItemStack(Items.TIPPED_ARROW, Potions.POISON)));
    }

    // -----------------------------------------------------------------------------------------
    // Sheepman variants: trade items against gold ingots.
    // -----------------------------------------------------------------------------------------
    private static void addScavengerTrades(Map<Integer, List<ItemListing>> t) {
        offer(t, 1, gold(1), new ItemStack(Items.NETHER_BRICK, 4));
        offer(t, 2, gold(1), new ItemStack(Items.FLINT, 2));
        offer(t, 2, gold(1), new ItemStack(Items.STICK, 8));
        offer(t, 3, gold(1), new ItemStack(Items.FLINT_AND_STEEL, 1));
        offer(t, 3, gold(1), new ItemStack(Items.QUARTZ, 3));
        offer(t, 4, gold(12), new ItemStack(Items.OBSIDIAN, 1));
    }

    private static void addAlchemistTrades(Map<Integer, List<ItemListing>> t) {
        offer(t, 1, gold(2), new ItemStack(Items.NETHER_WART, 1));
        offer(t, 1, gold(1), new ItemStack(Items.GLASS_BOTTLE, 1));
        offer(t, 2, gold(4), PotionContents.createItemStack(Items.POTION, Potions.AWKWARD));
        offer(t, 3, gold(12), PotionContents.createItemStack(Items.POTION, Potions.REGENERATION));
        offer(t, 3, gold(10), PotionContents.createItemStack(Items.POTION, Potions.FIRE_RESISTANCE));
        offer(t, 3, gold(15), PotionContents.createItemStack(Items.POTION, Potions.HEALING));
        offer(t, 4, gold(32), PotionContents.createItemStack(Items.POTION, Potions.LONG_FIRE_RESISTANCE));
    }

    private static void addThiefTrades(Map<Integer, List<ItemListing>> t) {
        offer(t, 1, gold(1), new ItemStack(Items.GLOWSTONE_DUST, 8));
        offer(t, 2, gold(2), new ItemStack(Items.BLAZE_POWDER, 1));
        offer(t, 3, gold(5), new ItemStack(Items.MAGMA_CREAM, 1));
        offer(t, 3, gold(5), new ItemStack(Items.BLAZE_ROD, 1));
        offer(t, 4, gold(35), new ItemStack(Items.GHAST_TEAR, 1));
    }
}

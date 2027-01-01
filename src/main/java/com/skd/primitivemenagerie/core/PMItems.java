// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to NeoForge 1.21.1).
package com.skd.primitivemenagerie.core;

import java.util.List;
import java.util.Map;

import com.skd.primitivemenagerie.entity.passive.Dodo;
import com.skd.primitivemenagerie.item.ItemCamouflageArmor;
import com.skd.primitivemenagerie.item.ItemCamouflageDye;
import com.skd.primitivemenagerie.item.ItemGoblinMace;
import com.skd.primitivemenagerie.item.ItemGroveSpriteSap;
import com.skd.primitivemenagerie.item.ItemMimicOrb;
import com.skd.primitivemenagerie.item.ItemPrimitiveEgg;
import com.skd.primitivemenagerie.item.ItemPrimitiveFood;
import com.skd.primitivemenagerie.item.ItemSpiderEggshell;

import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.neoforged.neoforge.registries.DeferredItem;

/**
 * Item registry of the mod, replacing the original {@code PrimitiveMobsItems}. Every item keeps the
 * registry id of the original so the ported loot tables and recipes keep working.
 *
 * @author Daveyx0
 */
public final class PMItems {

    /**
     * Camouflage armor material. The original used {@code ArmorMaterial.LEATHER}; the port keeps the
     * leather stats, sound and equipment asset (the item is dyed through its color component).
     */
    public static final ArmorMaterial CAMOUFLAGE_MATERIAL = new ArmorMaterial(
            5,
            Map.of(
                    ArmorType.BOOTS, 1,
                    ArmorType.LEGGINGS, 2,
                    ArmorType.CHESTPLATE, 3,
                    ArmorType.HELMET, 1,
                    ArmorType.BODY, 5),
            15,
            SoundEvents.ARMOR_EQUIP_LEATHER,
            0.0F,
            0.0F,
            ItemTags.REPAIRS_LEATHER_ARMOR,
            EquipmentAssets.LEATHER);

    /** {@code camouflage_dye} — dropped by the Chameleon. */
    public static final DeferredItem<Item> CAMOUFLAGE_DYE = PMRegistries.ITEMS.registerItem(
            "camouflage_dye", ItemCamouflageDye::new);

    /** {@code camouflage_helmet}. */
    public static final DeferredItem<Item> CAMOUFLAGE_HELMET = PMRegistries.ITEMS.registerItem(
            "camouflage_helmet", properties -> new ItemCamouflageArmor(
                    properties.humanoidArmor(CAMOUFLAGE_MATERIAL, ArmorType.HELMET)));

    /** {@code camouflage_chestplate}. */
    public static final DeferredItem<Item> CAMOUFLAGE_CHEST = PMRegistries.ITEMS.registerItem(
            "camouflage_chestplate", properties -> new ItemCamouflageArmor(
                    properties.humanoidArmor(CAMOUFLAGE_MATERIAL, ArmorType.CHESTPLATE)));

    /** {@code camouflage_boots}. */
    public static final DeferredItem<Item> CAMOUFLAGE_BOOTS = PMRegistries.ITEMS.registerItem(
            "camouflage_boots", properties -> new ItemCamouflageArmor(
                    properties.humanoidArmor(CAMOUFLAGE_MATERIAL, ArmorType.BOOTS)));

    /** {@code camouflage_leggings}. */
    public static final DeferredItem<Item> CAMOUFLAGE_LEGS = PMRegistries.ITEMS.registerItem(
            "camouflage_leggings", properties -> new ItemCamouflageArmor(
                    properties.humanoidArmor(CAMOUFLAGE_MATERIAL, ArmorType.LEGGINGS)));

    /** {@code dodo} — raw meat, dropped by the Dodo. */
    public static final DeferredItem<Item> RAW_DODO = PMRegistries.ITEMS.registerItem(
            "dodo", properties -> new ItemPrimitiveFood(properties.food(
                    new FoodProperties.Builder()
                            .nutrition(4)
                            .saturationModifier(1.2F)
                            .build(),
                    Consumables.CHICKEN)));

    /** {@code cooked_dodo}. */
    public static final DeferredItem<Item> COOKED_DODO = PMRegistries.ITEMS.registerItem(
            "cooked_dodo", properties -> new ItemPrimitiveFood(properties.food(
                    new FoodProperties.Builder()
                            .nutrition(8)
                            .saturationModifier(2.4F)
                            .build())));

    /** {@code dodo_egg} — thrown to spawn a Dodo. */
    public static final DeferredItem<Item> DODO_EGG = PMRegistries.ITEMS.registerItem(
            "dodo_egg", properties -> new ItemPrimitiveEgg(properties.stacksTo(16), () -> PMEntities.DODO.get(), 8, false));

    /** {@code spider_egg} — thrown to spawn a Baby Spider. */
    public static final DeferredItem<Item> SPIDER_EGG = PMRegistries.ITEMS.registerItem(
            "spider_egg", properties -> new ItemPrimitiveEgg(properties.stacksTo(16), null, 1, true));

    /** {@code mysteryegg1} — spawns a Festive Creeper, glinting. */
    public static final DeferredItem<Item> MYSTERYEGG1 = PMRegistries.ITEMS.registerItem(
            "mysteryegg1", properties -> new ItemPrimitiveEgg(properties.stacksTo(16), () -> PMEntities.FESTIVE_CREEPER.get(), 1, false, true));

    /** {@code mysteryegg2} — spawns a Support Creeper, glinting. */
    public static final DeferredItem<Item> MYSTERYEGG2 = PMRegistries.ITEMS.registerItem(
            "mysteryegg2", properties -> new ItemPrimitiveEgg(properties.stacksTo(16), () -> PMEntities.SUPPORT_CREEPER.get(), 1, false, true));

    /** {@code mysteryegg3} — spawns a Rocket Creeper, glinting. */
    public static final DeferredItem<Item> MYSTERYEGG3 = PMRegistries.ITEMS.registerItem(
            "mysteryegg3", properties -> new ItemPrimitiveEgg(properties.stacksTo(16), () -> PMEntities.ROCKET_CREEPER.get(), 1, false, true));

    /** {@code mimic_orb} — turns an empty chest into a Mimic. */
    public static final DeferredItem<Item> MIMIC_ORB = PMRegistries.ITEMS.registerItem(
            "mimic_orb", ItemMimicOrb::new);

    /** {@code goblin_mace}. */
    public static final DeferredItem<Item> GOBLIN_MACE = PMRegistries.ITEMS.registerItem(
            "goblin_mace", ItemGoblinMace::new);

    /** {@code wonder_sap} — held by the Grove Sprite. */
    public static final DeferredItem<Item> WONDER_SAP = PMRegistries.ITEMS.registerItem(
            "wonder_sap", ItemGroveSpriteSap::new);

    /** {@code spider_eggshell}. */
    public static final DeferredItem<Item> SPIDER_EGGSHELL = PMRegistries.ITEMS.registerItem(
            "spider_eggshell", ItemSpiderEggshell::new);

    private PMItems() {}

    /** Forces class initialisation so the deferred entries above are created. */
    public static void register() {}
}

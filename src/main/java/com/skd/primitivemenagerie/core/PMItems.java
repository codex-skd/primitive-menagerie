// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 1.21.1).
package com.skd.primitivemenagerie.core;

import java.util.List;
import java.util.Map;

import com.skd.mobweavecore.core.RegistryHolder;
import com.skd.primitivemenagerie.item.ItemCamouflageArmor;
import com.skd.primitivemenagerie.item.ItemCamouflageDye;
import com.skd.primitivemenagerie.item.ItemGoblinMace;
import com.skd.primitivemenagerie.item.ItemGroveSpriteSap;
import com.skd.primitivemenagerie.item.ItemMimicOrb;
import com.skd.primitivemenagerie.item.ItemPrimitiveEgg;
import com.skd.primitivemenagerie.item.ItemPrimitiveFood;
import com.skd.primitivemenagerie.item.ItemSpiderEggshell;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

/**
 * Item registry of the mod, replacing the original {@code PrimitiveMobsItems}. Every item keeps the
 * registry id of the original so the ported loot tables and recipes keep working.
 *
 * @author Daveyx0
 */
public final class PMItems {

    /**
     * Camouflage armor material. The original used {@code ArmorMaterial.LEATHER}; the port keeps the
     * leather stats, sound and layer texture (the item is dyed through its color component).
     */
    public static final Holder<ArmorMaterial> CAMOUFLAGE_MATERIAL;

    static {
        ArmorMaterial material = new ArmorMaterial(
                Map.of(
                        ArmorItem.Type.BOOTS, 1,
                        ArmorItem.Type.LEGGINGS, 2,
                        ArmorItem.Type.CHESTPLATE, 3,
                        ArmorItem.Type.HELMET, 1,
                        ArmorItem.Type.BODY, 5),
                15,
                SoundEvents.ARMOR_EQUIP_LEATHER,
                () -> Ingredient.of(Items.LEATHER),
                List.of(new ArmorMaterial.Layer(ResourceLocation.withDefaultNamespace("leather"), "", true)),
                0.0F,
                0.0F);
        Registry.register(BuiltInRegistries.ARMOR_MATERIAL, PMReference.id("camouflage"), material);
        CAMOUFLAGE_MATERIAL = BuiltInRegistries.ARMOR_MATERIAL.wrapAsHolder(material);
    }

    /** {@code camouflage_dye} — dropped by the Chameleon. */
    public static final RegistryHolder<Item> CAMOUFLAGE_DYE = PMRegistries.registerItem(
            "camouflage_dye", properties -> new ItemCamouflageDye(properties));

    /** {@code camouflage_helmet}. */
    public static final RegistryHolder<Item> CAMOUFLAGE_HELMET = PMRegistries.registerItem(
            "camouflage_helmet", properties -> new ItemCamouflageArmor(CAMOUFLAGE_MATERIAL, ArmorItem.Type.HELMET, properties));

    /** {@code camouflage_chestplate}. */
    public static final RegistryHolder<Item> CAMOUFLAGE_CHEST = PMRegistries.registerItem(
            "camouflage_chestplate", properties -> new ItemCamouflageArmor(CAMOUFLAGE_MATERIAL, ArmorItem.Type.CHESTPLATE, properties));

    /** {@code camouflage_boots}. */
    public static final RegistryHolder<Item> CAMOUFLAGE_BOOTS = PMRegistries.registerItem(
            "camouflage_boots", properties -> new ItemCamouflageArmor(CAMOUFLAGE_MATERIAL, ArmorItem.Type.BOOTS, properties));

    /** {@code camouflage_leggings}. */
    public static final RegistryHolder<Item> CAMOUFLAGE_LEGS = PMRegistries.registerItem(
            "camouflage_leggings", properties -> new ItemCamouflageArmor(CAMOUFLAGE_MATERIAL, ArmorItem.Type.LEGGINGS, properties));

    /** {@code dodo} — raw meat, dropped by the Dodo. */
    public static final RegistryHolder<Item> RAW_DODO = PMRegistries.registerItem(
            "dodo", properties -> new ItemPrimitiveFood(properties.food(
                    new FoodProperties.Builder()
                            .nutrition(4)
                            .saturationModifier(1.2F)
                            .effect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F)
                            .build())));

    /** {@code cooked_dodo}. */
    public static final RegistryHolder<Item> COOKED_DODO = PMRegistries.registerItem(
            "cooked_dodo", properties -> new ItemPrimitiveFood(properties.food(
                    new FoodProperties.Builder()
                            .nutrition(8)
                            .saturationModifier(2.4F)
                            .build())));

    /** {@code dodo_egg} — thrown to spawn a Dodo. */
    public static final RegistryHolder<Item> DODO_EGG = PMRegistries.registerItem(
            "dodo_egg", properties -> new ItemPrimitiveEgg(properties.stacksTo(16), () -> PMEntities.DODO.get(), 8, false));

    /** {@code spider_egg} — thrown to spawn a Baby Spider. */
    public static final RegistryHolder<Item> SPIDER_EGG = PMRegistries.registerItem(
            "spider_egg", properties -> new ItemPrimitiveEgg(properties.stacksTo(16), null, 1, true));

    /** {@code mysteryegg1} — spawns a Festive Creeper, glinting. */
    public static final RegistryHolder<Item> MYSTERYEGG1 = PMRegistries.registerItem(
            "mysteryegg1", properties -> new ItemPrimitiveEgg(properties.stacksTo(16), () -> PMEntities.FESTIVE_CREEPER.get(), 1, false, true));

    /** {@code mysteryegg2} — spawns a Support Creeper, glinting. */
    public static final RegistryHolder<Item> MYSTERYEGG2 = PMRegistries.registerItem(
            "mysteryegg2", properties -> new ItemPrimitiveEgg(properties.stacksTo(16), () -> PMEntities.SUPPORT_CREEPER.get(), 1, false, true));

    /** {@code mysteryegg3} — spawns a Rocket Creeper, glinting. */
    public static final RegistryHolder<Item> MYSTERYEGG3 = PMRegistries.registerItem(
            "mysteryegg3", properties -> new ItemPrimitiveEgg(properties.stacksTo(16), () -> PMEntities.ROCKET_CREEPER.get(), 1, false, true));

    /** {@code mimic_orb} — turns an empty chest into a Mimic. */
    public static final RegistryHolder<Item> MIMIC_ORB = PMRegistries.registerItem(
            "mimic_orb", properties -> new ItemMimicOrb(properties));

    /** {@code goblin_mace}. */
    public static final RegistryHolder<Item> GOBLIN_MACE = PMRegistries.registerItem(
            "goblin_mace", properties -> new ItemGoblinMace(properties));

    /** {@code wonder_sap} — held by the Grove Sprite. */
    public static final RegistryHolder<Item> WONDER_SAP = PMRegistries.registerItem(
            "wonder_sap", properties -> new ItemGroveSpriteSap(properties));

    /** {@code spider_eggshell}. */
    public static final RegistryHolder<Item> SPIDER_EGGSHELL = PMRegistries.registerItem(
            "spider_eggshell", properties -> new ItemSpiderEggshell(properties));

    private PMItems() {}

    /** Forces class initialisation so the entries above are registered. */
    public static void register() {}
}

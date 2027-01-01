// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to NeoForge 1.21.1).
package com.skd.primitivemenagerie.gametest;

import com.skd.primitivemenagerie.PrimitiveMenagerie;
import com.skd.primitivemenagerie.core.PMEntities;
import com.skd.primitivemenagerie.entity.monster.EnchantedBook;
import com.skd.primitivemenagerie.entity.monster.HauntedTool;
import com.skd.primitivemenagerie.entity.monster.TreasureSlime;
import com.skd.primitivemenagerie.entity.monster.Trollager;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/**
 * Death tests for the creatures that disable the vanilla loot table and rely on
 * {@code dropCustomDeathLoot}. They guard against the null default loot table crash, and check the
 * custom item drop of the Haunted Tool and the Treasure Slime.
 *
 * @author Daveyx0
 */
@GameTestHolder(PrimitiveMenagerie.MODID)
@PrefixGameTestTemplate(false)
public class PMEntityLootGameTests {

    @GameTest(template = "empty")
    public static void hauntedToolDeathDropsHeldItem(GameTestHelper helper) {
        HauntedTool hauntedTool = helper.spawn(PMEntities.HAUNTED_TOOL.get(), 0, 0, 0);
        hauntedTool.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.IRON_SWORD));
        hauntedTool.kill();
        helper.assertItemEntityPresent(Items.IRON_SWORD, new BlockPos(0, 0, 0), 4.0D);
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void enchantedBookDeathDoesNotCrash(GameTestHelper helper) {
        EnchantedBook enchantedBook = helper.spawn(PMEntities.BEWITCHED_TOME.get(), 0, 0, 0);
        enchantedBook.kill();
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void treasureSlimeDeathDropsHeldItem(GameTestHelper helper) {
        TreasureSlime treasureSlime = helper.spawn(PMEntities.TREASURE_SLIME.get(), 0, 0, 0);
        treasureSlime.setSize(1, true);
        treasureSlime.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.GOLD_INGOT));
        treasureSlime.kill();
        helper.assertItemEntityPresent(Items.GOLD_INGOT, new BlockPos(0, 0, 0), 4.0D);
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void trollagerDeathDoesNotCrash(GameTestHelper helper) {
        Trollager trollager = helper.spawn(PMEntities.TROLLAGER.get(), 0, 0, 0);
        trollager.kill();
        helper.succeed();
    }
}

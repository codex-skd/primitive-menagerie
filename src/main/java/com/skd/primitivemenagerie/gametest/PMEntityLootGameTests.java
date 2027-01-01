// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to NeoForge 1.21.1).
package com.skd.primitivemenagerie.gametest;

import java.util.List;
import java.util.function.Consumer;

import com.skd.primitivemenagerie.PrimitiveMenagerie;
import com.skd.primitivemenagerie.core.PMEntities;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.monster.EnchantedBook;
import com.skd.primitivemenagerie.entity.monster.HauntedTool;
import com.skd.primitivemenagerie.entity.monster.TreasureSlime;
import com.skd.primitivemenagerie.entity.monster.Trollager;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Death tests for the creatures that disable the vanilla loot table and rely on
 * {@code dropCustomDeathLoot}. They guard against the null default loot table crash, and check the
 * custom item drop of the Haunted Tool and the Treasure Slime.
 *
 * <p>Since 26.3 game tests are registry based: the test functions are registered in the
 * {@code test_function} registry and the instances are added through {@link RegisterGameTestsEvent}.</p>
 *
 * @author Daveyx0
 */
public final class PMEntityLootGameTests {

    private static final DeferredRegister<Consumer<GameTestHelper>> TEST_FUNCTIONS =
            DeferredRegister.create(BuiltInRegistries.TEST_FUNCTION, PrimitiveMenagerie.MODID);

    private static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> HAUNTED_TOOL_FUNCTION =
            TEST_FUNCTIONS.register("haunted_tool_death_drops_held_item", () -> PMEntityLootGameTests::hauntedToolDeathDropsHeldItem);
    private static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> ENCHANTED_BOOK_FUNCTION =
            TEST_FUNCTIONS.register("enchanted_book_death_does_not_crash", () -> PMEntityLootGameTests::enchantedBookDeathDoesNotCrash);
    private static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> TREASURE_SLIME_FUNCTION =
            TEST_FUNCTIONS.register("treasure_slime_death_drops_held_item", () -> PMEntityLootGameTests::treasureSlimeDeathDropsHeldItem);
    private static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> TROLLAGER_FUNCTION =
            TEST_FUNCTIONS.register("trollager_death_does_not_crash", () -> PMEntityLootGameTests::trollagerDeathDoesNotCrash);

    private PMEntityLootGameTests() {}

    /** Registers the test functions and the game test instances on the mod event bus. */
    public static void register(IEventBus modEventBus) {
        TEST_FUNCTIONS.register(modEventBus);
        modEventBus.addListener(PMEntityLootGameTests::onRegisterGameTests);
    }

    private static void onRegisterGameTests(RegisterGameTestsEvent event) {
        var environment = event.registerEnvironment(PMReference.id("default"), new TestEnvironmentDefinition.AllOf(List.of()));

        register(event, environment, "haunted_tool_death_drops_held_item", HAUNTED_TOOL_FUNCTION);
        register(event, environment, "enchanted_book_death_does_not_crash", ENCHANTED_BOOK_FUNCTION);
        register(event, environment, "treasure_slime_death_drops_held_item", TREASURE_SLIME_FUNCTION);
        register(event, environment, "trollager_death_does_not_crash", TROLLAGER_FUNCTION);
    }

    private static void register(RegisterGameTestsEvent event,
            net.minecraft.core.Holder<TestEnvironmentDefinition<?>> environment, String name,
            DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> function) {
        TestData<net.minecraft.core.Holder<TestEnvironmentDefinition<?>>> data =
                new TestData<>(environment, PMReference.id("empty"), 100, 0, true);
        ResourceKey<Consumer<GameTestHelper>> functionKey =
                ResourceKey.create(Registries.TEST_FUNCTION, PMReference.id(name));
        event.registerTest(PMReference.id(name), new FunctionGameTestInstance(functionKey, data));
    }

    public static void hauntedToolDeathDropsHeldItem(GameTestHelper helper) {
        HauntedTool hauntedTool = helper.spawn(PMEntities.HAUNTED_TOOL.get(), 0, 0, 0, EntitySpawnReason.COMMAND);
        hauntedTool.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.IRON_SWORD));
        helper.kill(hauntedTool);
        helper.assertItemEntityPresent(Items.IRON_SWORD, new BlockPos(0, 0, 0), 4.0D);
        helper.succeed();
    }

    public static void enchantedBookDeathDoesNotCrash(GameTestHelper helper) {
        EnchantedBook enchantedBook = helper.spawn(PMEntities.BEWITCHED_TOME.get(), 0, 0, 0, EntitySpawnReason.COMMAND);
        helper.kill(enchantedBook);
        helper.succeed();
    }

    public static void treasureSlimeDeathDropsHeldItem(GameTestHelper helper) {
        TreasureSlime treasureSlime = helper.spawn(PMEntities.TREASURE_SLIME.get(), 0, 0, 0, EntitySpawnReason.COMMAND);
        treasureSlime.setSize(1, true);
        treasureSlime.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.GOLD_INGOT));
        helper.kill(treasureSlime);
        helper.assertItemEntityPresent(Items.GOLD_INGOT, new BlockPos(0, 0, 0), 4.0D);
        helper.succeed();
    }

    public static void trollagerDeathDoesNotCrash(GameTestHelper helper) {
        Trollager trollager = helper.spawn(PMEntities.TROLLAGER.get(), 0, 0, 0, EntitySpawnReason.COMMAND);
        helper.kill(trollager);
        helper.succeed();
    }
}

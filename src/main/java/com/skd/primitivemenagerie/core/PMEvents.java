// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 26.1.2).
package com.skd.primitivemenagerie.core;

import java.util.ArrayList;
import java.util.List;

import com.skd.primitivemenagerie.config.PMConfig;
import com.skd.primitivemenagerie.entity.monster.Goblin;
import com.skd.primitivemenagerie.entity.monster.Harpy;
import com.skd.primitivemenagerie.entity.monster.HauntedTool;
import com.skd.primitivemenagerie.entity.monster.Mimic;
import com.skd.primitivemenagerie.entity.monster.RocketCreeper;
import com.skd.primitivemenagerie.entity.monster.SkeletonWarrior;
import com.skd.primitivemenagerie.entity.passive.Sheepman;
import com.skd.primitivemenagerie.item.ItemCamouflageArmor;
import com.skd.primitivemenagerie.item.ItemGoblinMace;
import com.skd.primitivemenagerie.item.ItemMimicOrb;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.illager.AbstractIllager;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Game events of the mod, replacing the original {@code PrimitiveMobsEvents}. Every handler that the
 * ported entities and items need is ported here, using Fabric API callbacks where available and
 * mixins (see the {@code mixin} package) for the events Fabric has no callback for.
 *
 * @author Daveyx0
 */
public final class PMEvents {

    private static final int FULL_CAMOUFLAGE_DISTANCE = 6;
    private static final EquipmentSlot[] ARMOR_SLOTS = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST,
            EquipmentSlot.LEGS, EquipmentSlot.FEET
    };

    private PMEvents() {}

    /** Registers the handlers on the Fabric event buses. */
    public static void register() {
        ServerEntityEvents.ENTITY_LOAD.register(PMEvents::onEntityJoinLevel);
        AttackBlockCallback.EVENT.register(PMEvents::onLeftClickBlock);
        UseBlockCallback.EVENT.register(PMEvents::onRightClickBlock);
        ServerLivingEntityEvents.ALLOW_DAMAGE.register(PMEvents::onLivingIncomingDamage);
        // LivingChangeTargetEvent, LivingFallEvent and EntityMountEvent have no Fabric API
        // equivalent; MobTargetMixin, LivingEntityFallMixin and EntityStopRidingMixin handle them.
        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> onPlayerLoggedOut(handler.player));

        // Fabric replacement of data/primitive_menagerie/neoforge/biome_modifier/add_mimic_chests.json.
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                GenerationStep.Decoration.UNDERGROUND_DECORATION,
                ResourceKey.create(Registries.PLACED_FEATURE, PMReference.id("mimic_chest")));
    }

    // ---------------------------------------------------------------------------------------------
    // Entity join: disabled mobs and villager profession cleanup
    // ---------------------------------------------------------------------------------------------
    private static void onEntityJoinLevel(Entity entity, ServerLevel level) {
        removeWhenDisabled(entity);

        if (entity instanceof Villager villager && !(villager instanceof Sheepman)
                && !(villager instanceof com.skd.primitivemenagerie.entity.passive.LostMiner)
                && !(villager instanceof com.skd.primitivemenagerie.entity.passive.TravelingMerchant)) {
            var profession = villager.getVillagerData().profession().value();

            if (profession == PMVillagerProfessions.MINER.get()
                    || profession == PMVillagerProfessions.MERCHANT.get()
                    || profession == PMVillagerProfessions.FAKE_MERCHANT.get()
                    || profession == PMVillagerProfessions.SHEEPMAN_SCAVENGER.get()
                    || profession == PMVillagerProfessions.SHEEPMAN_ALCHEMIST.get()
                    || profession == PMVillagerProfessions.SHEEPMAN_THIEF.get()) {
                // Replace the profession with a plain one, matching the original replaceVillager().
                villager.setVillagerData(villager.getVillagerData()
                        .withProfession(net.minecraft.core.registries.BuiltInRegistries.VILLAGER_PROFESSION
                                .getOrThrow(net.minecraft.world.entity.npc.villager.VillagerProfession.NONE))
                        .withLevel(1));
            }
        }
    }

    /** Discards a ported entity whose mob enable flag is off, mirroring {@code removeWhenDisabled}. */
    private static void removeWhenDisabled(Entity entity) {
        if (!(entity instanceof Mob) || entity.level().isClientSide()) {
            return;
        }

        EntityType<?> type = entity.getType();
        boolean disabled = (type == PMEntities.CHAMELEON.get() && !PMConfig.getEnableChameleon())
                || (type == PMEntities.TREASURE_SLIME.get() && !PMConfig.getEnableTreasureSlime())
                || (type == PMEntities.HAUNTED_TOOL.get() && !PMConfig.getEnableHauntedTool())
                || (type == PMEntities.GROVE_SPRITE.get() && !PMConfig.getEnableGroveSprite())
                || (type == PMEntities.BEWITCHED_TOME.get() && !PMConfig.getEnableEnchantedBook())
                || (type == PMEntities.FILCH_LIZARD.get() && !PMConfig.getEnableFilchLizard())
                || (type == PMEntities.BRAIN_SLIME.get() && !PMConfig.getEnableBrainSlime())
                || (type == PMEntities.ROCKET_CREEPER.get() && !PMConfig.getEnableRocketCreeper())
                || (type == PMEntities.FESTIVE_CREEPER.get() && !PMConfig.getEnableFestiveCreeper())
                || (type == PMEntities.SUPPORT_CREEPER.get() && !PMConfig.getEnableSupportCreeper())
                || (type == PMEntities.SKELETON_WARRIOR.get() && !PMConfig.getEnableSkeletonWarrior())
                || (type == PMEntities.BLAZING_JUGGERNAUT.get() && !PMConfig.getEnableBlazingJuggernaut())
                || (type == PMEntities.LILY_LURKER.get() && !PMConfig.getEnableLilyLurker())
                || (type == PMEntities.MOTHER_SPIDER.get() && !PMConfig.getEnableSpiderFamily())
                || (type == PMEntities.BABY_SPIDER.get() && !PMConfig.getEnableSpiderFamily())
                || (type == PMEntities.TROLLAGER.get() && !PMConfig.getEnableTrollager())
                || (type == PMEntities.LOST_MINER.get() && !PMConfig.getEnableLostMiner())
                || (type == PMEntities.TRAVELING_MERCHANT.get() && !PMConfig.getEnableMerchant())
                || (type == PMEntities.DODO.get() && !PMConfig.getEnableDodo())
                || (type == PMEntities.MIMIC.get() && !PMConfig.getEnableMimic())
                || (type == PMEntities.SHEEPMAN.get() && !PMConfig.getEnableSheepman())
                || (type == PMEntities.GOBLIN.get() && !PMConfig.getEnableGoblin())
                || (type == PMEntities.HARPY.get() && !PMConfig.getEnableHarpy())
                || (type == PMEntities.FLAME_SPEWER.get() && !PMConfig.getEnableFlameSpewer())
                || (type == PMEntities.VOID_EYE.get() && !PMConfig.getEnableVoidWatcher());

        if (disabled) {
            entity.discard();
        }
    }

    // ---------------------------------------------------------------------------------------------
    // Mimic orb and mimic chest interaction
    // ---------------------------------------------------------------------------------------------
    private static InteractionResult onLeftClickBlock(Player player, Level level, InteractionHand hand, BlockPos pos, Direction direction) {
        if (level.isClientSide() || !player.isCreative()) {
            return InteractionResult.PASS;
        }

        ChestBlockEntity chest = getSingleChest(level, pos);

        if (chest == null || !chest.isEmpty() || chest.getLootTable() != null) {
            return InteractionResult.PASS;
        }

        if (player.getMainHandItem().getItem() instanceof ItemMimicOrb) {
            chest.setLootTable(PMLootTables.key(PMLootTables.MIMIC_UNOPENED));
            chest.setLootTableSeed(level.getRandom().nextLong());
            ((ServerLevel) level).sendParticles(net.minecraft.core.particles.ParticleTypes.SMOKE,
                    pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, 10, 0.1D, 0.1D, 0.1D, 0.01D);
            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }

    private static InteractionResult onRightClickBlock(Player player, Level level, InteractionHand hand, BlockHitResult hitResult) {
        if (level.isClientSide()) {
            return InteractionResult.PASS;
        }

        BlockPos pos = hitResult.getBlockPos();
        ChestBlockEntity chest = getSingleChest(level, pos);

        if (chest == null) {
            return InteractionResult.PASS;
        }

        var lootTable = chest.getLootTable();

        if (lootTable != null && (lootTable.identifier().equals(PMLootTables.MIMIC_UNOPENED)
                || lootTable.identifier().equals(PMLootTables.MIMIC_GUARANTEED))) {
            resolveMimicChest(player, level, pos, chest,
                    lootTable.identifier().equals(PMLootTables.MIMIC_GUARANTEED));
            return InteractionResult.SUCCESS;
        }

        // Mark an empty chest with the mimic orb.
        if (lootTable == null && chest.isEmpty() && player.getMainHandItem().getItem() instanceof ItemMimicOrb) {
            chest.setLootTable(PMLootTables.key(PMLootTables.MIMIC_GUARANTEED));
            chest.setLootTableSeed(level.getRandom().nextLong());

            if (!player.getAbilities().instabuild) {
                player.getMainHandItem().shrink(1);
            }

            ((ServerLevel) level).sendParticles(net.minecraft.core.particles.ParticleTypes.CLOUD,
                    pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, 10, 0.1D, 0.1D, 0.1D, 0.0D);
            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }

    /** Resolves a marker chest: spawn a mimic, spawn a trap or turn it into a treasure chest. */
    private static void resolveMimicChest(Player player, Level level, BlockPos pos, ChestBlockEntity chest, boolean guaranteed) {
        int chance = level.getRandom().nextInt(3);
        boolean spawnMimic = guaranteed || chance == 0;
        boolean trap = chance == 1;

        if (spawnMimic) {
            Mimic mimic = PMEntities.MIMIC.get().create(level, net.minecraft.world.entity.EntitySpawnReason.MOB_SUMMONED);

            if (mimic != null) {
                mimic.snapTo(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, 180.0F, 0.0F);
                mimic.setChest(level.getBlockState(pos));
                level.addFreshEntity(mimic);

                if (!guaranteed && level.getRandom().nextInt(10) == 0) {
                    mimic.setToExplode();
                }
            }

            level.removeBlock(pos, false);
            ((ServerLevel) level).sendParticles(net.minecraft.core.particles.ParticleTypes.CLOUD,
                    pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, 10, 0.1D, 0.1D, 0.1D, 0.0D);
        } else if (trap) {
            int option = level.getRandom().nextInt(4);

            if (option == 0) {
                SkeletonWarrior skeleton = PMEntities.SKELETON_WARRIOR.get().create(level, net.minecraft.world.entity.EntitySpawnReason.MOB_SUMMONED);

                if (skeleton != null) {
                    skeleton.snapTo(pos.getX() + 0.5D, pos.getY() + 1.0D, pos.getZ() + 0.5D, 180.0F, 0.0F);
                    level.addFreshEntity(skeleton);
                }
            } else if (option == 1) {
                for (int i = 0; i < 3; i++) {
                    var bat = net.minecraft.world.entity.EntityType.BAT.create(level, net.minecraft.world.entity.EntitySpawnReason.MOB_SUMMONED);

                    if (bat != null) {
                        bat.snapTo(pos.getX() + 0.5D, pos.getY() + 1.0D, pos.getZ() + 0.5D, 180.0F, 0.0F);
                        level.addFreshEntity(bat);
                    }
                }
            } else {
                HauntedTool tool = PMEntities.HAUNTED_TOOL.get().create(level, net.minecraft.world.entity.EntitySpawnReason.MOB_SUMMONED);

                if (tool != null) {
                    tool.snapTo(pos.getX() + 0.5D, pos.getY() + 1.0D, pos.getZ() + 0.5D, 180.0F, 0.0F);
                    level.addFreshEntity(tool);
                }
            }

            chest.setLootTable(PMLootTables.key(PMLootTables.MIMIC_TRAP));
            chest.setLootTableSeed(level.getRandom().nextLong());
            ((ServerLevel) level).sendParticles(net.minecraft.core.particles.ParticleTypes.CLOUD,
                    pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, 10, 0.1D, 0.1D, 0.1D, 0.0D);
        } else {
            chest.setLootTable(PMLootTables.key(PMLootTables.MIMIC_TREASURE));
            chest.setLootTableSeed(level.getRandom().nextLong());
        }
    }

    /** @return the chest at the position, or null if it is missing or part of a double chest */
    private static ChestBlockEntity getSingleChest(Level level, BlockPos pos) {
        if (!(level.getBlockEntity(pos) instanceof ChestBlockEntity chest)) {
            return null;
        }

        if (!(level.getBlockState(pos).getBlock() instanceof ChestBlock)) {
            return null;
        }

        for (Direction direction : Direction.Plane.HORIZONTAL) {
            if (level.getBlockState(pos.relative(direction)).getBlock() instanceof ChestBlock) {
                return null;
            }
        }

        return chest;
    }

    // ---------------------------------------------------------------------------------------------
    // Goblin mace armor damage
    // ---------------------------------------------------------------------------------------------
    private static boolean onLivingIncomingDamage(LivingEntity victim, DamageSource source, float amount) {
        if (!(source.getEntity() instanceof LivingEntity attacker)) {
            return true;
        }

        if (!(attacker.getMainHandItem().getItem() instanceof ItemGoblinMace)) {
            return true;
        }

        List<ItemStack> damageableArmor = new ArrayList<>();

        for (EquipmentSlot armorSlot : ARMOR_SLOTS) {
            ItemStack piece = victim.getItemBySlot(armorSlot);
            if (!piece.isEmpty() && piece.isDamageableItem()) {
                damageableArmor.add(piece);
            }
        }

        if (!damageableArmor.isEmpty()) {
            ItemStack target = damageableArmor.get(victim.getRandom().nextInt(damageableArmor.size()));
            target.hurtAndBreak((int) (target.getMaxDamage() * ItemGoblinMace.damagePercentage), victim, EquipmentSlot.CHEST);
        }

        return true;
    }

    // ---------------------------------------------------------------------------------------------
    // Targeting: sheepman immunity and full camouflage armor
    // ---------------------------------------------------------------------------------------------
    /** Applies the old {@code LivingChangeTargetEvent} filter to a proposed mob target. */
    public static LivingEntity filterTarget(LivingEntity entity, LivingEntity newTarget) {
        if (newTarget instanceof Sheepman && isSheepmanHater(entity)) {
            return null;
        }

        if (newTarget instanceof Player player && entity instanceof Mob
                && hasFullCamouflageArmor(player) && entity.distanceToSqr(player) > FULL_CAMOUFLAGE_DISTANCE * FULL_CAMOUFLAGE_DISTANCE) {
            return null;
        }

        return newTarget;
    }

    private static boolean isSheepmanHater(LivingEntity entity) {
        return entity instanceof Zombie || entity instanceof AbstractIllager || entity instanceof Goblin;
    }

    /** @return whether the player wears a full set of camouflage armor */
    public static boolean hasFullCamouflageArmor(Player player) {
        int pieces = 0;

        for (EquipmentSlot armorSlot : ARMOR_SLOTS) {
            ItemStack stack = player.getItemBySlot(armorSlot);
            if (stack.getItem() instanceof ItemCamouflageArmor) {
                pieces++;
            }
        }

        return pieces == 4;
    }

    // ---------------------------------------------------------------------------------------------
    // Player logout: drop passengers
    // ---------------------------------------------------------------------------------------------
    private static void onPlayerLoggedOut(Player player) {
        if (player.isPassenger()) {
            player.removeVehicle();
        }

        player.ejectPassengers();
    }
}

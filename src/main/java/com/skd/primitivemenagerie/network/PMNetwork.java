// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to NeoForge 1.21.1).
package com.skd.primitivemenagerie.network;

import java.util.UUID;

import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.monster.BabySpider;
import com.skd.primitivemenagerie.entity.monster.VoidEye;
import com.skd.primitivemenagerie.entity.passive.GroveSprite;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.SimpleChannel;

/**
 * Network registry of the mod, replacing the original {@code PrimitiveMobsMessageRegistry}. Every
 * message of the original is ported as a {@link net.minecraft.network.protocol.common.custom.CustomPacketPayload}
 * and registered on a Forge {@link SimpleChannel}.
 *
 * @author Daveyx0
 */
public final class PMNetwork {

    private static final String VERSION = "1";

    private static final SimpleChannel CHANNEL = ChannelBuilder
            .named(ResourceLocation.fromNamespaceAndPath(PMReference.MODID, "main"))
            .networkProtocolVersion(Integer.parseInt(VERSION))
            .simpleChannel();

    private static boolean initialized = false;

    private PMNetwork() {}

    /** Registers the payload listeners on the mod event bus. */
    public static void register(IEventBus modEventBus) {
        modEventBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(PMNetwork::init));
    }

    private static void init() {
        if (initialized) {
            return;
        }

        initialized = true;

        CHANNEL.messageBuilder(PrimitiveColorPayload.class, NetworkDirection.PLAY_TO_SERVER)
                .encoder((payload, buffer) -> {
                    buffer.writeVarInt(payload.color());
                    buffer.writeVarInt(payload.slot());
                    buffer.writeUtf(payload.id().toString());
                })
                .decoder(buffer -> new PrimitiveColorPayload(buffer.readVarInt(), buffer.readVarInt(),
                        UUID.fromString(buffer.readUtf())))
                .consumerMainThread((payload, context) -> handlePrimitiveColor(payload, context.getSender()))
                .add();

        CHANNEL.messageBuilder(PrimitiveColorSapPayload.class, NetworkDirection.PLAY_TO_SERVER)
                .encoder((payload, buffer) -> {
                    buffer.writeVarInt(payload.color());
                    buffer.writeUtf(payload.id().toString());
                })
                .decoder(buffer -> new PrimitiveColorSapPayload(buffer.readVarInt(), UUID.fromString(buffer.readUtf())))
                .consumerMainThread((payload, context) -> handlePrimitiveColorSap(payload, context.getSender()))
                .add();

        CHANNEL.messageBuilder(PrimitiveJumpingPayload.class, NetworkDirection.PLAY_TO_SERVER)
                .encoder((payload, buffer) -> buffer.writeUtf(payload.id().toString()))
                .decoder(buffer -> new PrimitiveJumpingPayload(UUID.fromString(buffer.readUtf())))
                .consumerMainThread((payload, context) -> handlePrimitiveJumping(payload, context.getSender()))
                .add();

        CHANNEL.messageBuilder(TeleportEyePayload.class, NetworkDirection.PLAY_TO_SERVER)
                .encoder((payload, buffer) -> {
                    buffer.writeBoolean(payload.teleport());
                    buffer.writeUtf(payload.id().toString());
                })
                .decoder(buffer -> new TeleportEyePayload(buffer.readBoolean(), UUID.fromString(buffer.readUtf())))
                .consumerMainThread((payload, context) -> handleTeleportEye(payload, context.getSender()))
                .add();

        CHANNEL.build();
    }

    /** Sends a clientbound message to the server from the client thread. */
    public static void sendToServer(Object payload) {
        CHANNEL.send(payload, PacketDistributor.SERVER.noArg());
    }

    private static void handlePrimitiveColor(PrimitiveColorPayload payload, Player player) {
        Entity entity = getEntity(payload.id(), player);

        if (entity == null) {
            entity = player;
        }

        int slotId = payload.slot();

        if (slotId < 0 || slotId >= net.minecraft.world.entity.EquipmentSlot.values().length) {
            return;
        }

        net.minecraft.world.entity.EquipmentSlot slot = net.minecraft.world.entity.EquipmentSlot.values()[slotId];

        if (entity instanceof net.minecraft.world.entity.LivingEntity living) {
            net.minecraft.world.item.ItemStack stack = living.getItemBySlot(slot);

            if (stack.getItem() instanceof com.skd.primitivemenagerie.item.ItemCamouflageArmor) {
                com.skd.primitivemenagerie.item.ItemCamouflageArmor.setColor(stack, payload.color());
            }
        }
    }

    private static void handlePrimitiveColorSap(PrimitiveColorSapPayload payload, Player player) {
        Entity entity = getEntity(payload.id(), player);

        if (entity instanceof GroveSprite sprite) {
            sprite.setSapColor(payload.color());
        }
    }

    private static void handlePrimitiveJumping(PrimitiveJumpingPayload payload, Player player) {
        Entity entity = getEntity(payload.id(), player);

        if (entity instanceof Player ridingPlayer && ridingPlayer.getVehicle() instanceof BabySpider spider) {
            spider.setIsJumping(true);
        }
    }

    private static void handleTeleportEye(TeleportEyePayload payload, Player player) {
        Entity entity = getEntity(payload.id(), player);

        if (entity instanceof VoidEye eye) {
            eye.setTeleports(payload.teleport());
        }
    }

    /** Resolves an entity by uuid using the level of the sending player. */
    private static Entity getEntity(java.util.UUID id, Player player) {
        if (player instanceof ServerPlayer serverPlayer && serverPlayer.level() instanceof ServerLevel serverLevel) {
            return serverLevel.getEntity(id);
        }

        return null;
    }

    /** @return the network version string of the mod (used for the payload registrar) */
    public static String version() {
        return VERSION;
    }
}

// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 1.21.1).
package com.skd.primitivemenagerie.network;

import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.monster.BabySpider;
import com.skd.primitivemenagerie.entity.monster.VoidEye;
import com.skd.primitivemenagerie.entity.passive.GroveSprite;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

/**
 * Network registry of the mod, replacing the original {@code PrimitiveMobsMessageRegistry}. Every
 * message of the original is ported as a {@link CustomPacketPayload} and registered through
 * Fabric's payload registry.
 *
 * @author Daveyx0
 */
public final class PMNetwork {

    private static final String VERSION = "1";

    private PMNetwork() {}

    /** Registers the payload listeners. */
    public static void register() {
        // TODO(verify): Fabric API 0.116.17 payload registry method names (playC2S/playS2C).
        PayloadTypeRegistry.playC2S().register(PrimitiveColorPayload.TYPE, PrimitiveColorPayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(PrimitiveColorSapPayload.TYPE, PrimitiveColorSapPayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(PrimitiveJumpingPayload.TYPE, PrimitiveJumpingPayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(TeleportEyePayload.TYPE, TeleportEyePayload.STREAM_CODEC);

        ServerPlayNetworking.registerGlobalReceiver(PrimitiveColorPayload.TYPE,
                (payload, context) -> context.server().execute(() -> handlePrimitiveColor(payload, context.player())));
        ServerPlayNetworking.registerGlobalReceiver(PrimitiveColorSapPayload.TYPE,
                (payload, context) -> context.server().execute(() -> handlePrimitiveColorSap(payload, context.player())));
        ServerPlayNetworking.registerGlobalReceiver(PrimitiveJumpingPayload.TYPE,
                (payload, context) -> context.server().execute(() -> handlePrimitiveJumping(payload, context.player())));
        ServerPlayNetworking.registerGlobalReceiver(TeleportEyePayload.TYPE,
                (payload, context) -> context.server().execute(() -> handleTeleportEye(payload, context.player())));
    }

    /** Sends a serverbound message from the client thread. */
    public static void sendToServer(CustomPacketPayload payload) {
        ClientPlayNetworking.send(payload);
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

    /** @return the network version string of the mod */
    public static String version() {
        return VERSION;
    }
}

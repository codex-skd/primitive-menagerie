// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 1.21.1).
package com.skd.primitivemenagerie.client;

import com.skd.primitivemenagerie.client.models.ModelBlazingJuggernaut;
import com.skd.primitivemenagerie.client.models.ModelBrainSlime;
import com.skd.primitivemenagerie.client.models.ModelChameleon;
import com.skd.primitivemenagerie.client.models.ModelDodo;
import com.skd.primitivemenagerie.client.models.ModelEmpty;
import com.skd.primitivemenagerie.client.models.ModelEnchantedBook;
import com.skd.primitivemenagerie.client.models.ModelFilchLizard;
import com.skd.primitivemenagerie.client.models.ModelFlameSpewer;
import com.skd.primitivemenagerie.client.models.ModelGoblin;
import com.skd.primitivemenagerie.client.models.ModelGroveSprite;
import com.skd.primitivemenagerie.client.models.ModelHarpy;
import com.skd.primitivemenagerie.client.models.ModelLilyLurker;
import com.skd.primitivemenagerie.client.models.ModelLostMiner;
import com.skd.primitivemenagerie.client.models.ModelMimic;
import com.skd.primitivemenagerie.client.models.ModelPrimitiveCreeper;
import com.skd.primitivemenagerie.client.models.ModelSheepman;
import com.skd.primitivemenagerie.client.models.ModelSkeletonWarrior;
import com.skd.primitivemenagerie.client.models.ModelSpiderFamily;
import com.skd.primitivemenagerie.client.models.ModelTravelingMerchant;
import com.skd.primitivemenagerie.client.models.ModelTreasureSlime;
import com.skd.primitivemenagerie.client.models.ModelTrollager;
import com.skd.primitivemenagerie.client.models.ModelVoidEye;
import com.skd.primitivemenagerie.client.models.ModelYeti;
import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.RenderBabySpider;
import com.skd.primitivemenagerie.client.renderer.RenderBlazingJuggernaut;
import com.skd.primitivemenagerie.client.renderer.RenderBrainSlime;
import com.skd.primitivemenagerie.client.renderer.RenderChameleon;
import com.skd.primitivemenagerie.client.renderer.RenderDodo;
import com.skd.primitivemenagerie.client.renderer.RenderEnchantedBook;
import com.skd.primitivemenagerie.client.renderer.RenderFilchLizard;
import com.skd.primitivemenagerie.client.renderer.RenderFlameSpewer;
import com.skd.primitivemenagerie.client.renderer.RenderFlyingItem;
import com.skd.primitivemenagerie.client.renderer.RenderGoblin;
import com.skd.primitivemenagerie.client.renderer.RenderGroveSprite;
import com.skd.primitivemenagerie.client.renderer.RenderHarpy;
import com.skd.primitivemenagerie.client.renderer.RenderHauntedTool;
import com.skd.primitivemenagerie.client.renderer.RenderLilyLurker;
import com.skd.primitivemenagerie.client.renderer.RenderLostMiner;
import com.skd.primitivemenagerie.client.renderer.RenderMimic;
import com.skd.primitivemenagerie.client.renderer.RenderMotherSpider;
import com.skd.primitivemenagerie.client.renderer.RenderPrimitiveCreeper;
import com.skd.primitivemenagerie.client.renderer.RenderPrimitiveTNTPrimed;
import com.skd.primitivemenagerie.client.renderer.RenderSheepman;
import com.skd.primitivemenagerie.client.renderer.RenderSkeletonWarrior;
import com.skd.primitivemenagerie.client.renderer.RenderThrownBlock;
import com.skd.primitivemenagerie.client.renderer.RenderTravelingMerchant;
import com.skd.primitivemenagerie.client.renderer.RenderTreasureSlime;
import com.skd.primitivemenagerie.client.renderer.RenderTrollager;
import com.skd.primitivemenagerie.client.renderer.RenderVoidEye;
import com.skd.primitivemenagerie.client.renderer.RenderYeti;
import com.skd.primitivemenagerie.core.PMEntities;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

/**
 * Client-only setup entrypoint. Registers every entity renderer and model layer definition of the
 * mod, the item tint sources and the client event handlers.
 *
 * @author Daveyx0
 */
public final class PMClientSetup implements ClientModInitializer {

    public PMClientSetup() {}

    @Override
    public void onInitializeClient() {
        register();
    }

    /** Registers the client renderers, model layers, tint sources and handlers. */
    public static void register() {
        registerRenderers();
        registerLayerDefinitions();
        PMItemColors.register();
        PMCamouflageHandler.register();
        PMClientEvents.register();
    }

    private static void registerRenderers() {
        EntityRendererRegistry.register(PMEntities.ROCKET_CREEPER.get(), context -> new RenderPrimitiveCreeper(context, PMModelLayers.ROCKET_CREEPER));
        EntityRendererRegistry.register(PMEntities.FESTIVE_CREEPER.get(), context -> new RenderPrimitiveCreeper(context, PMModelLayers.FESTIVE_CREEPER));
        EntityRendererRegistry.register(PMEntities.SUPPORT_CREEPER.get(), context -> new RenderPrimitiveCreeper(context, PMModelLayers.SUPPORT_CREEPER));
        EntityRendererRegistry.register(PMEntities.SKELETON_WARRIOR.get(), RenderSkeletonWarrior::new);
        EntityRendererRegistry.register(PMEntities.MOTHER_SPIDER.get(), RenderMotherSpider::new);
        EntityRendererRegistry.register(PMEntities.BABY_SPIDER.get(), RenderBabySpider::new);
        EntityRendererRegistry.register(PMEntities.GOBLIN.get(), RenderGoblin::new);
        EntityRendererRegistry.register(PMEntities.HARPY.get(), RenderHarpy::new);
        EntityRendererRegistry.register(PMEntities.TREASURE_SLIME.get(), RenderTreasureSlime::new);
        EntityRendererRegistry.register(PMEntities.BRAIN_SLIME.get(), RenderBrainSlime::new);
        EntityRendererRegistry.register(PMEntities.HAUNTED_TOOL.get(), RenderHauntedTool::new);
        EntityRendererRegistry.register(PMEntities.BEWITCHED_TOME.get(), RenderEnchantedBook::new);
        EntityRendererRegistry.register(PMEntities.BLAZING_JUGGERNAUT.get(), RenderBlazingJuggernaut::new);
        EntityRendererRegistry.register(PMEntities.LILY_LURKER.get(), RenderLilyLurker::new);
        EntityRendererRegistry.register(PMEntities.TROLLAGER.get(), RenderTrollager::new);
        EntityRendererRegistry.register(PMEntities.MIMIC.get(), RenderMimic::new);
        EntityRendererRegistry.register(PMEntities.FLAME_SPEWER.get(), RenderFlameSpewer::new);
        EntityRendererRegistry.register(PMEntities.VOID_EYE.get(), RenderVoidEye::new);
        EntityRendererRegistry.register(PMEntities.YETI.get(), RenderYeti::new);
        EntityRendererRegistry.register(PMEntities.CHAMELEON.get(), RenderChameleon::new);
        EntityRendererRegistry.register(PMEntities.DODO.get(), RenderDodo::new);
        EntityRendererRegistry.register(PMEntities.FILCH_LIZARD.get(), RenderFilchLizard::new);
        EntityRendererRegistry.register(PMEntities.GROVE_SPRITE.get(), RenderGroveSprite::new);
        EntityRendererRegistry.register(PMEntities.LOST_MINER.get(), RenderLostMiner::new);
        EntityRendererRegistry.register(PMEntities.SHEEPMAN.get(), RenderSheepman::new);
        EntityRendererRegistry.register(PMEntities.TRAVELING_MERCHANT.get(), RenderTravelingMerchant::new);
        EntityRendererRegistry.register(PMEntities.SPIDER_EGG.get(), ThrownItemRenderer::new);
        EntityRendererRegistry.register(PMEntities.PRIMITIVE_EGG.get(), RenderFlyingItem::new);
        EntityRendererRegistry.register(PMEntities.THROWN_BLOCK.get(), RenderThrownBlock::new);
        EntityRendererRegistry.register(PMEntities.PRIMITIVE_TNT_PRIMED.get(), RenderPrimitiveTNTPrimed::new);
        EntityRendererRegistry.register(PMEntities.FLAME_SPIT.get(), context -> new ThrownItemRenderer<>(context, 0.75F, true));
    }

    private static void registerLayerDefinitions() {
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.EMPTY, ModelEmpty::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.ROCKET_CREEPER, ModelPrimitiveCreeper::createRocketLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.FESTIVE_CREEPER, ModelPrimitiveCreeper::createFestiveLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.SUPPORT_CREEPER, ModelPrimitiveCreeper::createSupportLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.SPIDER_FAMILY, ModelSpiderFamily::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.BRAIN_SLIME, ModelBrainSlime::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.TREASURE_SLIME, ModelTreasureSlime::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.MIMIC, ModelMimic::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.ENCHANTED_BOOK, ModelEnchantedBook::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.VOID_EYE, ModelVoidEye::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.FLAME_SPEWER, ModelFlameSpewer::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.FLAME_SPEWER_LAVA, ModelFlameSpewer::createLavaLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.BLAZING_JUGGERNAUT, ModelBlazingJuggernaut::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.HARPY, ModelHarpy::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.LILY_LURKER, ModelLilyLurker::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.YETI, ModelYeti::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.GOBLIN, ModelGoblin::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.TROLLAGER, ModelTrollager::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.SHEEPMAN, ModelSheepman::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.GROVE_SPRITE, ModelGroveSprite::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.CHAMELEON, ModelChameleon::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.DODO, ModelDodo::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.FILCH_LIZARD, ModelFilchLizard::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.LOST_MINER, ModelLostMiner::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.TRAVELING_MERCHANT, ModelTravelingMerchant::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PMModelLayers.SKELETON_WARRIOR, ModelSkeletonWarrior::createBodyLayer);
    }
}

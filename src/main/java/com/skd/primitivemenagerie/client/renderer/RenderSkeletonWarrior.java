// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to NeoForge 1.21.1).
package com.skd.primitivemenagerie.client.renderer;

import com.skd.primitivemenagerie.client.models.PMModelLayers;
import com.skd.primitivemenagerie.client.renderer.layer.LayerHeldItemCustom;
import com.skd.primitivemenagerie.core.PMReference;
import com.skd.primitivemenagerie.entity.monster.SkeletonWarrior;

import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.monster.skeleton.SkeletonModel;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.state.SkeletonRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Skeleton Warrior renderer, ported from {@code RenderSkeletonWarrior}. Uses the custom skeleton
 * warrior mesh, the vanilla armour layers and the mod texture. The spawned leather helmet is kept
 * equipped but not drawn.
 *
 * @author Daveyx0
 */
public class RenderSkeletonWarrior extends HumanoidMobRenderer<SkeletonWarrior, SkeletonRenderState, SkeletonModel<SkeletonRenderState>> {

    private static final Identifier SKELETON_WARRIOR_TEXTURE =
            PMReference.id("textures/entity/skeletonwarrior/skeletonwarrior.png");

    public RenderSkeletonWarrior(EntityRendererProvider.Context context) {
        super(context, new SkeletonModel<>(context.bakeLayer(PMModelLayers.SKELETON_WARRIOR)), 0.5F);
        this.addLayer(new HumanoidArmorLayer<>(this,
                ArmorModelSet.bake(ModelLayers.SKELETON_ARMOR, context.getModelSet(), SkeletonModel::new),
                context.getEquipmentRenderer()));
        this.addLayer(new LayerHeldItemCustom<>(this));
    }

    @Override
    public SkeletonRenderState createRenderState() {
        return new SkeletonRenderState();
    }

    @Override
    public void extractRenderState(SkeletonWarrior entity, SkeletonRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.setRenderData(PMRenderStateData.ENTITY, entity);
        state.isAggressive = entity.isAggressive();
        state.isShaking = entity.isShaking();
        state.isHoldingBow = entity.getMainHandItem().is(Items.BOW);

        // The spawned leather helmet stays equipped but is not drawn over the bronze one.
        if (state.headEquipment.is(Items.LEATHER_HELMET)) {
            state.headEquipment = ItemStack.EMPTY;
        }
    }

    @Override
    public Identifier getTextureLocation(SkeletonRenderState state) {
        return SKELETON_WARRIOR_TEXTURE;
    }

    @Override
    protected boolean isShaking(SkeletonRenderState state) {
        return state.isShaking;
    }
}

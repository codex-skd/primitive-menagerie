// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.item;

import java.util.function.Consumer;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.Items;

/**
 * Goblin mace, ported from {@code ItemGoblinMace}. The original custom {@code ToolMaterial}
 * ({@code goblin_metal}: 400 uses, speed 6.0, damage 2.5, enchantability 10) is expressed as a
 * {@link ToolMaterial}. The extra armor damage is applied by the goblin mace interaction handler.
 *
 * @author Daveyx0
 */
public class ItemGoblinMace extends Item {

    public static final float damagePercentage = 0.1F;

    /** Ported {@code ToolMaterial} of the original. */
    public static final ToolMaterial GOBLIN_METAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            400,
            6.0F,
            2.5F,
            10,
            ItemTags.IRON_TOOL_MATERIALS);

    public ItemGoblinMace(Item.Properties properties) {
        super(properties.sword(GOBLIN_METAL, 3.0F, -3.0F).repairable(Items.IRON_INGOT));
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display,
            Consumer<Component> builder, TooltipFlag flag) {
        builder.accept(Component.translatable("tooltip.primitive_menagerie.goblin_mace.effect")
                .withStyle(ChatFormatting.GRAY));
        super.appendHoverText(stack, context, display, builder, flag);
    }
}

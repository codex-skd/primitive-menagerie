// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.item;

import java.util.function.Consumer;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

/**
 * Mimic orb, ported from the anonymous {@code ItemPrimitive} of {@code PrimitiveMobsItems}. The orb
 * turns an empty vanilla chest into a mimic (handled by the block interaction event).
 *
 * @author Daveyx0
 */
public class ItemMimicOrb extends ItemPrimitive {

    public ItemMimicOrb(Item.Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display,
            Consumer<Component> tooltip, TooltipFlag flag) {
        tooltip.accept(Component.translatable("tooltip.primitive_menagerie.mimic_orb.joke").withStyle(ChatFormatting.GRAY));
        tooltip.accept(Component.translatable("tooltip.primitive_menagerie.mimic_orb.usage").withStyle(ChatFormatting.GRAY));
        super.appendHoverText(stack, context, display, tooltip, flag);
    }
}

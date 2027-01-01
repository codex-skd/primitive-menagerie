// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.crafting;

import com.mojang.serialization.MapCodec;
import com.skd.primitivemenagerie.core.PMRecipes;
import com.skd.primitivemenagerie.item.ItemGroveSpriteSap;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

/**
 * Wonder sap conversion recipe, ported from {@code WonderSapRecipe}. Combining a wonder sap with
 * another item yields the log the sap was taken from. The DynamicTrees branch of the original is not
 * ported.
 *
 * @author Daveyx0
 */
public class WonderSapRecipe extends CustomRecipe {

    public static final MapCodec<WonderSapRecipe> MAP_CODEC =
            CraftingBookCategory.CODEC.optionalFieldOf("category", CraftingBookCategory.MISC)
                    .xmap(WonderSapRecipe::new, WonderSapRecipe::category);
    public static final StreamCodec<RegistryFriendlyByteBuf, WonderSapRecipe> STREAM_CODEC =
            CraftingBookCategory.STREAM_CODEC.map(WonderSapRecipe::new, WonderSapRecipe::category).cast();
    public static final RecipeSerializer<WonderSapRecipe> SERIALIZER =
            new RecipeSerializer<>(MAP_CODEC, STREAM_CODEC);

    private final CraftingBookCategory category;

    public WonderSapRecipe(CraftingBookCategory category) {
        this.category = category;
    }

    @Override
    public CraftingBookCategory category() {
        return this.category;
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        boolean hasSap = false;
        boolean hasOther = false;

        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);

            if (!stack.isEmpty()) {
                if (stack.getItem() instanceof ItemGroveSpriteSap) {
                    hasSap = true;
                } else {
                    hasOther = true;
                }
            }
        }

        return hasSap && hasOther;
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);

            if (stack.getItem() instanceof ItemGroveSpriteSap) {
                ItemStack log = ItemGroveSpriteSap.getLogFromSap(stack, 1);

                if (!log.isEmpty()) {
                    return log;
                }
            }
        }

        return ItemStack.EMPTY;
    }

    @Override
    public RecipeSerializer<? extends CustomRecipe> getSerializer() {
        return PMRecipes.WONDERSAP_CONVERT.get();
    }
}

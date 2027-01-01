// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 26.1.2).
package com.skd.primitivemenagerie.core;

import com.skd.mobweavecore.core.RegistryHolder;
import com.skd.primitivemenagerie.crafting.CamouflageToggleRecipe;
import com.skd.primitivemenagerie.crafting.WonderSapRecipe;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeSerializer;

/**
 * Recipe serializer registry of the mod, replacing the original
 * {@code PrimitiveMobsRecipes}/{@code _factories.json} pair with eager registration.
 *
 * @author Daveyx0
 */
public final class PMRecipes {

    /** Toggles the automatic camouflage of a camouflage armor piece. */
    public static final RegistryHolder<RecipeSerializer<CamouflageToggleRecipe>> CAMOUFLAGE_TOGGLE =
            register("camouflage_toggle", CamouflageToggleRecipe.SERIALIZER);

    /** Converts a wonder sap back into the log it was taken from. */
    public static final RegistryHolder<RecipeSerializer<WonderSapRecipe>> WONDERSAP_CONVERT =
            register("wondersap_convert", WonderSapRecipe.SERIALIZER);

    private PMRecipes() {}

    /** Forces class initialisation so the entries above are registered. */
    public static void register() {}

    private static <T extends RecipeSerializer<?>> RegistryHolder<T> register(String name, T serializer) {
        Identifier id = PMReference.id(name);
        Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, id, serializer);
        return new RegistryHolder<>(id, serializer);
    }
}

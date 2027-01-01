// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie.core;

import net.minecraft.resources.Identifier;

/**
 * Reference constants of the mod, replacing the original {@code PrimitiveMobsReference}.
 *
 * @author Daveyx0
 */
public class PMReference {

    public static final String MODID = "primitive_menagerie";
    public static final String NAME = "Primitive Menagerie";
    public static final String VERSION = "1.2.3";
    public static final String RESOURCE_PREFIX = MODID + ":";

    private PMReference() {}

    /** Builds a {@link Identifier} in this mod's namespace. */
    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}

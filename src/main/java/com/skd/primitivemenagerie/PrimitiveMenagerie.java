// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 1.21.1).
package com.skd.primitivemenagerie;

import com.mojang.logging.LogUtils;
import com.skd.primitivemenagerie.config.PMConfig;
import com.skd.primitivemenagerie.core.PMRegistries;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;

public class PrimitiveMenagerie implements ModInitializer {
    public static final String MODID = "primitive_menagerie";
    public static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void onInitialize() {
        PMConfig.load();

        PMRegistries.register();
        com.skd.primitivemenagerie.network.PMNetwork.register();

        com.skd.primitivemenagerie.core.PMSpawnRegistry.register();
        com.skd.primitivemenagerie.core.PMTameableEntries.registerTameables();
        com.skd.primitivemenagerie.core.PMEvents.register();

        LOGGER.info("Primitive Menagerie loading");
    }
}

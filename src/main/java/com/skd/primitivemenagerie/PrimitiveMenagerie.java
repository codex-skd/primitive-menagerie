// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.1.2).
package com.skd.primitivemenagerie;

import com.mojang.logging.LogUtils;
import com.skd.primitivemenagerie.config.PMConfig;
import com.skd.primitivemenagerie.core.PMRegistries;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.slf4j.Logger;

@Mod(PrimitiveMenagerie.MODID)
public class PrimitiveMenagerie {
    public static final String MODID = "primitive_menagerie";
    public static final Logger LOGGER = LogUtils.getLogger();

    public PrimitiveMenagerie(FMLJavaModLoadingContext context) {
        // EventBus 7: mod lifecycle events hang off the mod's own BusGroup, game events expose a BUS.
        BusGroup modBusGroup = context.getModBusGroup();
        context.registerConfig(ModConfig.Type.COMMON, PMConfig.SPEC);

        PMRegistries.register(modBusGroup);
        com.skd.primitivemenagerie.network.PMNetwork.register(modBusGroup);

        com.skd.primitivemenagerie.core.PMSpawnRegistry.register();
        com.skd.primitivemenagerie.core.PMTameableEntries.registerTameables();
        com.skd.primitivemenagerie.core.PMEvents.register();

        if (FMLEnvironment.dist == Dist.CLIENT) {
            com.skd.primitivemenagerie.client.PMClientSetup.register(modBusGroup);
        }

        LOGGER.info("Primitive Menagerie loading");
    }
}

package com.cobblemon_egg_spawner;

import com.cobblemon_egg_spawner.items.CobblemonEggSpawnerItems;
 // Correto
import com.cobblemon_egg_spawner.tabs.CobblemonEggSpawnerTabs;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CobblemonEggSpawnerMod {
    public static final String MOD_ID = "cobblemon_egg_spawner";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {

        LOGGER.info("Initializing Cobblemon Egg Spawner");

        CobblemonEggSpawnerTabs.initTabs();

        CobblemonEggSpawnerItems.ITEMS.register();
        CobblemonEggSpawnerItems.initItems();

         // Perfeito — só roda no cliente
    }
}
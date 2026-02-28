package com.cobblemon_egg_spawner;

import com.cobblemon_egg_spawner.items.CobblemonEggSpawnerItems;
import com.cobblemon_egg_spawner.tabs.CobblemonEggSpawnerTabs;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CobblemonEggSpawnerMod {
    public static final String MOD_ID = "cobblemon_egg_spawner";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        LOGGER.info("Initializing Cobblemon Egg Spawner");

        // Primeiro: inicializa os RegistrySupplier (preenche BULBASAUR_SPAWN_EGG etc.)
        CobblemonEggSpawnerItems.initItems();

        // Depois: registra o DeferredRegister no bus (agora os .get() vão funcionar)
        CobblemonEggSpawnerItems.ITEMS.register();

        // Tabs depois (elas usam os itens, então precisam vir depois)
        CobblemonEggSpawnerTabs.initTabs();
    }
}
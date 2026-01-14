package com.cobblemon_egg_spawner.neoforge;

import net.neoforged.fml.common.Mod;

import com.cobblemon_egg_spawner.CobblemonEggSpawnerMod;

@Mod(CobblemonEggSpawnerMod.MOD_ID)
public final class CobblemonEggSpawnerModNeoForge {
    public CobblemonEggSpawnerModNeoForge() {
        // Run our common setup.
        CobblemonEggSpawnerMod.init();
    }
}

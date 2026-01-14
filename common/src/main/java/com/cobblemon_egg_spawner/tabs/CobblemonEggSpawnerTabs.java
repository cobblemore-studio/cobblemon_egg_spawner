package com.cobblemon_egg_spawner.tabs;

import com.cobblemon_egg_spawner.CobblemonEggSpawnerMod;
import com.cobblemon_egg_spawner.items.CobblemonEggSpawnerItems;
import dev.architectury.platform.Platform;
import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class CobblemonEggSpawnerTabs {

    private static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(CobblemonEggSpawnerMod.MOD_ID, Registries.CREATIVE_MODE_TAB);

    public static RegistrySupplier<CreativeModeTab> COBBLEMON_EGG_SPAWNER;
    public static RegistrySupplier<CreativeModeTab> COBBLEMON_EGG_SPAWNER_GEN2;
    public static RegistrySupplier<CreativeModeTab> COBBLEMON_EGG_SPAWNER_GEN3;
    public static RegistrySupplier<CreativeModeTab> COBBLEMON_EGG_SPAWNER_GEN4;
    public static RegistrySupplier<CreativeModeTab> COBBLEMON_EGG_SPAWNER_GEN5;
    public static RegistrySupplier<CreativeModeTab> COBBLEMON_EGG_SPAWNER_GEN6;
    public static RegistrySupplier<CreativeModeTab> COBBLEMON_EGG_SPAWNER_GEN7;
    public static RegistrySupplier<CreativeModeTab> COBBLEMON_EGG_SPAWNER_GEN8;
    public static RegistrySupplier<CreativeModeTab> COBBLEMON_EGG_SPAWNER_GEN9;

    public static void initTabs() {
        COBBLEMON_EGG_SPAWNER = TABS.register("cobblemon_egg_spawner", () ->
                CreativeTabRegistry.create(
                        Component.translatable("category.cobblemon_egg_spawner.spawner_eggs"),
                        () -> new ItemStack(CobblemonEggSpawnerItems.PIKACHU_SPAWN_EGG.get()) // Substitua por um item real da categoria "Tools"
                )
        );



            COBBLEMON_EGG_SPAWNER_GEN2 = TABS.register("cobblemon_egg_spawner_gen2", () ->
                    CreativeTabRegistry.create(
                            Component.translatable("category.cobblemon_egg_spawner_gen2.spawner_eggs"),
                            () -> new ItemStack(CobblemonEggSpawnerItems.CHIKORITA_SPAWN_EGG.get()) // Substitua por um item real da categoria "Tools"
                    )
            );



            COBBLEMON_EGG_SPAWNER_GEN3 = TABS.register("cobblemon_egg_spawner_gen3", () ->
                    CreativeTabRegistry.create(
                            Component.translatable("category.cobblemon_egg_spawner_gen3.spawner_eggs"),
                            () -> new ItemStack(CobblemonEggSpawnerItems.TORCHIC_SPAWN_EGG.get()) // Substitua por um item real da categoria "Tools"
                    )
            );


            COBBLEMON_EGG_SPAWNER_GEN4 = TABS.register("cobblemon_egg_spawner_gen4", () ->
                    CreativeTabRegistry.create(
                            Component.translatable("category.cobblemon_egg_spawner_gen4.spawner_eggs"),
                            () -> new ItemStack(CobblemonEggSpawnerItems.BIDOOF_SPAWN_EGG.get()) // Substitua por um item real da categoria "Tools"
                    )
            );


            COBBLEMON_EGG_SPAWNER_GEN5 = TABS.register("cobblemon_egg_spawner_gen5", () ->
                    CreativeTabRegistry.create(
                            Component.translatable("category.cobblemon_egg_spawner_gen5.spawner_eggs"),
                            () -> new ItemStack(CobblemonEggSpawnerItems.SNIVY_SPAWN_EGG.get()) // Substitua por um item real da categoria "Tools"
                    )
            );



            COBBLEMON_EGG_SPAWNER_GEN6 = TABS.register("cobblemon_egg_spawner_gen6", () ->
                    CreativeTabRegistry.create(
                            Component.translatable("category.cobblemon_egg_spawner_gen6.spawner_eggs"),
                            () -> new ItemStack(CobblemonEggSpawnerItems.CHESPIN_SPAWN_EGG.get()) // Substitua por um item real da categoria "Tools"
                    )
            );


            COBBLEMON_EGG_SPAWNER_GEN7 = TABS.register("cobblemon_egg_spawner_gen7", () ->
                    CreativeTabRegistry.create(
                            Component.translatable("category.cobblemon_egg_spawner_gen7.spawner_eggs"),
                            () -> new ItemStack(CobblemonEggSpawnerItems.ROWLET_SPAWN_EGG.get()) // Substitua por um item real da categoria "Tools"
                    )
            );


            COBBLEMON_EGG_SPAWNER_GEN8 = TABS.register("cobblemon_egg_spawner_gen8", () ->
                    CreativeTabRegistry.create(
                            Component.translatable("category.cobblemon_egg_spawner_gen8.spawner_eggs"),
                            () -> new ItemStack(CobblemonEggSpawnerItems.GROOKEY_SPAWN_EGG.get()) // Substitua por um item real da categoria "Tools"
                    )
            );



            COBBLEMON_EGG_SPAWNER_GEN9 = TABS.register("cobblemon_egg_spawner_gen9", () ->
                    CreativeTabRegistry.create(
                            Component.translatable("category.cobblemon_egg_spawner_gen9.spawner_eggs"),
                            () -> new ItemStack(CobblemonEggSpawnerItems.SPRIGATITO_SPAWN_EGG.get()) // Substitua por um item real da categoria "Tools"
                    )
            );




        TABS.register();
    }
}

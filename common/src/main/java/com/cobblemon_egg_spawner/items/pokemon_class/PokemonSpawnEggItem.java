package com.cobblemon_egg_spawner.items.pokemon_class;

import com.cobblemon.mod.common.CobblemonEntities;
import com.cobblemon.mod.common.api.pokemon.PokemonSpecies;
import com.cobblemon.mod.common.entity.pokemon.PokemonEntity;
import com.cobblemon.mod.common.pokemon.Pokemon;
import com.cobblemon.mod.common.pokemon.Species;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

import java.util.List;

public class PokemonSpawnEggItem extends Item {

    private final ResourceLocation speciesId;
    public final int baseColor;
    public final int overlayColor;

    public PokemonSpawnEggItem(Properties properties, ResourceLocation speciesId, int baseColor, int overlayColor) {
        super(properties);
        this.speciesId = speciesId;
        this.baseColor = baseColor;
        this.overlayColor = overlayColor;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }

        ServerLevel serverLevel = (ServerLevel) level;
        BlockPos spawnPos = context.getClickedPos().relative(context.getClickedFace());

        Species species = PokemonSpecies.INSTANCE.getByIdentifier(this.speciesId);
        if (species == null) {
            return InteractionResult.FAIL;
        }

        // Cria o Pokémon
        Pokemon pokemon = species.create(10);

        // Cria a entidade passando os 3 argumentos necessários
        PokemonEntity pokemonEntity = new PokemonEntity(
                level,
                pokemon,
                CobblemonEntities.POKEMON   // <--- isso resolve o erro
        );

        // Define posição imediatamente
        double x = spawnPos.getX() + 0.5;
        double y = spawnPos.getY();
        double z = spawnPos.getZ() + 0.5;
        pokemonEntity.setPos(x, y, z);

        // Finaliza spawn (AI, atributos, etc.)
        pokemonEntity.finalizeSpawn(
                serverLevel,
                serverLevel.getCurrentDifficultyAt(spawnPos),
                MobSpawnType.SPAWN_EGG,
                null
        );

        // Adiciona ao mundo → cliente recebe tudo de uma vez
        serverLevel.addFreshEntity(pokemonEntity);

        // Consome o ovo
        if (context.getPlayer() != null && !context.getPlayer().getAbilities().instabuild) {
            context.getItemInHand().shrink(1);
        }

        return InteractionResult.CONSUME;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Species species = PokemonSpecies.INSTANCE.getByIdentifier(this.speciesId);
        if (species != null) {
            MutableComponent name = species.getTranslatedName().copy();
            name.withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD);

            tooltip.add(
                    Component.translatable(
                            "tooltip.cobblemon_egg_spawner.spawn_egg",
                            name,
                            Component.literal("10").withStyle(ChatFormatting.YELLOW)
                    ).withStyle(ChatFormatting.GRAY)
            );
        }

        super.appendHoverText(stack, context, tooltip, flag);
    }
}
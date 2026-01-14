package com.cobblemon_egg_spawner.items.pokemon_class;

import com.cobblemon.mod.common.api.pokemon.PokemonSpecies;
import com.cobblemon.mod.common.CobblemonEntities;
import com.cobblemon.mod.common.entity.pokemon.PokemonEntity;
import com.cobblemon.mod.common.pokemon.Pokemon;
import com.cobblemon.mod.common.pokemon.Species;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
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
    public final int baseColor;     // Cor da camada base (layer0)
    public final int overlayColor;  // Cor da camada overlay (layer1)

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

        BlockPos pos = context.getClickedPos().relative(context.getClickedFace());

        PokemonEntity pokemonEntity = CobblemonEntities.POKEMON.create(level);

        if (pokemonEntity != null) {
            Species species = PokemonSpecies.INSTANCE.getByIdentifier(speciesId);

            if (species != null) {
                Pokemon pokemon = species.create(10); // Level 1

                pokemonEntity.setPokemon(pokemon);

                pokemonEntity.setPos(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D);

                pokemonEntity.finalizeSpawn(
                        (ServerLevel) level,
                        level.getCurrentDifficultyAt(pos),
                        MobSpawnType.SPAWN_EGG,
                        null
                );

                level.addFreshEntity(pokemonEntity);
            }
        }

        if (context.getPlayer() != null && !context.getPlayer().getAbilities().instabuild) {
            context.getItemInHand().shrink(1);
        }

        return InteractionResult.CONSUME;
    }

    // === TOOLTIP PERSONALIZADO ===
    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Species species = PokemonSpecies.INSTANCE.getByIdentifier(this.speciesId);
        if (species != null) {
            String pokemonName = species.getName();

            // Texto principal com destaque
            tooltip.add(Component.translatable(
                    "tooltip.cobblemon_egg_spawner.spawn_egg",
                    Component.literal(pokemonName).withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD),
                    Component.literal("10").withStyle(ChatFormatting.YELLOW)
            ).withStyle(ChatFormatting.GRAY));
        }

        super.appendHoverText(stack, context, tooltip, flag);
    }
}
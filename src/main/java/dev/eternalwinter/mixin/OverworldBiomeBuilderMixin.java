package dev.eternalwinter.mixin;

import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.OverworldBiomeBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Map;
import java.util.function.Consumer;

@Mixin(OverworldBiomeBuilder.class)
public abstract class OverworldBiomeBuilderMixin {
    private static final Map<ResourceKey<Biome>, ResourceKey<Biome>> BIOME_REPLACEMENTS = Map.ofEntries(
            Map.entry(Biomes.OCEAN, Biomes.FROZEN_OCEAN),
            Map.entry(Biomes.DEEP_OCEAN, Biomes.DEEP_FROZEN_OCEAN),
            Map.entry(Biomes.COLD_OCEAN, Biomes.FROZEN_OCEAN),
            Map.entry(Biomes.DEEP_COLD_OCEAN, Biomes.DEEP_FROZEN_OCEAN),
            Map.entry(Biomes.FROZEN_OCEAN, Biomes.FROZEN_OCEAN),
            Map.entry(Biomes.DEEP_FROZEN_OCEAN, Biomes.DEEP_FROZEN_OCEAN),
            Map.entry(Biomes.LUKEWARM_OCEAN, Biomes.FROZEN_OCEAN),
            Map.entry(Biomes.DEEP_LUKEWARM_OCEAN, Biomes.DEEP_FROZEN_OCEAN),
            Map.entry(Biomes.WARM_OCEAN, Biomes.FROZEN_OCEAN),
            Map.entry(Biomes.RIVER, Biomes.FROZEN_RIVER),
            Map.entry(Biomes.FROZEN_RIVER, Biomes.FROZEN_RIVER),
            Map.entry(Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS)
    );

    @ModifyVariable(method = "addBiomes", at = @At("HEAD"), argsOnly = true)
    private Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> eternalWinter$replaceOverworldBiomes(
            Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> consumer
    ) {
        return pair -> {
            ResourceKey<Biome> originalBiome = pair.getSecond();
            ResourceKey<Biome> replacement = BIOME_REPLACEMENTS.getOrDefault(originalBiome, Biomes.SNOWY_PLAINS);
            if (replacement == originalBiome) {
                consumer.accept(pair);
            } else {
                consumer.accept(Pair.of(pair.getFirst(), replacement));
            }
        };
    }
}

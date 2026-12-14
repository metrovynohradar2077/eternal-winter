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

import java.util.Set;
import java.util.function.Consumer;

@Mixin(OverworldBiomeBuilder.class)
public abstract class OverworldBiomeBuilderMixin {
    private static final Set<ResourceKey<Biome>> PRESERVED_BIOMES = Set.of(
            Biomes.OCEAN,
            Biomes.DEEP_OCEAN,
            Biomes.COLD_OCEAN,
            Biomes.DEEP_COLD_OCEAN,
            Biomes.FROZEN_OCEAN,
            Biomes.DEEP_FROZEN_OCEAN,
            Biomes.LUKEWARM_OCEAN,
            Biomes.DEEP_LUKEWARM_OCEAN,
            Biomes.WARM_OCEAN,
            Biomes.RIVER,
            Biomes.FROZEN_RIVER
    );

    @ModifyVariable(method = "addBiomes", at = @At("HEAD"), argsOnly = true)
    private Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> eternalWinter$replaceLandBiomes(
            Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> consumer
    ) {
        return pair -> {
            ResourceKey<Biome> originalBiome = pair.getSecond();
            if (PRESERVED_BIOMES.contains(originalBiome) || originalBiome == Biomes.SNOWY_PLAINS) {
                consumer.accept(pair);
            } else {
                consumer.accept(Pair.of(pair.getFirst(), Biomes.SNOWY_PLAINS));
            }
        };
    }
}

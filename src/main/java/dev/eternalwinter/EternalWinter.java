package dev.eternalwinter;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.storage.ServerLevelData;

import java.util.List;

public final class EternalWinter implements ModInitializer {
    public static final String MOD_ID = "eternalwinter";
    private static double snowFrequencyMultiplier = EternalWinterConfig.DEFAULT_SNOW_FREQUENCY_MULTIPLIER;
    private static double dryTickRemainder;
    private static final List<String> FARMERS_DELIGHT_FEATURES = List.of(
            "patch_wild_beetroots",
            "patch_wild_cabbages",
            "patch_wild_carrots",
            "patch_wild_onions",
            "patch_wild_potatoes",
            "patch_wild_rice",
            "patch_wild_tomatoes",
            "patch_sandy_shrub",
            "patch_brown_mushroom_colony",
            "patch_red_mushroom_colony"
    );

    @Override
    public void onInitialize() {
        snowFrequencyMultiplier = EternalWinterConfig.load();
        if (FabricLoader.getInstance().isModLoaded("farmersdelight")) {
            for (String featureName : FARMERS_DELIGHT_FEATURES) {
                ResourceKey<PlacedFeature> feature = ResourceKey.create(
                        Registries.PLACED_FEATURE,
                        ResourceLocation.fromNamespaceAndPath(MOD_ID, featureName)
                );
                BiomeModifications.addFeature(
                        BiomeSelectors.includeByKey(Biomes.SNOWY_PLAINS),
                        GenerationStep.Decoration.VEGETAL_DECORATION,
                        feature
                );
            }
        }
        ServerTickEvents.END_SERVER_TICK.register(EternalWinter::shortenDryWeather);
    }

    private static void shortenDryWeather(MinecraftServer server) {
        ServerLevel overworld = server.overworld();
        if (snowFrequencyMultiplier <= 1.0
                || overworld.isRaining()
                || !overworld.getGameRules().getBoolean(GameRules.RULE_WEATHER_CYCLE)) {
            dryTickRemainder = 0.0;
            return;
        }

        // Accumulate fractional ticks so multipliers such as 1.5 work smoothly.
        double accumulatedTicks = dryTickRemainder + snowFrequencyMultiplier - 1.0;
        int extraTicks = (int) Math.floor(accumulatedTicks);
        dryTickRemainder = accumulatedTicks - extraTicks;
        if (extraTicks == 0) {
            return;
        }

        ServerLevelData levelData = (ServerLevelData) overworld.getLevelData();
        // Keep the last tick for vanilla: skipping from 1 to 0 here would bypass
        // its expiration logic and could skip the transition to precipitation.
        if (levelData.getClearWeatherTime() > 0) {
            levelData.setClearWeatherTime(Math.max(
                    1,
                    levelData.getClearWeatherTime() - extraTicks
            ));
        } else if (levelData.getRainTime() > 0) {
            levelData.setRainTime(Math.max(
                    1,
                    levelData.getRainTime() - extraTicks
            ));
        }
    }
}

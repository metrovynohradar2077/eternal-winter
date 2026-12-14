package dev.eternalwinter;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

final class EternalWinterConfig {
    static final double DEFAULT_SNOW_FREQUENCY_MULTIPLIER = 3.0;
    private static final double MAX_SNOW_FREQUENCY_MULTIPLIER = 100.0;
    private static final String SNOW_FREQUENCY_KEY = "snow_frequency_multiplier";
    private static final Logger LOGGER = LoggerFactory.getLogger(EternalWinter.MOD_ID);
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private EternalWinterConfig() {
    }

    static double load() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve(EternalWinter.MOD_ID + ".json");
        try {
            if (Files.notExists(path)) {
                JsonObject defaults = new JsonObject();
                defaults.addProperty(SNOW_FREQUENCY_KEY, DEFAULT_SNOW_FREQUENCY_MULTIPLIER);
                Files.createDirectories(path.getParent());
                try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
                    GSON.toJson(defaults, writer);
                }
                return DEFAULT_SNOW_FREQUENCY_MULTIPLIER;
            }

            try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
                JsonObject config = GSON.fromJson(reader, JsonObject.class);
                if (config == null || !config.has(SNOW_FREQUENCY_KEY)) {
                    return DEFAULT_SNOW_FREQUENCY_MULTIPLIER;
                }
                double multiplier = config.get(SNOW_FREQUENCY_KEY).getAsDouble();
                if (!Double.isFinite(multiplier) || multiplier < 0.0) {
                    LOGGER.warn("Invalid snow frequency in {}; using {}", path, DEFAULT_SNOW_FREQUENCY_MULTIPLIER);
                    return DEFAULT_SNOW_FREQUENCY_MULTIPLIER;
                }
                if (multiplier > MAX_SNOW_FREQUENCY_MULTIPLIER) {
                    LOGGER.warn("Snow frequency in {} exceeds {}; limiting it to that value",
                            path, MAX_SNOW_FREQUENCY_MULTIPLIER);
                    return MAX_SNOW_FREQUENCY_MULTIPLIER;
                }
                return multiplier;
            }
        } catch (IOException | RuntimeException exception) {
            LOGGER.warn("Could not read {}; using default snow frequency {}", path,
                    DEFAULT_SNOW_FREQUENCY_MULTIPLIER, exception);
            return DEFAULT_SNOW_FREQUENCY_MULTIPLIER;
        }
    }
}

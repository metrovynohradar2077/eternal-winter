# Eternal Winter

Eternal Winter is a Fabric world-generation mod for Minecraft 1.21.1. It turns Overworld land into Snowy Plains, freezes oceans and rivers, and leaves the Nether and End untouched. Clear-weather intervals can be shortened to make vanilla snowfall more frequent.

Farmer's Delight Refabricated is supported as an **optional** integration, not a required dependency.

## Features

- Replaces Overworld land biome choices with `minecraft:snowy_plains`.
- Converts regular rivers to Frozen River.
- Converts shallow ocean variants to Frozen Ocean and deep variants to Deep Frozen Ocean.
- Does not modify Nether or End generation.
- Makes snow more frequent with a configurable multiplier while respecting the `doWeatherCycle` game rule.
- Supports fractional weather multipliers.
- Automatically generates ten Farmer's Delight natural plant features in winter biomes when that mod is installed:
  - wild beetroots, cabbages, carrots, onions, potatoes, rice, and tomatoes;
  - sandy shrubs;
  - brown and red mushroom colonies.

## Compatibility

| Component | Version |
| --- | --- |
| Minecraft | Java Edition 1.21.1 |
| Mod loader | Fabric Loader 0.19.0 or newer |
| Java | 21 or newer |
| Fabric API | Required; tested with 0.116.19+1.21.1 |
| Farmer's Delight Refabricated | Optional; tested with 1.21.1-3.3.6+refabricated |

The mod can run on clients and dedicated servers. Other mods that substantially replace Overworld biome or weather systems may conflict with it.

## Installation

1. Install Fabric Loader for Minecraft 1.21.1 and Java 21 or newer.
2. Install Fabric API.
3. Place `EternalWinter-1.4.0.jar` in the `mods` directory.
4. Optionally install Farmer's Delight Refabricated to enable its winter plant generation.
5. Create a new world for the full world-generation changes. In existing worlds, newly generated terrain is affected; already generated chunks are not rebuilt.

## Snow frequency configuration

The first launch creates `config/eternalwinter.json`:

```json
{
  "snow_frequency_multiplier": 3.0
}
```

The multiplier shortens dry-weather intervals. Higher values produce more frequent vanilla snowfall; precipitation duration is unchanged.

| Value | Behavior |
| --- | --- |
| `1.0` | Vanilla weather timing |
| `3.0` | Default: dry weather passes approximately three times faster |
| `1.5` | Moderate acceleration with fractional-tick accumulation |
| `0.0` | Disable acceleration |

Allowed values range from `0.0` to `100.0`. Invalid values fall back to `3.0`; values above the limit are capped. Restart the game or server after editing the configuration.

## Building from source

JDK 25 or newer is required to run the current Gradle/Fabric Loom build. The mod itself is compiled for and runs on Java 21.

```sh
./gradlew build
```

On Windows, use `gradlew.bat build`. The distributable JAR is written to `build/libs/`.

## License

Eternal Winter is licensed under the [MIT License](LICENSE).

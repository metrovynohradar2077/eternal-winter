# Modrinth publication details

This file contains ready-to-use listing information. The project has not been published to Modrinth by this repository preparation.

## Project fields

- **Name:** Eternal Winter
- **Slug:** eternal-winter
- **Summary:** Turn Overworld land into Snowy Plains, freeze oceans and rivers, configure snowfall frequency, and optionally generate Farmer's Delight plants.
- **Categories:** World Generation, Utility, Adventure
- **Additional environments:** Client and dedicated server supported
- **License:** MIT
- **Minecraft versions:** Java Edition 1.21.1
- **Loader:** Fabric
- **Icon:** `src/main/resources/assets/eternalwinter/icon.png`
- **Source:** https://github.com/metrovynohradar2077/eternal-winter
- **Issue tracker:** https://github.com/metrovynohradar2077/eternal-winter/issues

## Description

Eternal Winter transforms the Overworld into a frozen landscape while keeping the parts of vanilla generation that matter for exploration.

### A winter world

- Overworld land biome choices become Snowy Plains.
- Regular rivers become Frozen River.
- Shallow ocean variants become Frozen Ocean; deep variants become Deep Frozen Ocean.
- The Nether and End are not modified.
- Existing chunks are not rebuilt; use a new world for the complete experience.

### Configurable vanilla snowfall

The first launch creates `config/eternalwinter.json`:

```json
{
  "snow_frequency_multiplier": 3.0
}
```

Higher values shorten clear-weather intervals and make vanilla snowfall more frequent. The duration of precipitation is unchanged, and the `doWeatherCycle` game rule is respected.

Use `1.0` for vanilla timing, `3.0` for the default accelerated cycle, `1.5` for moderate acceleration, or `0.0` to disable acceleration. Fractional values are supported. Restart the game or server after changing the configuration.

### Optional Farmer's Delight integration

Farmer's Delight Refabricated is **not required**. When it is installed, Eternal Winter automatically adds winter generation for:

- wild beetroots, cabbages, carrots, onions, potatoes, rice, and tomatoes;
- sandy shrubs;
- brown and red mushroom colonies.

These plants can generate in the winter biome even when their normal biome conditions would not include it. Without Farmer's Delight, its integration resources are not loaded.

## Compatibility

- Minecraft Java Edition **1.21.1**
- Fabric Loader **0.19.0+**
- **Fabric API required**
- **Java 21+**
- Farmer's Delight Refabricated **optional**, tested with **1.21.1-3.3.6+refabricated**

Mods that substantially replace Overworld biome generation or weather behavior may conflict. Test combinations with other world-generation mods before using them in a long-term world.

## Version upload fields

- **Version number:** 1.4.0
- **Version title:** Eternal Winter 1.4.0 for Minecraft 1.21.1
- **Release channel:** Release
- **Game version:** 1.21.1
- **Loader:** Fabric
- **File:** `EternalWinter-1.4.0.jar`
- **Featured version:** Yes, until a newer release is available

### Changelog

- Converted regular rivers to Frozen River.
- Converted shallow ocean variants to Frozen Ocean and deep variants to Deep Frozen Ocean.
- Kept Nether and End generation unchanged.
- Preserved configurable snowfall and optional Farmer's Delight Refabricated support.

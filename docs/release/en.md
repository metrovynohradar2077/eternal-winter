## 🇬🇧 English

**Eternal Winter transforms the Minecraft Overworld into a vast frozen landscape while keeping terrain shapes, oceans, and rivers recognizable.**

### ❄️ Features

- 🏔️ **Snow-covered land:** Overworld land biome choices become Snowy Plains.
- 🧊 **Frozen waters:** rivers become Frozen River, shallow oceans become Frozen Ocean, and deep oceans become Deep Frozen Ocean.
- 🌨️ **Configurable snowfall:** shorten dry-weather intervals to make vanilla snow more frequent without changing precipitation duration.
- 🌾 **Optional Farmer's Delight support:** when Farmer's Delight Refabricated is installed, wild crops, sandy shrubs, and mushroom colonies can generate in winter biomes.
- 🌑 **Other dimensions stay intact:** Nether and End generation is not modified.

### ⚙️ Snow configuration

After the first launch, edit `config/eternalwinter.json`:

```json
{
  "snow_frequency_multiplier": 3.0
}
```

Use `1.0` for vanilla timing, `3.0` for the default accelerated cycle, `1.5` for moderate acceleration, or `0.0` to disable acceleration. Fractional values from `0.0` to `100.0` are supported. Restart the game or server after changing the file.

### 📦 Requirements and installation

- Minecraft Java Edition **1.21.1**
- Fabric Loader **0.19.0+**
- **Fabric API**
- **Java 21+**
- Farmer's Delight Refabricated is **optional**

Download the attached JAR and place it in your `mods` folder. Remove older Eternal Winter versions first.

**A new world is recommended for the complete winter transformation. Existing chunks are not rebuilt; updated biome generation applies to newly generated terrain.**

# CompactTurbines — IC2 Iridium Addon (Minecraft 1.12.2)

Target environment: Minecraft 1.12.2, Forge 14.23.5.2860, IndustrialCraft 2 Experimental 2.8.222-ex112, CompactTurbines (`ckg`).

## Included changes

- `patches/blade_iridium.json`: Iridium Rotor Blade uses ordinary vanilla Obsidian (`minecraft:obsidian`) and IC2 Iridium Ore (`ic2:misc_resource`, metadata 1). The previous iridium plate ingredient has been removed; the ore and output are unchanged.
- `patches/rotor_iridium.json`: Iridium Kinetic Gearbox Rotor uses `ctiridium:iridium_rod` instead of a diamond block.
- `CompactTurbinesAddon/`: addon registers Iridium Rod, its model and RU/EN localization, and the IC2 Metal Former Extruding recipe: 9 IC2 Iridium Ore -> 1 Iridium Rod.

## Patch CompactTurbines JAR

```bash
python tools/patch_recipes.py original-compactturbines.jar CompactTurbines-IridiumRecipes.jar
```

The script replaces only the two iridium recipe resources and checks ZIP integrity and JSON syntax.

## Build the addon

Use Java 8 and Gradle 7.6.4 from `CompactTurbinesAddon/`:

```bash
gradle --no-daemon clean build
```

The GitHub Actions workflow builds the addon and publishes its JAR as a workflow artifact. Compile-time IC2 API stubs are excluded from the output JAR; IC2 supplies the real API at runtime.

## Installation

1. Install Forge 1.12.2-14.23.5.2860 and IC2 Experimental 2.8.222-ex112.
2. Replace the old CompactTurbines JAR with the patched JAR.
3. Keep the previously corrected CompactTurbinesAddon JAR (ctiridium 1.0.1) in the `mods` folder.

## Validation

The recipe JSON was parsed and the updated JAR passed ZIP integrity checks. Only the two embedded recipe resources differ from the supplied original CompactTurbines JAR. Full in-game validation has not been performed.

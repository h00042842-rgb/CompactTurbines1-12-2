# CompactTurbines Iridium Addon (Minecraft 1.12.2)

Addon for Compact Turbines and IC2 Experimental 2.8.222-ex112.

## Features

- Registers `ctiridium:iridium_rod` (Iridium Rod / Иридиевый стержень).
- Adds the IC2 Metal Former **Extruding** recipe: 9 IC2 Iridium Ore -> 1 Iridium Rod.
- Uses IC2's `misc_resource:iridium_ore` item and the IC2 Metal Former recipe API.
- Compile-time IC2 API stubs are excluded from the output JAR; the actual IC2 API is supplied by IC2 at runtime.

## Requirements

- Minecraft 1.12.2
- Forge 14.23.5.2860
- IndustrialCraft 2 Experimental 2.8.222-ex112
- Compact Turbines (`ckg`)

## Build

Use JDK 8 and Gradle 4.10.3:

```bash
gradle clean build
```

The output JAR is created in `build/libs/`.

Install this addon together with the patched Compact Turbines JAR. The patched rotor recipe references `ctiridium:iridium_rod`.

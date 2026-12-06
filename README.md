# CompactTurbines — IC2 Iridium Addon (Minecraft 1.12.2)

Target environment: Minecraft 1.12.2, Forge 14.23.5.2860, IndustrialCraft 2 Experimental 2.8.222-ex112, CompactTurbines (`ckg`).

## Included changes

- `patches/blade_iridium.json`: the Iridium Rotor Blade recipe uses IC2 Iridium Reinforced Plate (`ic2:crafting`, metadata 4) and IC2 Iridium Ore (`ic2:misc_resource`, metadata 1).
- `patches/rotor_iridium.json`: the Iridium Kinetic Gearbox Rotor recipe uses `ctiridium:iridium_rod` instead of a diamond block.
- `CompactTurbinesAddon/`: Forge addon source. It registers **Iridium Rod**, its model and RU/EN names, and the IC2 Metal Former **Extruding** recipe: 9 IC2 Iridium Ore -> 1 Iridium Rod.

## Patch the CompactTurbines JAR

Use the original CompactTurbines 1.12.2 JAR you already have:

```bash
python tools/patch_recipes.py original-compactturbines.jar CompactTurbines-IridiumRecipes.jar
```

The script verifies the two expected recipe paths, patches them, and checks ZIP integrity and JSON syntax.

## Build the addon

From `CompactTurbinesAddon/` run with Java 8 and Gradle 4.10.3:

```bash
gradle --no-daemon clean build
```

The GitHub Actions workflow `.github/workflows/build.yml` performs this build with Java 8 and publishes the compiled JAR as a workflow artifact.

The project includes compile-time IC2 API stubs solely to allow compilation without redistributing the IC2 JAR. They are excluded from the output JAR; the actual API classes are supplied by IC2 at runtime. The rod texture is stored as base64 source and decoded during the build.

## Installation

1. Install Forge 1.12.2-14.23.5.2860 and IC2 Experimental 2.8.222-ex112.
2. Replace the old CompactTurbines JAR with the patched JAR.
3. Put the compiled `CompactTurbinesAddon` JAR into the `mods` folder.

## Validation status

The IC2 item metadata and recipe JSON were checked against the supplied IC2 2.8.222-ex112 archive. The patched CompactTurbines JAR built from the supplied original passes ZIP integrity and both recipe JSON files parse correctly. The addon has not yet been compiled or launched in Minecraft in this environment. Java 8/Gradle are not installed here and outbound network access is unavailable, so the GitHub Actions build is included for a real Java 8 compilation.

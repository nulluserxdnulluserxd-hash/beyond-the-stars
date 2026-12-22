# Beyond The Stars — Minecraft Fabric Space Exploration Mod

A complete **Minecraft Java Edition 1.21.4** space exploration and technology expansion built with **Fabric**.

**Repository:** https://github.com/nulluserxdnulluserxd-hash/beyond-the-stars

## Target Versions & Compatibility
- **Minecraft:** `1.21.4`
- **Mod Loader:** Fabric Loader `>= 0.16.14`
- **Fabric API:** `0.119.2+1.21.4`
- **Yarn Mappings:** `1.21.4+build.8`
- **Fabric Loom:** `1.10.5`
- **Gradle:** `8.12`
- **Java:** JDK `21` (Temurin recommended)

## Building the Mod JAR

### Option A — Local Build
1. Install **JDK 21**.
2. Clone this repository:
   ```bash
   git clone https://github.com/nulluserxdnulluserxd-hash/beyond-the-stars.git
   cd beyond-the-stars
   ```
3. Run:
   ```bash
   ./gradlew build
   ```
   *(On Windows: `gradlew.bat build`)*
4. Find the compiled mod JAR in `build/libs/`.

### Option B — GitHub Actions (Automatic CI Build)
The included `.github/workflows/build.yml` workflow builds on every push.

## Current Status (as of last push)
- All **48 Java source files** are present (including main entrypoints `BeyondTheStarsMod` and `BeyondTheStarsClient`).
- `fabric.mod.json`, `pack.mcmeta`, language file, sounds.json, and core data-pack JSONs (dimensions, dimension_types, biomes, tags, advancement) are present.
- Block/item models, textures (PNG), and sound files (OGG) are large binary assets. If the GitHub Actions build or local run shows missing assets, download the complete project archive that was prepared with all textures/models and place the `src/main/resources` contents accordingly.

## Installation
1. Install **Fabric Loader** for Minecraft `1.21.4`.
2. Download **Fabric API** for `1.21.4`.
3. Place both `fabric-api-*.jar` and the built `beyond-the-stars-*.jar` into your `.minecraft/mods` folder.

## Implemented Features
- **5 Planetary Dimensions**: The Moon, Mars, Asteroid Belt, Europa, Vulcanis
- **48 Custom Blocks** with pixel-art textures
- **50 Custom Items** (materials, rockets, space suit, tools, etc.)
- **Functional Machines** with GUIs (Oxygen Generator, Fuel Refinery, Solar Generator, etc.)
- **Oxygen & Sealed Rooms** system with HUD
- **Multi-Tier Rocket Travel** with countdown and cross-dimension teleport
- **6 Custom Entities**
- Custom sounds, particles, research tech tree, discoveries, and more

## Project Structure
```
beyond-the-stars/
├── src/main/java/dev/beyondthestars/   # All Java sources (complete)
├── src/main/resources/
│   ├── assets/beyondthestars/         # Models, textures, lang, sounds
│   ├── data/beyondthestars/           # Dimensions, recipes, tags, worldgen
│   ├── fabric.mod.json
│   └── pack.mcmeta
├── build.gradle
├── gradle.properties
└── README.md
```

## License
MIT License — see `LICENSE`.

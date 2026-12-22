package dev.beyondthestars.worldgen;

import dev.beyondthestars.BeyondTheStarsMod;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.gen.GenerationStep;

public final class ModWorldGen {
    public static void register() {
        addOverworldOre("ore_titanium");
        addOverworldOre("ore_aluminum");
        addOverworldOre("ore_silicon");
        addOverworldOre("ore_uranium");
        BeyondTheStarsMod.LOGGER.info("Registered Overworld space ore generation.");
    }

    private static void addOverworldOre(String placedFeatureName) {
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Feature.UNDERGROUND_ORES,
                RegistryKey.of(RegistryKeys.PLACED_FEATURE, BeyondTheStarsMod.id(placedFeatureName))
        );
    }
}

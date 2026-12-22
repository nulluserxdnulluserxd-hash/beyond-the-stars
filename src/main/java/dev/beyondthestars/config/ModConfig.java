package dev.beyondthestars.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dev.beyondthestars.BeyondTheStarsMod;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class ModConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance()
            .getConfigDir().resolve("beyondthestars.json");

    private static ModConfig instance = new ModConfig();

    public boolean enableOxygenSystem = true;
    public int oxygenDrainIntervalTicks = 20;
    public int oxygenDrainPerInterval = 1;
    public int maxPlayerOxygen = 300;
    public int suffocationDamage = 2;

    public boolean enableEnvironmentalDamage = true;
    public float planetDifficultyMultiplier = 1.0f;
    public boolean enableMarsDustStorms = true;
    public boolean enableVulcanisHeatHazard = true;
    public boolean enableAsteroidRadiation = true;

    public int tier1FuelRequirement = 4;
    public int tier2FuelRequirement = 6;
    public int tier3FuelRequirement = 8;
    public int launchCountdownSeconds = 5;

    public int machineEnergyRateMultiplier = 1;
    public int solarPanelOutputPerTick = 8;
    public int coalGeneratorOutputPerTick = 20;
    public int electricFurnaceEnergyPerTick = 10;
    public int oxygenGeneratorRange = 16;
    public int maxSealedRoomBlocks = 512;

    public boolean generatePlanetaryStructures = true;
    public boolean spawnAlienCreatures = true;
    public double alienSpawnChanceMultiplier = 1.0;

    public boolean enableCustomGravity = true;
    public boolean enableDiscoveryRewards = true;
    public boolean enableAmbientAudio = true;

    public static ModConfig get() {
        return instance;
    }

    public static void load() {
        if (Files.exists(CONFIG_PATH)) {
            try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
                ModConfig loaded = GSON.fromJson(reader, ModConfig.class);
                if (loaded != null) {
                    instance = loaded;
                }
            } catch (IOException e) {
                BeyondTheStarsMod.LOGGER.warn("Failed to read config, using defaults: {}", e.getMessage());
            }
        }
        save();
    }

    public static void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                GSON.toJson(instance, writer);
            }
        } catch (IOException e) {
            BeyondTheStarsMod.LOGGER.warn("Failed to save config: {}", e.getMessage());
        }
    }
}

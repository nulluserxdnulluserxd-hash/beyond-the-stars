package dev.beyondthestars;

import dev.beyondthestars.blocks.ModBlocks;
import dev.beyondthestars.config.ModConfig;
import dev.beyondthestars.data.DiscoveryRegistry;
import dev.beyondthestars.data.PlayerSpaceData;
import dev.beyondthestars.data.ResearchTechTree;
import dev.beyondthestars.dimensions.ModDimensions;
import dev.beyondthestars.dimensions.PlanetEnvironmentManager;
import dev.beyondthestars.dimensions.PlanetRegistry;
import dev.beyondthestars.entities.ModEntities;
import dev.beyondthestars.items.ModItemGroups;
import dev.beyondthestars.items.ModItems;
import dev.beyondthestars.machines.ModBlockEntities;
import dev.beyondthestars.networking.ModNetworking;
import dev.beyondthestars.oxygen.OxygenSystem;
import dev.beyondthestars.particles.ModParticles;
import dev.beyondthestars.rockets.RocketLaunchManager;
import dev.beyondthestars.screens.ModScreenHandlers;
import dev.beyondthestars.sounds.ModSounds;
import dev.beyondthestars.worldgen.ModWorldGen;
import dev.beyondthestars.worldgen.SpaceStructureGenerator;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main server/common entrypoint for Beyond The Stars.
 */
public class BeyondTheStarsMod implements ModInitializer {
    public static final String MOD_ID = "beyondthestars";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Beyond The Stars — Space Exploration & Technology Expansion");

        ModConfig.load();
        ModSounds.register();
        ModParticles.register();
        ModBlocks.register();
        ModItems.register();
        ModItemGroups.register();
        ModBlockEntities.register();
        ModEntities.register();
        ModScreenHandlers.register();
        ModDimensions.register();
        PlanetRegistry.init();
        ResearchTechTree.init();
        DiscoveryRegistry.init();
        ModWorldGen.register();
        SpaceStructureGenerator.register();
        ModNetworking.registerServer();

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            OxygenSystem.tickServer(server);
            PlanetEnvironmentManager.tickServer(server);
            RocketLaunchManager.tickServer(server);
        });

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            PlayerSpaceData data = PlayerSpaceData.get(handler.player);
            ModNetworking.syncSpaceData(handler.player, data);
        });

        LOGGER.info("Beyond The Stars initialized successfully.");
    }
}

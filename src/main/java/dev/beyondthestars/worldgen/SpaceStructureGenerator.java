package dev.beyondthestars.worldgen;

import dev.beyondthestars.BeyondTheStarsMod;
import dev.beyondthestars.blocks.ModBlocks;
import dev.beyondthestars.config.ModConfig;
import dev.beyondthestars.dimensions.ModDimensions;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.minecraft.block.Blocks;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public final class SpaceStructureGenerator {
    public static void register() {
        ServerWorldEvents.LOAD.register((server, world) -> {
            if (!ModConfig.get().generatePlanetaryStructures) return;
            if (world.getRegistryKey().equals(ModDimensions.MOON)) {
                buildLandingPlatform(world, new BlockPos(0, 108, 0), ModBlocks.MOON_STONE.getDefaultState(), ModBlocks.STEEL_HULL.getDefaultState());
            } else if (world.getRegistryKey().equals(ModDimensions.MARS)) {
                buildLandingPlatform(world, new BlockPos(0, 108, 0), ModBlocks.ALIEN_RUIN_BRICK.getDefaultState(), ModBlocks.ALIEN_RUNE_BLOCK.getDefaultState());
            } else if (world.getRegistryKey().equals(ModDimensions.ASTEROID_BELT)) {
                buildLandingPlatform(world, new BlockPos(0, 108, 0), ModBlocks.REINFORCED_HULL.getDefaultState(), ModBlocks.STATION_LAMP.getDefaultState());
            } else if (world.getRegistryKey().equals(ModDimensions.EUROPA)) {
                buildLandingPlatform(world, new BlockPos(0, 108, 0), ModBlocks.EUROPA_FROST_STONE.getDefaultState(), ModBlocks.BIOLUMINESCENT_CORAL.getDefaultState());
            } else if (world.getRegistryKey().equals(ModDimensions.VULCANIS)) {
                buildLandingPlatform(world, new BlockPos(0, 108, 0), ModBlocks.VULCANIS_BASALT.getDefaultState(), ModBlocks.ALIEN_RUNE_BLOCK.getDefaultState());
            }
        });
        BeyondTheStarsMod.LOGGER.info("Registered planetary outpost & ruin generators.");
    }

    private static void buildLandingPlatform(ServerWorld world, BlockPos center, net.minecraft.block.BlockState wall, net.minecraft.block.BlockState accent) {
        if (world.getBlockState(center).isOf(ModBlocks.LAUNCH_PAD)) return;
        for (int dx = -4; dx <= 4; dx++) {
            for (int dz = -4; dz <= 4; dz++) {
                BlockPos floor = center.add(dx, 0, dz);
                if (Math.abs(dx) <= 1 && Math.abs(dz) <= 1) {
                    world.setBlockState(floor, ModBlocks.LAUNCH_PAD.getDefaultState());
                } else {
                    world.setBlockState(floor, wall);
                }
                for (int dy = 1; dy <= 4; dy++) {
                    world.setBlockState(floor.up(dy), Blocks.AIR.getDefaultState());
                }
            }
        }
        world.setBlockState(center.add(4, 1, 4), accent);
        world.setBlockState(center.add(-4, 1, 4), accent);
        world.setBlockState(center.add(4, 1, -4), accent);
        world.setBlockState(center.add(-4, 1, -4), accent);
    }
}

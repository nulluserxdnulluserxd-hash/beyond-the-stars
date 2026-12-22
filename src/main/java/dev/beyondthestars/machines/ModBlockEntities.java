package dev.beyondthestars.machines;

import dev.beyondthestars.BeyondTheStarsMod;
import dev.beyondthestars.blocks.ModBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ModBlockEntities {
    public static BlockEntityType<OxygenGeneratorBlockEntity> OXYGEN_GENERATOR;
    public static BlockEntityType<FuelRefineryBlockEntity> FUEL_REFINERY;
    public static BlockEntityType<SolarGeneratorBlockEntity> SOLAR_GENERATOR;
    public static BlockEntityType<BatteryBankBlockEntity> BATTERY_BANK;
    public static BlockEntityType<ElectricFurnaceBlockEntity> ELECTRIC_FURNACE;
    public static BlockEntityType<ResearchStationBlockEntity> RESEARCH_STATION;

    public static void register() {
        OXYGEN_GENERATOR = Registry.register(Registries.BLOCK_ENTITY_TYPE, BeyondTheStarsMod.id("oxygen_generator"),
                FabricBlockEntityTypeBuilder.create(OxygenGeneratorBlockEntity::new, ModBlocks.OXYGEN_GENERATOR, ModBlocks.OXYGEN_COMPRESSOR).build());
        FUEL_REFINERY = Registry.register(Registries.BLOCK_ENTITY_TYPE, BeyondTheStarsMod.id("fuel_refinery"),
                FabricBlockEntityTypeBuilder.create(FuelRefineryBlockEntity::new, ModBlocks.FUEL_REFINERY).build());
        SOLAR_GENERATOR = Registry.register(Registries.BLOCK_ENTITY_TYPE, BeyondTheStarsMod.id("solar_generator"),
                FabricBlockEntityTypeBuilder.create(SolarGeneratorBlockEntity::new, ModBlocks.SOLAR_GENERATOR, ModBlocks.COAL_GENERATOR).build());
        BATTERY_BANK = Registry.register(Registries.BLOCK_ENTITY_TYPE, BeyondTheStarsMod.id("battery_bank"),
                FabricBlockEntityTypeBuilder.create(BatteryBankBlockEntity::new, ModBlocks.BATTERY_BANK).build());
        ELECTRIC_FURNACE = Registry.register(Registries.BLOCK_ENTITY_TYPE, BeyondTheStarsMod.id("electric_furnace"),
                FabricBlockEntityTypeBuilder.create(ElectricFurnaceBlockEntity::new,
                        ModBlocks.ELECTRIC_FURNACE, ModBlocks.ORE_EXTRACTOR, ModBlocks.CIRCUIT_FABRICATOR,
                        ModBlocks.COMPONENT_ASSEMBLER, ModBlocks.MATERIAL_PROCESSOR, ModBlocks.ROBOTIC_MINER).build());
        RESEARCH_STATION = Registry.register(Registries.BLOCK_ENTITY_TYPE, BeyondTheStarsMod.id("research_station"),
                FabricBlockEntityTypeBuilder.create(ResearchStationBlockEntity::new, ModBlocks.RESEARCH_STATION).build());
        BeyondTheStarsMod.LOGGER.info("Registered Beyond The Stars block entities.");
    }
}

package dev.beyondthestars.blocks;

import dev.beyondthestars.BeyondTheStarsMod;
import dev.beyondthestars.machines.*;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public final class ModBlocks {
    public static final List<Block> ALL_BLOCKS = new ArrayList<>();

    // --- Planetary Terrain ---
    public static final Block MOON_REGOLITH = register("moon_regolith", Block::new, stone(1.2f, 2.0f, BlockSoundGroup.GRAVEL));
    public static final Block MOON_STONE = register("moon_stone", Block::new, stone(2.5f, 6.0f, BlockSoundGroup.STONE));
    public static final Block CRATER_BASALT = register("crater_basalt", Block::new, stone(3.0f, 7.0f, BlockSoundGroup.BASALT));
    public static final Block MARS_SAND = register("mars_sand", Block::new, stone(0.8f, 1.0f, BlockSoundGroup.SAND));
    public static final Block MARS_STONE = register("mars_stone", Block::new, stone(2.5f, 6.0f, BlockSoundGroup.STONE));
    public static final Block MARS_CANYON_ROCK = register("mars_canyon_rock", Block::new, stone(3.0f, 6.5f, BlockSoundGroup.STONE));
    public static final Block ASTEROID_ROCK = register("asteroid_rock", Block::new, stone(3.2f, 8.0f, BlockSoundGroup.STONE));
    public static final Block EUROPA_ICE = register("europa_ice", Block::new, stone(2.0f, 4.0f, BlockSoundGroup.GLASS));
    public static final Block EUROPA_FROST_STONE = register("europa_frost_stone", Block::new, stone(2.8f, 6.0f, BlockSoundGroup.STONE));
    public static final Block BIOLUMINESCENT_CORAL = register("bioluminescent_coral", Block::new, stone(1.0f, 2.0f, BlockSoundGroup.CORAL).luminance(s -> 11));
    public static final Block VULCANIS_BASALT = register("vulcanis_basalt", Block::new, stone(3.5f, 9.0f, BlockSoundGroup.BASALT));
    public static final Block VULCANIS_ASH = register("vulcanis_ash", Block::new, stone(0.9f, 1.5f, BlockSoundGroup.SAND));
    public static final Block ALIEN_RUIN_BRICK = register("alien_ruin_brick", Block::new, stone(4.0f, 12.0f, BlockSoundGroup.STONE));
    public static final Block ALIEN_RUNE_BLOCK = register("alien_rune_block", Block::new, stone(4.5f, 15.0f, BlockSoundGroup.STONE).luminance(s -> 9));

    // --- Ores ---
    public static final Block TITANIUM_ORE = registerOre("titanium_ore", 3.5f, 2, 5);
    public static final Block DEEPSLATE_TITANIUM_ORE = registerOre("deepslate_titanium_ore", 4.5f, 2, 5);
    public static final Block ALUMINUM_ORE = registerOre("aluminum_ore", 3.0f, 1, 3);
    public static final Block SILICON_ORE = registerOre("silicon_ore", 2.8f, 1, 3);
    public static final Block URANIUM_ORE = registerOre("uranium_ore", 4.5f, 3, 7);
    public static final Block LUNAR_ILMENITE_ORE = registerOre("lunar_ilmenite_ore", 3.5f, 2, 5);
    public static final Block MARS_COBALT_ORE = registerOre("mars_cobalt_ore", 4.0f, 3, 6);
    public static final Block ASTEROID_NICKEL_ORE = registerOre("asteroid_nickel_ore", 4.0f, 2, 5);
    public static final Block EUROPA_CRYO_ORE = registerOre("europa_cryo_ore", 3.8f, 3, 6);
    public static final Block VULCANIS_AETHERIUM_ORE = registerOre("vulcanis_aetherium_ore", 5.5f, 5, 9);
    public static final Block METEORIC_IRON_ORE = registerOre("meteoric_iron_ore", 4.0f, 2, 5);

    // --- Space Station & Infrastructure ---
    public static final Block STEEL_HULL = register("steel_hull", Block::new, metal(4.5f, 10.0f));
    public static final Block REINFORCED_HULL = register("reinforced_hull", Block::new, metal(6.5f, 20.0f));
    public static final Block STATION_CORRIDOR_PANEL = register("station_corridor_panel", Block::new, metal(3.5f, 8.0f));
    public static final Block OBSERVATION_GLASS = register("observation_glass", TransparentBlock::new,
            AbstractBlock.Settings.create().strength(1.5f, 4.0f).sounds(BlockSoundGroup.GLASS).nonOpaque());
    public static final Block STATION_FLOOR_GRATE = register("station_floor_grate", Block::new, metal(3.0f, 6.0f));
    public static final Block STATION_LAMP = register("station_lamp", Block::new, metal(2.0f, 5.0f).luminance(s -> 15));
    public static final Block LAUNCH_PAD = register("launch_pad", LaunchPadBlock::new, metal(5.0f, 15.0f));
    public static final Block FUEL_PIPE = register("fuel_pipe", Block::new, metal(2.5f, 6.0f));
    public static final Block CARGO_CRATE = register("cargo_crate", Block::new, metal(3.5f, 8.0f));
    public static final Block AIRLOCK_DOOR = register("airlock_door", AirlockDoorBlock::new, metal(5.0f, 12.0f).nonOpaque());

    // --- Functional Machines ---
    public static final Block ORE_EXTRACTOR = register("ore_extractor",
            s -> new MachineBlock(s, (p, st) -> new ElectricFurnaceBlockEntity(p, st, "Ore Extractor")), metal(4.0f, 9.0f));
    public static final Block ELECTRIC_FURNACE = register("electric_furnace",
            s -> new MachineBlock(s, (p, st) -> new ElectricFurnaceBlockEntity(p, st, "Electric Furnace")), metal(4.0f, 9.0f));
    public static final Block COAL_GENERATOR = register("coal_generator",
            s -> new MachineBlock(s, SolarGeneratorBlockEntity::new), metal(4.0f, 9.0f));
    public static final Block SOLAR_GENERATOR = register("solar_generator",
            s -> new MachineBlock(s, SolarGeneratorBlockEntity::new), metal(3.0f, 6.0f));
    public static final Block BATTERY_BANK = register("battery_bank",
            s -> new MachineBlock(s, BatteryBankBlockEntity::new), metal(4.5f, 10.0f));
    public static final Block OXYGEN_GENERATOR = register("oxygen_generator",
            s -> new MachineBlock(s, OxygenGeneratorBlockEntity::new), metal(4.0f, 9.0f));
    public static final Block OXYGEN_COMPRESSOR = register("oxygen_compressor",
            s -> new MachineBlock(s, OxygenGeneratorBlockEntity::new), metal(4.0f, 9.0f));
    public static final Block FUEL_REFINERY = register("fuel_refinery",
            s -> new MachineBlock(s, FuelRefineryBlockEntity::new), metal(4.5f, 10.0f));
    public static final Block CIRCUIT_FABRICATOR = register("circuit_fabricator",
            s -> new MachineBlock(s, (p, st) -> new ElectricFurnaceBlockEntity(p, st, "Circuit Fabricator")), metal(4.0f, 9.0f));
    public static final Block COMPONENT_ASSEMBLER = register("component_assembler",
            s -> new MachineBlock(s, (p, st) -> new ElectricFurnaceBlockEntity(p, st, "Component Assembler")), metal(4.5f, 10.0f));
    public static final Block RESEARCH_STATION = register("research_station",
            s -> new MachineBlock(s, ResearchStationBlockEntity::new), metal(4.0f, 10.0f).luminance(s -> 6));
    public static final Block MATERIAL_PROCESSOR = register("material_processor",
            s -> new MachineBlock(s, (p, st) -> new ElectricFurnaceBlockEntity(p, st, "Material Processor")), metal(4.5f, 10.0f));
    public static final Block ROBOTIC_MINER = register("robotic_miner",
            s -> new MachineBlock(s, (p, st) -> new ElectricFurnaceBlockEntity(p, st, "Robotic Miner")), metal(5.0f, 12.0f));

    private static AbstractBlock.Settings stone(float hardness, float resistance, BlockSoundGroup sound) {
        return AbstractBlock.Settings.create().strength(hardness, resistance).requiresTool().sounds(sound);
    }

    private static AbstractBlock.Settings metal(float hardness, float resistance) {
        return AbstractBlock.Settings.create().strength(hardness, resistance).requiresTool().sounds(BlockSoundGroup.METAL);
    }

    private static Block registerOre(String name, float hardness, int minXp, int maxXp) {
        return register(name,
                s -> new ExperienceDroppingBlock(UniformIntProvider.create(minXp, maxXp), s),
                stone(hardness, 4.0f, BlockSoundGroup.STONE));
    }

    private static Block register(String name, Function<AbstractBlock.Settings, Block> factory, AbstractBlock.Settings settings) {
        Identifier id = BeyondTheStarsMod.id(name);
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, id);
        Block block = Registry.register(Registries.BLOCK, blockKey, factory.apply(settings.registryKey(blockKey)));
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, id);
        Registry.register(Registries.ITEM, itemKey, new BlockItem(block, new Item.Settings().useBlockPrefixedTranslationKey().registryKey(itemKey)));
        ALL_BLOCKS.add(block);
        return block;
    }

    public static void register() {
        BeyondTheStarsMod.LOGGER.info("Registered {} Beyond The Stars blocks.", ALL_BLOCKS.size());
    }
}

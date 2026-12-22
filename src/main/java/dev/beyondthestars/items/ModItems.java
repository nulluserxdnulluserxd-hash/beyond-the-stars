package dev.beyondthestars.items;

import dev.beyondthestars.BeyondTheStarsMod;
import dev.beyondthestars.rockets.RocketTier;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public final class ModItems {
    public static final List<Item> ALL_ITEMS = new ArrayList<>();

    public static final Item RAW_TITANIUM = register("raw_titanium", Item::new, new Item.Settings());
    public static final Item TITANIUM_INGOT = register("titanium_ingot", Item::new, new Item.Settings());
    public static final Item RAW_ALUMINUM = register("raw_aluminum", Item::new, new Item.Settings());
    public static final Item ALUMINUM_INGOT = register("aluminum_ingot", Item::new, new Item.Settings());
    public static final Item RAW_SILICON = register("raw_silicon", Item::new, new Item.Settings());
    public static final Item SILICON_WAFER = register("silicon_wafer", Item::new, new Item.Settings());
    public static final Item RAW_URANIUM = register("raw_uranium", Item::new, new Item.Settings());
    public static final Item ENRICHED_URANIUM = register("enriched_uranium", Item::new, new Item.Settings());
    public static final Item ILMENITE_DUST = register("ilmenite_dust", Item::new, new Item.Settings());
    public static final Item COBALT_INGOT = register("cobalt_ingot", Item::new, new Item.Settings());
    public static final Item CRYO_CRYSTAL = register("cryo_crystal", Item::new, new Item.Settings());
    public static final Item AETHERIUM_SHARD = register("aetherium_shard", Item::new, new Item.Settings());
    public static final Item METEORIC_IRON_INGOT = register("meteoric_iron_ingot", Item::new, new Item.Settings());
    public static final Item AEROSPACE_ALLOY = register("aerospace_alloy", Item::new, new Item.Settings());
    public static final Item CARBON_FIBER = register("carbon_fiber", Item::new, new Item.Settings());
    public static final Item ROCKET_FUEL_CELL = register("rocket_fuel_cell", Item::new, new Item.Settings());
    public static final Item CRYO_FUEL_CELL = register("cryo_fuel_cell", Item::new, new Item.Settings());
    public static final Item ALIEN_ARTIFACT = register("alien_artifact", Item::new, new Item.Settings());
    public static final Item RESEARCH_DATA_CHIP = register("research_data_chip", Item::new, new Item.Settings());
    public static final Item STAR_BLUEPRINT = register("star_blueprint", Item::new, new Item.Settings());

    public static final Item BASIC_CIRCUIT = register("basic_circuit", Item::new, new Item.Settings());
    public static final Item ADVANCED_CIRCUIT = register("advanced_circuit", Item::new, new Item.Settings());
    public static final Item QUANTUM_CIRCUIT = register("quantum_circuit", Item::new, new Item.Settings());
    public static final Item ROCKET_ENGINE_MK1 = register("rocket_engine_mk1", Item::new, new Item.Settings());
    public static final Item ROCKET_ENGINE_MK2 = register("rocket_engine_mk2", Item::new, new Item.Settings());
    public static final Item ROCKET_ENGINE_MK3 = register("rocket_engine_mk3", Item::new, new Item.Settings());
    public static final Item FUEL_TANK_SMALL = register("fuel_tank_small", Item::new, new Item.Settings());
    public static final Item FUEL_TANK_LARGE = register("fuel_tank_large", Item::new, new Item.Settings());
    public static final Item GUIDANCE_COMPUTER = register("guidance_computer", Item::new, new Item.Settings());
    public static final Item ROCKET_NOSE_CONE = register("rocket_nose_cone", Item::new, new Item.Settings());
    public static final Item LANDING_THRUSTER = register("landing_thruster", Item::new, new Item.Settings());
    public static final Item CARGO_BAY_MODULE = register("cargo_bay_module", Item::new, new Item.Settings());

    public static final Item ROCKET_TIER_1 = register("rocket_tier_1", s -> new RocketItem(s, RocketTier.TIER_1), new Item.Settings().maxCount(1));
    public static final Item ROCKET_TIER_2 = register("rocket_tier_2", s -> new RocketItem(s, RocketTier.TIER_2), new Item.Settings().maxCount(1));
    public static final Item ROCKET_TIER_3 = register("rocket_tier_3", s -> new RocketItem(s, RocketTier.TIER_3), new Item.Settings().maxCount(1));

    public static final Item SPACE_HELMET = register("space_helmet",
            s -> new ArmorItem(ModArmorMaterials.SPACE_SUIT, EquipmentType.HELMET, s), new Item.Settings().maxCount(1));
    public static final Item SPACE_CHESTPLATE = register("space_chestplate",
            s -> new ArmorItem(ModArmorMaterials.SPACE_SUIT, EquipmentType.CHESTPLATE, s), new Item.Settings().maxCount(1));
    public static final Item SPACE_LEGGINGS = register("space_leggings",
            s -> new ArmorItem(ModArmorMaterials.SPACE_SUIT, EquipmentType.LEGGINGS, s), new Item.Settings().maxCount(1));
    public static final Item SPACE_BOOTS = register("space_boots",
            s -> new ArmorItem(ModArmorMaterials.SPACE_SUIT, EquipmentType.BOOTS, s), new Item.Settings().maxCount(1));
    public static final Item GRAVITY_BOOTS = register("gravity_boots",
            s -> new ArmorItem(ModArmorMaterials.SPACE_SUIT, EquipmentType.BOOTS, s), new Item.Settings().maxCount(1));
    public static final Item OXYGEN_TANK_MK1 = register("oxygen_tank_mk1", s -> new OxygenTankItem(s, 100), new Item.Settings().maxCount(1));
    public static final Item OXYGEN_TANK_MK2 = register("oxygen_tank_mk2", s -> new OxygenTankItem(s, 250), new Item.Settings().maxCount(1));
    public static final Item RADIATION_SHIELD = register("radiation_shield", Item::new, new Item.Settings().maxCount(1));

    public static final Item TITANIUM_DRILL = register("titanium_drill", Item::new, new Item.Settings().maxDamage(950));
    public static final Item LASER_MINING_TOOL = register("laser_mining_tool", Item::new, new Item.Settings().maxDamage(1600));
    public static final Item SPACE_MULTITOOL = register("space_multitool", Item::new, new Item.Settings().maxDamage(1200));
    public static final Item PLANET_SCANNER = register("planet_scanner", PlanetScannerItem::new, new Item.Settings().maxCount(1));
    public static final Item RESOURCE_DETECTOR = register("resource_detector", Item::new, new Item.Settings().maxCount(1));
    public static final Item REPAIR_WRENCH = register("repair_wrench", Item::new, new Item.Settings().maxCount(1));
    public static final Item COMM_DEVICE = register("comm_device", Item::new, new Item.Settings().maxCount(1));

    private static Item register(String name, Function<Item.Settings, Item> factory, Item.Settings settings) {
        Identifier id = BeyondTheStarsMod.id(name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        Item item = Registry.register(Registries.ITEM, key, factory.apply(settings.registryKey(key)));
        ALL_ITEMS.add(item);
        return item;
    }

    public static void register() {
        BeyondTheStarsMod.LOGGER.info("Registered {} Beyond The Stars items.", ALL_ITEMS.size());
    }
}

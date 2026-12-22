package dev.beyondthestars.dimensions;

import dev.beyondthestars.BeyondTheStarsMod;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.World;
import net.minecraft.world.dimension.DimensionType;

public final class ModDimensions {
    public static final RegistryKey<World> MOON = worldKey("moon");
    public static final RegistryKey<World> MARS = worldKey("mars");
    public static final RegistryKey<World> ASTEROID_BELT = worldKey("asteroid_belt");
    public static final RegistryKey<World> EUROPA = worldKey("europa");
    public static final RegistryKey<World> VULCANIS = worldKey("vulcanis");

    public static final RegistryKey<DimensionType> MOON_TYPE = typeKey("moon");
    public static final RegistryKey<DimensionType> MARS_TYPE = typeKey("mars");
    public static final RegistryKey<DimensionType> ASTEROID_BELT_TYPE = typeKey("asteroid_belt");
    public static final RegistryKey<DimensionType> EUROPA_TYPE = typeKey("europa");
    public static final RegistryKey<DimensionType> VULCANIS_TYPE = typeKey("vulcanis");

    private static RegistryKey<World> worldKey(String name) {
        return RegistryKey.of(RegistryKeys.WORLD, BeyondTheStarsMod.id(name));
    }

    private static RegistryKey<DimensionType> typeKey(String name) {
        return RegistryKey.of(RegistryKeys.DIMENSION_TYPE, BeyondTheStarsMod.id(name));
    }

    public static void register() {
        BeyondTheStarsMod.LOGGER.info("Registered 5 planetary dimension keys (Moon, Mars, Asteroid Belt, Europa, Vulcanis).");
    }
}

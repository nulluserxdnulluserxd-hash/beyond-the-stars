package dev.beyondthestars.dimensions;

import net.minecraft.registry.RegistryKey;
import net.minecraft.world.World;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public final class PlanetRegistry {
    public record PlanetInfo(
            String id,
            String displayName,
            RegistryKey<World> dimensionKey,
            int requiredRocketTier,
            double gravityMultiplier,
            boolean breathable,
            boolean requiresRadiationShield,
            boolean requiresThermalProtection,
            int temperatureCelsius,
            String discoveryId,
            String summary,
            int mapColorHex
    ) {}

    private static final Map<String, PlanetInfo> PLANETS = new LinkedHashMap<>();

    public static void init() {
        PLANETS.clear();
        register(new PlanetInfo(
                "overworld", "Earth (Overworld)", World.OVERWORLD,
                1, 1.0, true, false, false, 18,
                "overworld_meteor", "Home planet with breathable atmosphere and launch facilities.", 0x3B82F6
        ));
        register(new PlanetInfo(
                "moon", "The Moon", ModDimensions.MOON,
                1, 0.165, false, false, false, -130,
                "moon_touchdown", "Cratered lunar plains, low gravity, ilmenite ore, and abandoned outposts.", 0xCBD5E1
        ));
        register(new PlanetInfo(
                "asteroid_belt", "Asteroid Belt", ModDimensions.ASTEROID_BELT,
                1, 0.08, false, true, false, -195,
                "asteroid_belt_arrival", "Floating nickel-platinum asteroids, uranium cores, and derelict beacons.", 0x94A3B8
        ));
        register(new PlanetInfo(
                "mars", "Mars", ModDimensions.MARS,
                2, 0.38, false, false, false, -63,
                "mars_red_horizon", "Red deserts, dust storms, subsurface ice, cobalt, and ancient alien ruins.", 0xD97706
        ));
        register(new PlanetInfo(
                "europa", "Europa", ModDimensions.EUROPA,
                2, 0.134, false, true, false, -170,
                "europa_surface", "Glacial crust concealing a bioluminescent alien subsurface ocean.", 0x38BDF8
        ));
        register(new PlanetInfo(
                "vulcanis", "Vulcanis", ModDimensions.VULCANIS,
                3, 0.92, false, true, true, 410,
                "vulcanis_caldera", "Volcanic exoplanet with basalt calderas, lava seas, and aetherium crystals.", 0xEF4444
        ));
    }

    private static void register(PlanetInfo info) {
        PLANETS.put(info.id(), info);
    }

    public static PlanetInfo get(String id) {
        return PLANETS.get(id);
    }

    public static PlanetInfo byWorld(RegistryKey<World> key) {
        for (PlanetInfo info : PLANETS.values()) {
            if (info.dimensionKey().equals(key)) {
                return info;
            }
        }
        return PLANETS.get("overworld");
    }

    public static Collection<PlanetInfo> all() {
        return PLANETS.values();
    }
}

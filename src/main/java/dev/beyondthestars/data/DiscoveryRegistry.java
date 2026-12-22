package dev.beyondthestars.data;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public final class DiscoveryRegistry {
    public record DiscoveryEntry(String id, String title, String planetId, String description, int researchPoints) {}

    private static final Map<String, DiscoveryEntry> ENTRIES = new LinkedHashMap<>();

    public static void init() {
        ENTRIES.clear();
        add("overworld_meteor", "Fallen Star Fragment", "overworld", "Analyzed meteoric iron from an ancient impact site.", 15);
        add("moon_touchdown", "One Small Step", "moon", "Landed safely on the cratered plains of the Moon.", 50);
        add("moon_outpost", "Abandoned Lunar Outpost", "moon", "Uncovered research logs left inside a sealed lunar bunker.", 75);
        add("mars_red_horizon", "The Red Horizon", "mars", "Braved the iron-oxide deserts and dust storms of Mars.", 90);
        add("mars_alien_ruins", "Echoes of Mars", "mars", "Discovered carved sandstone ruins predating human history.", 120);
        add("asteroid_belt_arrival", "Drift Among Giants", "asteroid_belt", "Navigated the fractured mineral fields of the Asteroid Belt.", 100);
        add("asteroid_derelict", "Derelict Mining Beacon", "asteroid_belt", "Salvaged telemetry data from an automated void station.", 130);
        add("europa_surface", "Frozen Shell", "europa", "Stepped onto Europa's cracked glacial crust.", 110);
        add("europa_ocean", "Bioluminescent Depths", "europa", "Entered the alien subsurface ocean beneath Europa's ice.", 150);
        add("vulcanis_caldera", "Heart of Vulcanis", "vulcanis", "Reached the obsidian calderas of the volcanic exoplanet Vulcanis.", 200);
    }

    private static void add(String id, String title, String planet, String desc, int points) {
        ENTRIES.put(id, new DiscoveryEntry(id, title, planet, desc, points));
    }

    public static DiscoveryEntry get(String id) {
        return ENTRIES.get(id);
    }

    public static Collection<DiscoveryEntry> all() {
        return ENTRIES.values();
    }
}

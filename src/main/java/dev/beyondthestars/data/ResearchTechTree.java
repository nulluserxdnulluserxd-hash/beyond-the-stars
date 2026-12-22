package dev.beyondthestars.data;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ResearchTechTree {
    public record TechNode(
            String id,
            String name,
            String description,
            int cost,
            List<String> prerequisites,
            String unlocks
    ) {}

    private static final Map<String, TechNode> NODES = new LinkedHashMap<>();

    public static void init() {
        NODES.clear();
        add("metallurgy", "Aerospace Metallurgy", "Refine titanium, aluminum, and aerospace alloys for spacecraft hulls.", 0, List.of(), "Steel Hull, Aerospace Alloy");
        add("basic_rocketry", "Orbital Rocketry Mk I", "Assemble Tier 1 rockets capable of reaching the Moon and Asteroid Belt.", 50, List.of("metallurgy"), "Rocket Tier 1, Launch Pad");
        add("life_support", "Sealed Life Support", "Produce pressurized oxygen tanks and room-sealing Oxygen Generators.", 60, List.of("metallurgy"), "Oxygen Generator, Space Suit");
        add("advanced_circuits", "Integrated Avionics", "Fabricate advanced silicon circuits and guidance computers.", 100, List.of("basic_rocketry"), "Advanced Circuit, Guidance Computer");
        add("interplanetary_flight", "Interplanetary Propulsion", "Unlock cryo-fueled Tier 2 rockets for Mars and Europa expeditions.", 160, List.of("advanced_circuits", "life_support"), "Rocket Tier 2, Cryo Fuel");
        add("radiation_shielding", "Thermal & Void Shielding", "Construct radiation shields and reinforced thermal plating.", 180, List.of("advanced_circuits"), "Radiation Shield, Gravity Boots");
        add("quantum_navigation", "Quantum Navigation", "Unlock Tier 3 rockets to reach the volcanic exoplanet Vulcanis.", 280, List.of("interplanetary_flight", "radiation_shielding"), "Rocket Tier 3, Quantum Circuit");
    }

    private static void add(String id, String name, String desc, int cost, List<String> prereqs, String unlocks) {
        NODES.put(id, new TechNode(id, name, desc, cost, prereqs, unlocks));
    }

    public static TechNode get(String id) {
        return NODES.get(id);
    }

    public static Collection<TechNode> all() {
        return NODES.values();
    }
}

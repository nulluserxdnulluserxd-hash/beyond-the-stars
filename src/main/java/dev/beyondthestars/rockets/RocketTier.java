package dev.beyondthestars.rockets;

import dev.beyondthestars.config.ModConfig;

public enum RocketTier {
    TIER_1(1, "Mk I Orbital Rocket", 4, 9),
    TIER_2(2, "Mk II Interplanetary Rocket", 6, 18),
    TIER_3(3, "Mk III Deep-Space Rocket", 8, 27);

    private final int level;
    private final String displayName;
    private final int defaultFuelRequired;
    private final int cargoSlots;

    RocketTier(int level, String displayName, int defaultFuelRequired, int cargoSlots) {
        this.level = level;
        this.displayName = displayName;
        this.defaultFuelRequired = defaultFuelRequired;
        this.cargoSlots = cargoSlots;
    }

    public int getLevel() {
        return level;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getFuelRequired() {
        return switch (this) {
            case TIER_1 -> ModConfig.get().tier1FuelRequirement;
            case TIER_2 -> ModConfig.get().tier2FuelRequirement;
            case TIER_3 -> ModConfig.get().tier3FuelRequirement;
        };
    }

    public int getCargoSlots() {
        return cargoSlots;
    }

    public static RocketTier byLevel(int level) {
        return switch (level) {
            case 2 -> TIER_2;
            case 3 -> TIER_3;
            default -> TIER_1;
        };
    }
}

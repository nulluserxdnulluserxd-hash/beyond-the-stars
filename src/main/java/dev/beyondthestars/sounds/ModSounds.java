package dev.beyondthestars.sounds;

import dev.beyondthestars.BeyondTheStarsMod;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public final class ModSounds {
    public static final SoundEvent ROCKET_IGNITION = register("rocket_ignition");
    public static final SoundEvent ROCKET_LAUNCH = register("rocket_launch");
    public static final SoundEvent OXYGEN_BREATHE = register("oxygen_breathe");
    public static final SoundEvent MACHINE_HUM = register("machine_hum");
    public static final SoundEvent MOON_WIND = register("moon_wind");
    public static final SoundEvent MARS_DUST_STORM = register("mars_dust_storm");
    public static final SoundEvent EUROPA_UNDERWATER = register("europa_underwater");
    public static final SoundEvent ALIEN_CHIRP = register("alien_chirp");
    public static final SoundEvent UI_CLICK = register("ui_click");
    public static final SoundEvent SCANNER_PING = register("scanner_ping");

    private static SoundEvent register(String name) {
        Identifier id = BeyondTheStarsMod.id(name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void register() {
        BeyondTheStarsMod.LOGGER.info("Registered Beyond The Stars sound events.");
    }
}

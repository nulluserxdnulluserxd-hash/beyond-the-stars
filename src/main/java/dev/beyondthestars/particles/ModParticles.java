package dev.beyondthestars.particles;

import dev.beyondthestars.BeyondTheStarsMod;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ModParticles {
    public static final SimpleParticleType ROCKET_EXHAUST = register("rocket_exhaust");
    public static final SimpleParticleType OXYGEN_BUBBLE = register("oxygen_bubble");
    public static final SimpleParticleType MARS_DUST = register("mars_dust");
    public static final SimpleParticleType EUROPA_SPORE = register("europa_spore");
    public static final SimpleParticleType VULCANIS_EMBER = register("vulcanis_ember");

    private static SimpleParticleType register(String name) {
        return Registry.register(
                Registries.PARTICLE_TYPE,
                BeyondTheStarsMod.id(name),
                FabricParticleTypes.simple()
        );
    }

    public static void register() {
        BeyondTheStarsMod.LOGGER.info("Registered Beyond The Stars particles.");
    }
}

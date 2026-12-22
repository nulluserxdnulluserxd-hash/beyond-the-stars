package dev.beyondthestars.rockets;

import dev.beyondthestars.BeyondTheStarsMod;
import dev.beyondthestars.dimensions.PlanetRegistry;
import dev.beyondthestars.entities.RocketEntity;
import dev.beyondthestars.particles.ModParticles;
import dev.beyondthestars.sounds.ModSounds;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class RocketLaunchManager {
    private record ActiveLaunch(UUID rocketId, UUID pilotId, String targetPlanetId, int countdownTicks, int liftoffTicks) {}

    private static final Map<UUID, ActiveLaunch> LAUNCHES = new ConcurrentHashMap<>();

    public static void initiateLaunch(ServerPlayerEntity pilot, RocketEntity rocket, String targetPlanetId) {
        PlanetRegistry.PlanetInfo target = PlanetRegistry.get(targetPlanetId);
        if (target == null) {
            pilot.sendMessage(Text.literal("Unknown destination: " + targetPlanetId), false);
            return;
        }
        if (rocket.getTier().getLevel() < target.requiredRocketTier()) {
            pilot.sendMessage(Text.literal("This rocket requires Tier " + target.requiredRocketTier() + " to reach " + target.displayName() + "."), false);
            return;
        }
        if (!rocket.hasEnoughFuel()) {
            pilot.sendMessage(Text.literal("Insufficient fuel! Load " + rocket.getTier().getFuelRequired() + " fuel cells before launch."), false);
            return;
        }

        int countdown = 100;
        LAUNCHES.put(rocket.getUuid(), new ActiveLaunch(rocket.getUuid(), pilot.getUuid(), targetPlanetId, countdown, 0));
        rocket.setLaunching(true);
        pilot.getServerWorld().playSound(null, rocket.getBlockPos(), ModSounds.ROCKET_IGNITION, SoundCategory.BLOCKS, 1.5f, 1.0f);
        pilot.sendMessage(Text.literal("Launch sequence initiated for " + target.displayName() + "!"), true);
    }

    public static void tickServer(MinecraftServer server) {
        Iterator<Map.Entry<UUID, ActiveLaunch>> it = LAUNCHES.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<UUID, ActiveLaunch> entry = it.next();
            ActiveLaunch launch = entry.getValue();
            ServerPlayerEntity pilot = server.getPlayerManager().getPlayer(launch.pilotId());
            if (pilot == null) {
                it.remove();
                continue;
            }
            ServerWorld world = pilot.getServerWorld();
            Entity entity = world.getEntity(launch.rocketId());
            if (!(entity instanceof RocketEntity rocket)) {
                it.remove();
                continue;
            }

            if (launch.countdownTicks() > 0) {
                int remaining = launch.countdownTicks() - 1;
                if (remaining % 20 == 0) {
                    int sec = remaining / 20;
                    pilot.sendMessage(Text.literal(sec > 0 ? "T-" + sec + "..." : "IGNITION!"), true);
                }
                world.spawnParticles(ModParticles.ROCKET_EXHAUST,
                        rocket.getX(), rocket.getY() + 0.2, rocket.getZ(),
                        6, 0.35, 0.1, 0.35, 0.05);
                entry.setValue(new ActiveLaunch(launch.rocketId(), launch.pilotId(), launch.targetPlanetId(), remaining, 0));
            } else {
                int liftoff = launch.liftoffTicks() + 1;
                if (liftoff == 1) {
                    world.playSound(null, rocket.getBlockPos(), ModSounds.ROCKET_LAUNCH, SoundCategory.BLOCKS, 2.5f, 0.9f);
                }
                rocket.addVelocity(0, 0.09, 0);
                rocket.velocityModified = true;
                world.spawnParticles(ModParticles.ROCKET_EXHAUST,
                        rocket.getX(), rocket.getY() - 0.2, rocket.getZ(),
                        12, 0.4, 0.3, 0.4, 0.12);

                if (liftoff >= 70 || rocket.getY() > world.getTopYInclusive() + 20) {
                    completeTravel(server, pilot, rocket, launch.targetPlanetId());
                    it.remove();
                } else {
                    entry.setValue(new ActiveLaunch(launch.rocketId(), launch.pilotId(), launch.targetPlanetId(), 0, liftoff));
                }
            }
        }
    }

    public static void completeTravel(MinecraftServer server, ServerPlayerEntity pilot, RocketEntity rocket, String planetId) {
        PlanetRegistry.PlanetInfo target = PlanetRegistry.get(planetId);
        if (target == null) return;
        ServerWorld destWorld = server.getWorld(target.dimensionKey());
        if (destWorld == null) {
            BeyondTheStarsMod.LOGGER.error("Target dimension not found: {}", target.dimensionKey());
            return;
        }
        rocket.consumeFuelForLaunch();
        rocket.setLaunching(false);
        BlockPos landPos = new BlockPos(0, 110, 0);
        if (planetId.equals("overworld")) {
            landPos = destWorld.getSpawnPos().up(15);
        }
        pilot.teleport(destWorld, landPos.getX() + 0.5, landPos.getY(), landPos.getZ() + 0.5, Set.of(), pilot.getYaw(), pilot.getPitch(), false);
        rocket.discard();
        pilot.sendMessage(Text.literal("Arrived at " + target.displayName() + "! Safe landing sequence complete."), false);
    }
}

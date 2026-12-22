package dev.beyondthestars.dimensions;

import dev.beyondthestars.config.ModConfig;
import dev.beyondthestars.data.PlayerSpaceData;
import dev.beyondthestars.items.ModItems;
import dev.beyondthestars.networking.ModNetworking;
import dev.beyondthestars.particles.ModParticles;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;

public final class PlanetEnvironmentManager {
    private static final double BASE_GRAVITY = 0.08;
    private static int tickCounter = 0;

    public static void tickServer(MinecraftServer server) {
        tickCounter++;
        boolean doHazardCheck = (tickCounter % 40 == 0);
        boolean doParticleTick = (tickCounter % 10 == 0);

        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            ServerWorld world = player.getServerWorld();
            PlanetRegistry.PlanetInfo planet = PlanetRegistry.byWorld(world.getRegistryKey());

            PlayerSpaceData data = PlayerSpaceData.get(player);
            if (planet.discoveryId() != null && !planet.id().equals("overworld")) {
                if (data.unlockDiscovery(planet.discoveryId())) {
                    ModNetworking.syncSpaceData(player, data);
                }
            }

            if (ModConfig.get().enableCustomGravity) {
                EntityAttributeInstance gravityAttr = player.getAttributeInstance(EntityAttributes.GRAVITY);
                if (gravityAttr != null) {
                    boolean wearingGravityBoots = player.getEquippedStack(EquipmentSlot.FEET).isOf(ModItems.GRAVITY_BOOTS);
                    double target = wearingGravityBoots ? BASE_GRAVITY : (BASE_GRAVITY * planet.gravityMultiplier());
                    if (Math.abs(gravityAttr.getBaseValue() - target) > 0.001) {
                        gravityAttr.setBaseValue(target);
                    }
                }
            }

            if (doHazardCheck && ModConfig.get().enableEnvironmentalDamage && !player.isCreative() && !player.isSpectator()) {
                boolean hasFullSuit = player.getEquippedStack(EquipmentSlot.HEAD).isOf(ModItems.SPACE_HELMET)
                        && player.getEquippedStack(EquipmentSlot.CHEST).isOf(ModItems.SPACE_CHESTPLATE)
                        && player.getEquippedStack(EquipmentSlot.LEGS).isOf(ModItems.SPACE_LEGGINGS)
                        && (player.getEquippedStack(EquipmentSlot.FEET).isOf(ModItems.SPACE_BOOTS)
                        || player.getEquippedStack(EquipmentSlot.FEET).isOf(ModItems.GRAVITY_BOOTS));

                boolean hasRadShield = player.getInventory().contains(ModItems.RADIATION_SHIELD.getDefaultStack());

                if (planet.requiresRadiationShield() && ModConfig.get().enableAsteroidRadiation && !hasRadShield) {
                    player.damage(world, world.getDamageSources().magic(), 1.5f * ModConfig.get().planetDifficultyMultiplier);
                }
                if (planet.requiresThermalProtection() && ModConfig.get().enableVulcanisHeatHazard && !hasFullSuit) {
                    player.damage(world, world.getDamageSources().onFire(), 2.0f * ModConfig.get().planetDifficultyMultiplier);
                }
            }

            if (doParticleTick) {
                if (planet.id().equals("mars") && ModConfig.get().enableMarsDustStorms) {
                    world.spawnParticles(ModParticles.MARS_DUST,
                            player.getX(), player.getY() + 1.5, player.getZ(),
                            4, 6.0, 2.0, 6.0, 0.08);
                } else if (planet.id().equals("europa") && player.isSubmergedInWater()) {
                    world.spawnParticles(ModParticles.EUROPA_SPORE,
                            player.getX(), player.getY() + 1.0, player.getZ(),
                            3, 4.0, 2.0, 4.0, 0.01);
                } else if (planet.id().equals("vulcanis")) {
                    world.spawnParticles(ModParticles.VULCANIS_EMBER,
                            player.getX(), player.getY() + 1.0, player.getZ(),
                            4, 5.0, 2.5, 5.0, 0.03);
                }
            }
        }
    }
}

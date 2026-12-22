package dev.beyondthestars.oxygen;

import dev.beyondthestars.config.ModConfig;
import dev.beyondthestars.data.PlayerSpaceData;
import dev.beyondthestars.dimensions.PlanetRegistry;
import dev.beyondthestars.items.ModItems;
import dev.beyondthestars.networking.ModNetworking;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;

public final class OxygenSystem {
    private static int tickCounter = 0;

    public static void tickServer(MinecraftServer server) {
        if (!ModConfig.get().enableOxygenSystem) return;
        tickCounter++;
        if (tickCounter % ModConfig.get().oxygenDrainIntervalTicks != 0) return;

        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            if (player.isCreative() || player.isSpectator()) continue;

            PlayerSpaceData data = PlayerSpaceData.get(player);
            PlanetRegistry.PlanetInfo planet = PlanetRegistry.byWorld(player.getServerWorld().getRegistryKey());

            boolean safeToBreathe = planet.breathable()
                    || SealedRoomChecker.isInSealedOxygenatedRoom(player.getServerWorld(), player.getBlockPos());

            if (safeToBreathe) {
                if (data.getOxygen() < ModConfig.get().maxPlayerOxygen) {
                    data.setOxygen(data.getOxygen() + 8);
                    ModNetworking.syncSpaceData(player, data);
                }
                continue;
            }

            boolean hasHelmet = player.getEquippedStack(EquipmentSlot.HEAD).isOf(ModItems.SPACE_HELMET);
            boolean hasTank = hasOxygenTank(player);

            if (hasHelmet && hasTank) {
                if (tickCounter % (ModConfig.get().oxygenDrainIntervalTicks * 3) == 0) {
                    data.setOxygen(data.getOxygen() - ModConfig.get().oxygenDrainPerInterval);
                }
            } else {
                data.setOxygen(data.getOxygen() - (ModConfig.get().oxygenDrainPerInterval * 5));
            }

            if (data.getOxygen() <= 0) {
                player.damage(player.getServerWorld(), player.getServerWorld().getDamageSources().drown(),
                        ModConfig.get().suffocationDamage);
            }
            ModNetworking.syncSpaceData(player, data);
        }
    }

    private static boolean hasOxygenTank(ServerPlayerEntity player) {
        for (int i = 0; i < player.getInventory().size(); i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if (stack.isOf(ModItems.OXYGEN_TANK_MK1) || stack.isOf(ModItems.OXYGEN_TANK_MK2)) {
                return true;
            }
        }
        return false;
    }
}

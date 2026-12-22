package dev.beyondthestars.items;

import dev.beyondthestars.data.PlayerSpaceData;
import dev.beyondthestars.dimensions.PlanetRegistry;
import dev.beyondthestars.networking.ModNetworking;
import dev.beyondthestars.sounds.ModSounds;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class PlanetScannerItem extends Item {
    public PlanetScannerItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient && user instanceof ServerPlayerEntity sp) {
            PlanetRegistry.PlanetInfo planet = PlanetRegistry.byWorld(world.getRegistryKey());
            PlayerSpaceData data = PlayerSpaceData.get(sp);
            if (planet.discoveryId() != null && data.unlockDiscovery(planet.discoveryId())) {
                ModNetworking.syncSpaceData(sp, data);
            }
            world.playSound(null, sp.getBlockPos(), ModSounds.SCANNER_PING, SoundCategory.PLAYERS, 0.9f, 1.15f);
            sp.sendMessage(Text.literal(String.format(
                    "[Scan] %s | Gravity: %.2fg | Temp: %d°C | Breathable: %s | RP: %d",
                    planet.displayName(), planet.gravityMultiplier(), planet.temperatureCelsius(),
                    planet.breathable() ? "Yes" : "No", data.getResearchPoints()
            )), false);
        }
        return ActionResult.SUCCESS;
    }
}

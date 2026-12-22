package dev.beyondthestars.items;

import dev.beyondthestars.data.PlayerSpaceData;
import dev.beyondthestars.networking.ModNetworking;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class OxygenTankItem extends Item {
    private final int refillAmount;

    public OxygenTankItem(Settings settings, int refillAmount) {
        super(settings);
        this.refillAmount = refillAmount;
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient && user instanceof ServerPlayerEntity sp) {
            PlayerSpaceData data = PlayerSpaceData.get(sp);
            data.setOxygen(data.getOxygen() + refillAmount);
            ModNetworking.syncSpaceData(sp, data);
            sp.sendMessage(Text.literal("Oxygen replenished: " + data.getOxygen() + " units"), true);
        }
        return ActionResult.SUCCESS;
    }
}

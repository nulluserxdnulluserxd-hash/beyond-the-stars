package dev.beyondthestars.items;

import dev.beyondthestars.blocks.LaunchPadBlock;
import dev.beyondthestars.entities.ModEntities;
import dev.beyondthestars.entities.RocketEntity;
import dev.beyondthestars.rockets.RocketTier;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class RocketItem extends Item {
    private final RocketTier tier;

    public RocketItem(Settings settings, RocketTier tier) {
        super(settings);
        this.tier = tier;
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos pos = context.getBlockPos();
        PlayerEntity player = context.getPlayer();
        if (world.isClient) return ActionResult.SUCCESS;

        if (!LaunchPadBlock.isValid3x3Pad(world, pos)) {
            if (player != null) {
                player.sendMessage(Text.literal("Place rockets on the center of a 3x3 Launch Pad!"), true);
            }
            return ActionResult.FAIL;
        }

        RocketEntity rocket = new RocketEntity(ModEntities.ROCKET, world);
        rocket.setTier(tier);
        rocket.refreshPositionAndAngles(pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, 0.0f, 0.0f);
        world.spawnEntity(rocket);
        context.getStack().decrement(1);
        if (player != null) {
            player.sendMessage(Text.literal(tier.getDisplayName() + " assembled! Right-click with Rocket Fuel Cells to fuel, then right-click empty-handed to launch."), false);
        }
        return ActionResult.SUCCESS;
    }
}

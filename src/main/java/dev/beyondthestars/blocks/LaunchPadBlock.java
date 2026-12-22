package dev.beyondthestars.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class LaunchPadBlock extends Block {
    public LaunchPadBlock(Settings settings) {
        super(settings);
    }

    public static boolean isValid3x3Pad(World world, BlockPos center) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if (!world.getBlockState(center.add(dx, 0, dz)).isOf(ModBlocks.LAUNCH_PAD)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient) {
            boolean valid = isValid3x3Pad(world, pos);
            player.sendMessage(Text.literal(valid
                    ? "Launch Pad 3x3 structure verified. Place a Rocket on the center pad to prepare for launch!"
                    : "Build a 3x3 grid of Launch Pad blocks to support a Rocket."), true);
        }
        return ActionResult.SUCCESS;
    }
}

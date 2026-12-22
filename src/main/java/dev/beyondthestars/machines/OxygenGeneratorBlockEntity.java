package dev.beyondthestars.machines;

import dev.beyondthestars.blocks.MachineBlock;
import dev.beyondthestars.oxygen.SealedRoomChecker;
import dev.beyondthestars.particles.ModParticles;
import net.minecraft.block.BlockState;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class OxygenGeneratorBlockEntity extends BaseMachineBlockEntity {
    public OxygenGeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.OXYGEN_GENERATOR, pos, state);
        this.maxEnergy = 12000;
        this.maxProgress = 40;
    }

    @Override
    public Text getDisplayName() {
        return Text.literal("Oxygen Generator");
    }

    @Override
    public void serverTick(World world, BlockPos pos, BlockState state) {
        SealedRoomChecker.registerGenerator(pos);
        energy = Math.min(maxEnergy, energy + 4);
        progress = (progress + 1) % maxProgress;
        if (!state.get(MachineBlock.ACTIVE)) {
            world.setBlockState(pos, state.with(MachineBlock.ACTIVE, true));
        }
        if (world instanceof ServerWorld sw && progress == 0) {
            sw.spawnParticles(ModParticles.OXYGEN_BUBBLE,
                    pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5,
                    2, 0.25, 0.15, 0.25, 0.02);
        }
    }

    @Override
    public void markRemoved() {
        SealedRoomChecker.unregisterGenerator(pos);
        super.markRemoved();
    }
}

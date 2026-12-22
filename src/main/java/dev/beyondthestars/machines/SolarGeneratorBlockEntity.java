package dev.beyondthestars.machines;

import dev.beyondthestars.config.ModConfig;
import net.minecraft.block.BlockState;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class SolarGeneratorBlockEntity extends BaseMachineBlockEntity {
    public SolarGeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.SOLAR_GENERATOR, pos, state);
        this.maxEnergy = 20000;
    }

    @Override
    public Text getDisplayName() {
        return Text.literal("Power Generator");
    }

    @Override
    public void serverTick(World world, BlockPos pos, BlockState state) {
        if (world.isSkyVisible(pos.up())) {
            energy = Math.min(maxEnergy, energy + ModConfig.get().solarPanelOutputPerTick);
        } else {
            energy = Math.min(maxEnergy, energy + 2);
        }
        markDirty();
    }
}

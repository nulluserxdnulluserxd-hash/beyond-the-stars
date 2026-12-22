package dev.beyondthestars.machines;

import net.minecraft.block.BlockState;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BatteryBankBlockEntity extends BaseMachineBlockEntity {
    public BatteryBankBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.BATTERY_BANK, pos, state);
        this.maxEnergy = 100000;
    }

    @Override
    public Text getDisplayName() {
        return Text.literal("Battery Storage Bank");
    }

    @Override
    public void serverTick(World world, BlockPos pos, BlockState state) {
    }
}

package dev.beyondthestars.machines;

import dev.beyondthestars.items.ModItems;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class FuelRefineryBlockEntity extends BaseMachineBlockEntity {
    public FuelRefineryBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.FUEL_REFINERY, pos, state);
        this.maxEnergy = 16000;
        this.maxProgress = 120;
    }

    @Override
    public Text getDisplayName() {
        return Text.literal("Fuel Refinery");
    }

    @Override
    public void serverTick(World world, BlockPos pos, BlockState state) {
        ItemStack input = inventory.get(0);
        ItemStack output = inventory.get(2);
        boolean canRefine = (input.isOf(Items.COAL) || input.isOf(ModItems.ILMENITE_DUST) || input.isOf(ModItems.CRYO_CRYSTAL))
                && (output.isEmpty() || (output.isOf(ModItems.ROCKET_FUEL_CELL) && output.getCount() < output.getMaxCount()));

        if (canRefine) {
            progress++;
            if (progress >= maxProgress) {
                progress = 0;
                input.decrement(1);
                if (output.isEmpty()) {
                    inventory.set(2, new ItemStack(ModItems.ROCKET_FUEL_CELL, 1));
                } else {
                    output.increment(1);
                }
                markDirty();
            }
        } else {
            progress = 0;
        }
    }
}

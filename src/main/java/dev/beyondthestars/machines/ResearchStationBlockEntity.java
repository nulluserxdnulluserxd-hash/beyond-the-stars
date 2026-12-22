package dev.beyondthestars.machines;

import dev.beyondthestars.items.ModItems;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ResearchStationBlockEntity extends BaseMachineBlockEntity {
    public ResearchStationBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.RESEARCH_STATION, pos, state);
        this.maxEnergy = 15000;
        this.maxProgress = 100;
    }

    @Override
    public Text getDisplayName() {
        return Text.literal("Research Station");
    }

    @Override
    public void serverTick(World world, BlockPos pos, BlockState state) {
        ItemStack input = inventory.get(0);
        ItemStack out = inventory.get(2);
        boolean canAnalyze = input.isOf(ModItems.ALIEN_ARTIFACT) || input.isOf(ModItems.AETHERIUM_SHARD) || input.isOf(ModItems.CRYO_CRYSTAL);
        if (canAnalyze && (out.isEmpty() || (out.isOf(ModItems.RESEARCH_DATA_CHIP) && out.getCount() < out.getMaxCount()))) {
            progress++;
            if (progress >= maxProgress) {
                progress = 0;
                input.decrement(1);
                if (out.isEmpty()) {
                    inventory.set(2, new ItemStack(ModItems.RESEARCH_DATA_CHIP, 1));
                } else {
                    out.increment(1);
                }
                markDirty();
            }
        } else {
            progress = 0;
        }
    }
}

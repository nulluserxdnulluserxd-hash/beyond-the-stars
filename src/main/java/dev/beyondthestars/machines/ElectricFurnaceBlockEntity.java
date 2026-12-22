package dev.beyondthestars.machines;

import dev.beyondthestars.items.ModItems;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ElectricFurnaceBlockEntity extends BaseMachineBlockEntity {
    private final String title;

    public ElectricFurnaceBlockEntity(BlockPos pos, BlockState state) {
        this(pos, state, "Electric Furnace");
    }

    public ElectricFurnaceBlockEntity(BlockPos pos, BlockState state, String title) {
        super(ModBlockEntities.ELECTRIC_FURNACE, pos, state);
        this.title = title;
        this.maxEnergy = 12000;
        this.maxProgress = 80;
    }

    @Override
    public Text getDisplayName() {
        return Text.literal(title);
    }

    @Override
    public void serverTick(World world, BlockPos pos, BlockState state) {
        ItemStack input = inventory.get(0);
        ItemStack result = resolveOutput(input);
        ItemStack out = inventory.get(2);

        if (!result.isEmpty() && (out.isEmpty() || (out.isOf(result.getItem()) && out.getCount() < out.getMaxCount()))) {
            progress++;
            if (progress >= maxProgress) {
                progress = 0;
                input.decrement(1);
                if (out.isEmpty()) {
                    inventory.set(2, result);
                } else {
                    out.increment(result.getCount());
                }
                markDirty();
            }
        } else {
            progress = 0;
        }
    }

    private ItemStack resolveOutput(ItemStack input) {
        if (input.isOf(ModItems.RAW_TITANIUM)) return new ItemStack(ModItems.TITANIUM_INGOT, 1);
        if (input.isOf(ModItems.RAW_ALUMINUM)) return new ItemStack(ModItems.ALUMINUM_INGOT, 1);
        if (input.isOf(ModItems.RAW_SILICON)) return new ItemStack(ModItems.SILICON_WAFER, 2);
        if (input.isOf(ModItems.RAW_URANIUM)) return new ItemStack(ModItems.ENRICHED_URANIUM, 1);
        return ItemStack.EMPTY;
    }
}

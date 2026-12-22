package dev.beyondthestars.machines;

import dev.beyondthestars.screens.MachineScreenHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public abstract class BaseMachineBlockEntity extends BlockEntity implements NamedScreenHandlerFactory, Inventory {
    protected final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(3, ItemStack.EMPTY);
    protected int energy = 0;
    protected int maxEnergy = 10000;
    protected int progress = 0;
    protected int maxProgress = 100;
    protected final PropertyDelegate properties;

    public BaseMachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.properties = new PropertyDelegate() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> energy;
                    case 1 -> maxEnergy;
                    case 2 -> progress;
                    case 3 -> maxProgress;
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case 0 -> energy = value;
                    case 1 -> maxEnergy = value;
                    case 2 -> progress = value;
                    case 3 -> maxProgress = value;
                }
            }

            @Override
            public int size() {
                return 4;
            }
        };
    }

    public abstract void serverTick(World world, BlockPos pos, BlockState state);

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        super.writeNbt(nbt, registries);
        Inventories.writeNbt(nbt, inventory, registries);
        nbt.putInt("energy", energy);
        nbt.putInt("progress", progress);
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        super.readNbt(nbt, registries);
        Inventories.readNbt(nbt, inventory, registries);
        energy = nbt.getInt("energy");
        progress = nbt.getInt("progress");
    }

    @Nullable
    @Override
    public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
        return new MachineScreenHandler(syncId, playerInventory, this, this.properties);
    }

    @Override
    public int size() { return inventory.size(); }
    @Override
    public boolean isEmpty() { return inventory.stream().allMatch(ItemStack::isEmpty); }
    @Override
    public ItemStack getStack(int slot) { return inventory.get(slot); }
    @Override
    public ItemStack removeStack(int slot, int amount) { return Inventories.splitStack(inventory, slot, amount); }
    @Override
    public ItemStack removeStack(int slot) { return Inventories.removeStack(inventory, slot); }
    @Override
    public void setStack(int slot, ItemStack stack) { inventory.set(slot, stack); markDirty(); }
    @Override
    public boolean canPlayerUse(PlayerEntity player) { return player.squaredDistanceTo(pos.toCenterPos()) <= 64.0; }
    @Override
    public void clear() { inventory.clear(); }
}

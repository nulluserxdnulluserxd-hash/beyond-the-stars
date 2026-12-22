package dev.beyondthestars.entities;

import dev.beyondthestars.items.ModItems;
import dev.beyondthestars.networking.ModNetworking;
import dev.beyondthestars.rockets.RocketTier;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class RocketEntity extends Entity {
    private static final TrackedData<Integer> TIER = DataTracker.registerData(RocketEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Integer> FUEL = DataTracker.registerData(RocketEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Boolean> LAUNCHING = DataTracker.registerData(RocketEntity.class, TrackedDataHandlerRegistry.BOOLEAN);

    public RocketEntity(EntityType<? extends RocketEntity> type, World world) {
        super(type, world);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        builder.add(TIER, 1);
        builder.add(FUEL, 0);
        builder.add(LAUNCHING, false);
    }

    public RocketTier getTier() {
        return RocketTier.byLevel(this.dataTracker.get(TIER));
    }

    public void setTier(RocketTier tier) {
        this.dataTracker.set(TIER, tier.getLevel());
    }

    public int getFuel() {
        return this.dataTracker.get(FUEL);
    }

    public boolean hasEnoughFuel() {
        return getFuel() >= getTier().getFuelRequired();
    }

    public void consumeFuelForLaunch() {
        this.dataTracker.set(FUEL, Math.max(0, getFuel() - getTier().getFuelRequired()));
    }

    public boolean isLaunching() {
        return this.dataTracker.get(LAUNCHING);
    }

    public void setLaunching(boolean launching) {
        this.dataTracker.set(LAUNCHING, launching);
    }

    @Override
    public ActionResult interact(PlayerEntity player, Hand hand) {
        if (this.getWorld().isClient) return ActionResult.SUCCESS;
        ItemStack held = player.getStackInHand(hand);

        if (held.isOf(ModItems.ROCKET_FUEL_CELL) || held.isOf(ModItems.CRYO_FUEL_CELL)) {
            int max = getTier().getFuelRequired() * 2;
            if (getFuel() < max) {
                this.dataTracker.set(FUEL, getFuel() + 1);
                held.decrement(1);
                player.sendMessage(Text.literal("Rocket fuel: " + getFuel() + "/" + getTier().getFuelRequired() + " required"), true);
            }
            return ActionResult.SUCCESS;
        }

        if (player instanceof ServerPlayerEntity sp && !isLaunching()) {
            ModNetworking.openPlanetNavigation(sp, this.getId(), getTier().getLevel(), getFuel());
        }
        return ActionResult.SUCCESS;
    }

    @Override
    public boolean damage(ServerWorld world, DamageSource source, float amount) {
        if (!this.isRemoved() && !isLaunching()) {
            this.discard();
            return true;
        }
        return false;
    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
        this.dataTracker.set(TIER, nbt.getInt("Tier"));
        this.dataTracker.set(FUEL, nbt.getInt("Fuel"));
        this.dataTracker.set(LAUNCHING, nbt.getBoolean("Launching"));
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        nbt.putInt("Tier", getTier().getLevel());
        nbt.putInt("Fuel", getFuel());
        nbt.putBoolean("Launching", isLaunching());
    }
}

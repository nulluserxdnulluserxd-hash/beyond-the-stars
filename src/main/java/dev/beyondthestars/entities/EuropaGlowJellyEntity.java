package dev.beyondthestars.entities;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.SwimAroundGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.WaterAnimalEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

/**
 * Bioluminescent aquatic organism inhabiting Europa's subsurface ocean.
 * Does not breed; createChild returns null.
 */
public class EuropaGlowJellyEntity extends WaterAnimalEntity {
    public EuropaGlowJellyEntity(EntityType<? extends WaterAnimalEntity> type, World world) {
        super(type, world);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimAroundGoal(this, 0.7, 40));
    }

    @Nullable
    @Override
    public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        // Non-breeding mob
        return null;
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return WaterAnimalEntity.createMobAttributes()
                .add(EntityAttributes.MAX_HEALTH, 14.0)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.3);
    }
}

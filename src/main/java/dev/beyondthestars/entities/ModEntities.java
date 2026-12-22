package dev.beyondthestars.entities;

import dev.beyondthestars.BeyondTheStarsMod;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModEntities {
    public static final EntityType<RocketEntity> ROCKET = register("rocket",
            EntityType.Builder.<RocketEntity>create(RocketEntity::new, SpawnGroup.MISC).dimensions(1.4f, 4.2f));
    public static final EntityType<LunarRoverCrabEntity> LUNAR_ROVER_CRAB = register("lunar_rover_crab",
            EntityType.Builder.create(LunarRoverCrabEntity::new, SpawnGroup.CREATURE).dimensions(0.9f, 0.7f));
    public static final EntityType<MartianStalkerEntity> MARTIAN_STALKER = register("martian_stalker",
            EntityType.Builder.create(MartianStalkerEntity::new, SpawnGroup.MONSTER).dimensions(1.0f, 1.8f));
    public static final EntityType<EuropaGlowJellyEntity> EUROPA_GLOW_JELLY = register("europa_glow_jelly",
            EntityType.Builder.create(EuropaGlowJellyEntity::new, SpawnGroup.WATER_CREATURE).dimensions(0.8f, 1.0f));
    public static final EntityType<VoidSentinelEntity> VOID_SENTINEL = register("void_sentinel",
            EntityType.Builder.create(VoidSentinelEntity::new, SpawnGroup.MONSTER).dimensions(0.9f, 1.2f));
    public static final EntityType<VulcanisMagmaGolemEntity> VULCANIS_MAGMA_GOLEM = register("vulcanis_magma_golem",
            EntityType.Builder.create(VulcanisMagmaGolemEntity::new, SpawnGroup.MONSTER).dimensions(1.6f, 2.9f).makeFireImmune());

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        Identifier id = BeyondTheStarsMod.id(name);
        RegistryKey<EntityType<?>> key = RegistryKey.of(RegistryKeys.ENTITY_TYPE, id);
        return Registry.register(Registries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(LUNAR_ROVER_CRAB, LunarRoverCrabEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(MARTIAN_STALKER, MartianStalkerEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(EUROPA_GLOW_JELLY, EuropaGlowJellyEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(VOID_SENTINEL, VoidSentinelEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(VULCANIS_MAGMA_GOLEM, VulcanisMagmaGolemEntity.createAttributes());
        BeyondTheStarsMod.LOGGER.info("Registered 6 Beyond The Stars entities.");
    }
}

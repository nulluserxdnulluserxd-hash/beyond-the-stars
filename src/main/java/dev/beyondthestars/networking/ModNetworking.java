package dev.beyondthestars.networking;

import dev.beyondthestars.BeyondTheStarsMod;
import dev.beyondthestars.data.PlayerSpaceData;
import dev.beyondthestars.entities.RocketEntity;
import dev.beyondthestars.rockets.RocketLaunchManager;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.Entity;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.network.ServerPlayerEntity;

import java.util.ArrayList;
import java.util.List;

public final class ModNetworking {
    public record SyncSpaceDataPayload(int oxygen, int researchPoints, List<String> discoveries, List<String> techs) implements CustomPayload {
        public static final Id<SyncSpaceDataPayload> ID = new Id<>(BeyondTheStarsMod.id("sync_space_data"));
        public static final PacketCodec<RegistryByteBuf, SyncSpaceDataPayload> CODEC = PacketCodec.tuple(
                PacketCodecs.VAR_INT, SyncSpaceDataPayload::oxygen,
                PacketCodecs.VAR_INT, SyncSpaceDataPayload::researchPoints,
                PacketCodecs.STRING.collect(PacketCodecs.toList()), SyncSpaceDataPayload::discoveries,
                PacketCodecs.STRING.collect(PacketCodecs.toList()), SyncSpaceDataPayload::techs,
                SyncSpaceDataPayload::new
        );
        @Override public Id<? extends CustomPayload> getId() { return ID; }
    }

    public record OpenPlanetNavPayload(int rocketEntityId, int rocketTier, int fuel) implements CustomPayload {
        public static final Id<OpenPlanetNavPayload> ID = new Id<>(BeyondTheStarsMod.id("open_planet_nav"));
        public static final PacketCodec<RegistryByteBuf, OpenPlanetNavPayload> CODEC = PacketCodec.tuple(
                PacketCodecs.VAR_INT, OpenPlanetNavPayload::rocketEntityId,
                PacketCodecs.VAR_INT, OpenPlanetNavPayload::rocketTier,
                PacketCodecs.VAR_INT, OpenPlanetNavPayload::fuel,
                OpenPlanetNavPayload::new
        );
        @Override public Id<? extends CustomPayload> getId() { return ID; }
    }

    public record LaunchRocketPayload(int rocketEntityId, String targetPlanetId) implements CustomPayload {
        public static final Id<LaunchRocketPayload> ID = new Id<>(BeyondTheStarsMod.id("launch_rocket"));
        public static final PacketCodec<RegistryByteBuf, LaunchRocketPayload> CODEC = PacketCodec.tuple(
                PacketCodecs.VAR_INT, LaunchRocketPayload::rocketEntityId,
                PacketCodecs.STRING, LaunchRocketPayload::targetPlanetId,
                LaunchRocketPayload::new
        );
        @Override public Id<? extends CustomPayload> getId() { return ID; }
    }

    public static void registerServer() {
        PayloadTypeRegistry.playS2C().register(SyncSpaceDataPayload.ID, SyncSpaceDataPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(OpenPlanetNavPayload.ID, OpenPlanetNavPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(LaunchRocketPayload.ID, LaunchRocketPayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(LaunchRocketPayload.ID, (payload, context) -> {
            context.server().execute(() -> {
                ServerPlayerEntity player = context.player();
                Entity entity = player.getServerWorld().getEntityById(payload.rocketEntityId());
                if (entity instanceof RocketEntity rocket) {
                    RocketLaunchManager.initiateLaunch(player, rocket, payload.targetPlanetId());
                }
            });
        });
    }

    public static void syncSpaceData(ServerPlayerEntity player, PlayerSpaceData data) {
        ServerPlayNetworking.send(player, new SyncSpaceDataPayload(
                data.getOxygen(),
                data.getResearchPoints(),
                new ArrayList<>(data.getDiscoveries()),
                new ArrayList<>(data.getUnlockedTechs())
        ));
    }

    public static void openPlanetNavigation(ServerPlayerEntity player, int rocketEntityId, int tier, int fuel) {
        ServerPlayNetworking.send(player, new OpenPlanetNavPayload(rocketEntityId, tier, fuel));
    }
}

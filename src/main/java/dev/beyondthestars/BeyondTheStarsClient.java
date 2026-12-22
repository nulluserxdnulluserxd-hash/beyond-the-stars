package dev.beyondthestars;

import dev.beyondthestars.client.rendering.SpaceHudRenderer;
import dev.beyondthestars.client.screens.MachineScreen;
import dev.beyondthestars.client.screens.PlanetNavigationScreen;
import dev.beyondthestars.entities.ModEntities;
import dev.beyondthestars.networking.ModNetworking;
import dev.beyondthestars.screens.ModScreenHandlers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.entity.EmptyEntityRenderer;

public class BeyondTheStarsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HandledScreens.register(ModScreenHandlers.MACHINE_SCREEN_HANDLER, MachineScreen::new);
        HudRenderCallback.EVENT.register(new SpaceHudRenderer());

        // Safe fallback renderers registered so every entity renders without crashing
        EntityRendererRegistry.register(ModEntities.ROCKET, EmptyEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.LUNAR_ROVER_CRAB, EmptyEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.MARTIAN_STALKER, EmptyEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.EUROPA_GLOW_JELLY, EmptyEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.VOID_SENTINEL, EmptyEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.VULCANIS_MAGMA_GOLEM, EmptyEntityRenderer::new);

        ClientPlayNetworking.registerGlobalReceiver(ModNetworking.SyncSpaceDataPayload.ID, (payload, context) -> {
            context.client().execute(() -> {
                SpaceHudRenderer.clientOxygen = payload.oxygen();
                SpaceHudRenderer.clientResearchPoints = payload.researchPoints();
            });
        });

        ClientPlayNetworking.registerGlobalReceiver(ModNetworking.OpenPlanetNavPayload.ID, (payload, context) -> {
            context.client().execute(() ->
                    context.client().setScreen(new PlanetNavigationScreen(payload.rocketEntityId(), payload.rocketTier(), payload.fuel())));
        });
    }
}

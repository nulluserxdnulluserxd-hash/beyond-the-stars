package dev.beyondthestars.screens;

import dev.beyondthestars.BeyondTheStarsMod;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenHandlerType;

public final class ModScreenHandlers {
    public static ScreenHandlerType<MachineScreenHandler> MACHINE_SCREEN_HANDLER;

    public static void register() {
        MACHINE_SCREEN_HANDLER = Registry.register(
                Registries.SCREEN_HANDLER,
                BeyondTheStarsMod.id("machine"),
                new ScreenHandlerType<>(MachineScreenHandler::new, FeatureFlags.VANILLA_FEATURES)
        );
    }
}

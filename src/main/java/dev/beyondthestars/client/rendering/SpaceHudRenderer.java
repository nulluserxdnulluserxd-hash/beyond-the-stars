package dev.beyondthestars.client.rendering;

import dev.beyondthestars.config.ModConfig;
import dev.beyondthestars.data.PlayerSpaceData;
import dev.beyondthestars.dimensions.PlanetRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public final class SpaceHudRenderer implements HudRenderCallback {
    public static int clientOxygen = 300;
    public static int clientResearchPoints = 0;

    @Override
    public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null || client.options.hudHidden) return;

        PlanetRegistry.PlanetInfo planet = PlanetRegistry.byWorld(client.world.getRegistryKey());
        if (planet.breathable() && clientOxygen >= ModConfig.get().maxPlayerOxygen) return;

        int x = 12;
        int y = 12;
        int maxO2 = Math.max(1, ModConfig.get().maxPlayerOxygen);
        int fill = (int) (100.0 * Math.max(0, Math.min(clientOxygen, maxO2)) / maxO2);

        context.fill(x - 4, y - 4, x + 120, y + 34, 0xAA0F172A);
        context.drawTextWithShadow(client.textRenderer, planet.displayName(), x, y, 0x38BDF8);
        context.fill(x, y + 12, x + 100, y + 20, 0xFF1E293B);
        int barColor = fill > 35 ? 0xFF38BDF8 : 0xFFEF4444;
        context.fill(x, y + 12, x + fill, y + 20, barColor);
        context.drawTextWithShadow(client.textRenderer, "O2: " + (fill) + "%  |  RP: " + clientResearchPoints, x, y + 22, 0xE2E8F0);
    }
}

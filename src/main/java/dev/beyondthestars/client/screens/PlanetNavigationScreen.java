package dev.beyondthestars.client.screens;

import dev.beyondthestars.dimensions.PlanetRegistry;
import dev.beyondthestars.networking.ModNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class PlanetNavigationScreen extends Screen {
    private final int rocketEntityId;
    private final int rocketTier;
    private final int fuel;

    public PlanetNavigationScreen(int rocketEntityId, int rocketTier, int fuel) {
        super(Text.literal("Planetary Navigation System"));
        this.rocketEntityId = rocketEntityId;
        this.rocketTier = rocketTier;
        this.fuel = fuel;
    }

    @Override
    protected void init() {
        int y = 46;
        for (PlanetRegistry.PlanetInfo planet : PlanetRegistry.all()) {
            boolean unlocked = this.rocketTier >= planet.requiredRocketTier();
            String label = planet.displayName() + " [Tier " + planet.requiredRocketTier() + "]";
            ButtonWidget btn = ButtonWidget.builder(Text.literal(label), b -> {
                ClientPlayNetworking.send(new ModNetworking.LaunchRocketPayload(rocketEntityId, planet.id()));
                this.close();
            }).dimensions(this.width / 2 - 110, y, 220, 20).build();
            btn.active = unlocked;
            this.addDrawableChild(btn);
            y += 26;
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0xCC020617);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 16, 0x38BDF8);
        context.drawCenteredTextWithShadow(this.textRenderer,
                Text.literal("Rocket Tier " + rocketTier + "  |  Loaded Fuel: " + fuel + " cells"),
                this.width / 2, 30, 0xE2E8F0);
        super.render(context, mouseX, mouseY, delta);
    }
}

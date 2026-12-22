package dev.beyondthestars.client.screens;

import dev.beyondthestars.screens.MachineScreenHandler;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

public class MachineScreen extends HandledScreen<MachineScreenHandler> {
    public MachineScreen(MachineScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        this.backgroundWidth = 176;
        this.backgroundHeight = 166;
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int x = this.x;
        int y = this.y;
        context.fill(x, y, x + backgroundWidth, y + backgroundHeight, 0xFF0F172A);
        context.fill(x + 2, y + 2, x + backgroundWidth - 2, y + backgroundHeight - 2, 0xFF1E293B);
        context.fill(x + 2, y + 2, x + backgroundWidth - 2, y + 18, 0xFF0284C7);

        int energyFill = (int) (50.0 * handler.getEnergy() / handler.getMaxEnergy());
        context.fill(x + 12, y + 22, x + 22, y + 72, 0xFF0F172A);
        context.fill(x + 13, y + 71 - energyFill, x + 21, y + 71, 0xFF38BDF8);

        int progFill = (int) (28.0 * handler.getProgress() / handler.getMaxProgress());
        context.fill(x + 80, y + 38, x + 108, y + 48, 0xFF0F172A);
        context.fill(x + 80, y + 38, x + 80 + progFill, y + 48, 0xFF22C55E);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        drawMouseoverTooltip(context, mouseX, mouseY);
    }
}

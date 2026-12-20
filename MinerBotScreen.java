package net.minerbot;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class MinerBotScreen extends Screen {
    public MinerBotScreen() { super(Text.literal("MinerBot Control")); }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int y = this.height / 2 - 65;

        addDrawableChild(ButtonWidget.builder(Text.literal("Marcar esquina 1 (F6)"),
                b -> MinerBotClient.REGION.mark(client, 1))
                .dimensions(cx - 100, y, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Marcar esquina 2 (F7)"),
                b -> MinerBotClient.REGION.mark(client, 2))
                .dimensions(cx - 100, y + 25, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal(
                MinerBotClient.STATE.enabled ? "Detener bot (F8)" : "Activar bot (F8)"),
                b -> {
                    MinerBotClient.STATE.enabled = !MinerBotClient.STATE.enabled;
                    MinerBotClient.STATE.status = MinerBotClient.STATE.enabled ? "Activo" : "Detenido";
                    clearAndInit();
                }).dimensions(cx - 100, y + 50, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Borrar región"),
                b -> MinerBotClient.REGION.clear())
                .dimensions(cx - 100, y + 75, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Cerrar"),
                b -> close()).dimensions(cx - 100, y + 105, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 95, 0xFFFFFF);
        String region = MinerBotClient.REGION.isComplete()
                ? MinerBotClient.REGION.sizeX() + " × " + MinerBotClient.REGION.sizeY()
                    + " × " + MinerBotClient.REGION.sizeZ()
                : "Sin delimitar";
        context.drawCenteredTextWithShadow(textRenderer, "Región: " + region,
                width / 2, height / 2 + 58, 0xCCCCCC);
        context.drawCenteredTextWithShadow(textRenderer, "Estado: " + MinerBotClient.STATE.status,
                width / 2, height / 2 + 72, 0xCCCCCC);
    }

    @Override
    public boolean shouldPause() { return false; }
}

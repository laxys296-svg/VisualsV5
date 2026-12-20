package net.minerbot;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class MinerBotClient implements ClientModInitializer {
    public static final MinerConfig CONFIG = new MinerConfig();
    public static final MiningRegion REGION = new MiningRegion();
    public static final BotState STATE = new BotState();

    private KeyBinding openPanel;
    private KeyBinding markPos1;
    private KeyBinding markPos2;
    private KeyBinding toggleBot;

    @Override
    public void onInitializeClient() {
        openPanel = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.minerbot.open_panel", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.MISC_CATEGORY));
        markPos1 = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.minerbot.pos1", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_F6,
                KeyBinding.MISC_CATEGORY));
        markPos2 = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.minerbot.pos2", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_F7,
                KeyBinding.MISC_CATEGORY));
        toggleBot = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.minerbot.toggle", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_F8,
                KeyBinding.MISC_CATEGORY));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openPanel.wasPressed()) {
                if (client.player != null) client.setScreen(new MinerBotScreen());
            }
            while (markPos1.wasPressed()) REGION.mark(client, 1);
            while (markPos2.wasPressed()) REGION.mark(client, 2);
            while (toggleBot.wasPressed()) {
                STATE.enabled = !STATE.enabled;
                if (client.player != null) client.player.sendMessage(
                        Text.literal("MinerBot: " + (STATE.enabled ? "activado" : "detenido")), false);
            }
            PlayerProtection.tick(client, CONFIG, STATE);
            // El controlador de minería y navegación se conectará aquí en una siguiente versión.
        });
    }
}

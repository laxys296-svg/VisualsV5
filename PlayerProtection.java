package net.minerbot;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;

public final class PlayerProtection {
    private PlayerProtection() {}

    public static void tick(MinecraftClient client, MinerConfig config, BotState state) {
        if (!state.enabled || client.player == null || client.world == null) return;

        long tick = client.world.getTime();
        boolean nearby = client.world.getPlayers().stream()
                .filter(p -> p != client.player)
                .anyMatch(p -> p.squaredDistanceTo(client.player)
                        <= config.detectionRadius * config.detectionRadius);

        if (nearby && !state.pausedForPlayer && tick >= state.nextAllowedCommandTick) {
            state.pausedForPlayer = true;
            state.status = "Jugador detectado";
            state.enabled = false; // Detiene las acciones del bot antes de ejecutar el comando.
            client.getNetworkHandler().sendChatMessage(config.proximityCommand.startsWith("/")
                    ? config.proximityCommand.substring(1) : config.proximityCommand);
            state.nextAllowedCommandTick = tick + config.cooldownTicks;
        } else if (!nearby && state.pausedForPlayer && config.resumeAfterThreat) {
            state.pausedForPlayer = false;
            state.status = "Esperando reactivación segura";
            // No se reactiva automáticamente: evita que el bot se mueva/miné sin verificar la zona.
        }
    }
}

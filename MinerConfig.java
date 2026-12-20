package net.minerbot;

public final class MinerConfig {
    public boolean autoRestart = true;
    public boolean detectAnyPlayer = true;
    public String proximityCommand = "home sly"; // Sin /: Minecraft lo envía como comando.
    public double detectionRadius = 8.0;
    public long cooldownTicks = 20L * 30L;
    public boolean resumeAfterThreat = true;
    public int miningWidth = 5;
}

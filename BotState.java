package net.minerbot;

public final class BotState {
    public boolean enabled = false;
    public boolean pausedForPlayer = false;
    public long nextAllowedCommandTick = 0;
    public String status = "Detenido";
    public int currentLayer = 0;
    public int currentSection = 0;
}

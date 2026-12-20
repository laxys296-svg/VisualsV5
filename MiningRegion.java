package net.minerbot;

import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

public final class MiningRegion {
    private BlockPos pos1;
    private BlockPos pos2;

    public void mark(MinecraftClient client, int which) {
        if (client.player == null || client.crosshairTarget == null
                || client.crosshairTarget.getType() != HitResult.Type.BLOCK) {
            if (client.player != null) client.player.sendMessage(
                    Text.literal("MinerBot: apunta a un bloque para marcar la esquina."), false);
            return;
        }

        BlockPos hit = ((BlockHitResult) client.crosshairTarget).getBlockPos().toImmutable();
        if (which == 1) pos1 = hit; else pos2 = hit;

        client.player.sendMessage(Text.literal("MinerBot: esquina " + which + " = "
                + hit.getX() + ", " + hit.getY() + ", " + hit.getZ()), false);
        if (isComplete()) {
            client.player.sendMessage(Text.literal("Región definida: "
                    + sizeX() + " × " + sizeY() + " × " + sizeZ() + " bloques."), false);
        }
    }

    public boolean isComplete() { return pos1 != null && pos2 != null; }
    public BlockPos getMin() {
        if (!isComplete()) return BlockPos.ORIGIN;
        return new BlockPos(Math.min(pos1.getX(), pos2.getX()),
                Math.min(pos1.getY(), pos2.getY()), Math.min(pos1.getZ(), pos2.getZ()));
    }
    public BlockPos getMax() {
        if (!isComplete()) return BlockPos.ORIGIN;
        return new BlockPos(Math.max(pos1.getX(), pos2.getX()),
                Math.max(pos1.getY(), pos2.getY()), Math.max(pos1.getZ(), pos2.getZ()));
    }
    public int sizeX() { return isComplete() ? getMax().getX() - getMin().getX() + 1 : 0; }
    public int sizeY() { return isComplete() ? getMax().getY() - getMin().getY() + 1 : 0; }
    public int sizeZ() { return isComplete() ? getMax().getZ() - getMin().getZ() + 1 : 0; }
    public void clear() { pos1 = null; pos2 = null; }
}

package dev.beyondthestars.oxygen;

import dev.beyondthestars.config.ModConfig;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

public final class SealedRoomChecker {
    private static final Set<BlockPos> ACTIVE_GENERATORS = new HashSet<>();

    public static void registerGenerator(BlockPos pos) {
        ACTIVE_GENERATORS.add(pos.toImmutable());
    }

    public static void unregisterGenerator(BlockPos pos) {
        ACTIVE_GENERATORS.remove(pos);
    }

    public static boolean isInSealedOxygenatedRoom(World world, BlockPos entityPos) {
        int range = ModConfig.get().oxygenGeneratorRange;
        boolean nearGenerator = false;
        for (BlockPos genPos : ACTIVE_GENERATORS) {
            if (genPos.isWithinDistance(entityPos, range) && world.isChunkLoaded(genPos)) {
                nearGenerator = true;
                break;
            }
        }
        if (!nearGenerator) {
            return false;
        }
        return isEnclosed(world, entityPos, ModConfig.get().maxSealedRoomBlocks);
    }

    public static boolean isEnclosed(World world, BlockPos start, int maxAirBlocks) {
        Queue<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();
        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            BlockPos current = queue.poll();
            if (visited.size() > maxAirBlocks) {
                return false;
            }
            for (Direction dir : Direction.values()) {
                BlockPos next = current.offset(dir);
                if (visited.contains(next)) continue;
                BlockState state = world.getBlockState(next);
                if (!state.isOpaqueFullCube() && !state.isFullCube(world, next)) {
                    visited.add(next);
                    queue.add(next);
                }
            }
        }
        return true;
    }
}

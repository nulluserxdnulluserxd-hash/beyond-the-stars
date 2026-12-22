package dev.beyondthestars.data;

import dev.beyondthestars.config.ModConfig;
import net.minecraft.entity.player.PlayerEntity;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class PlayerSpaceData {
    private static final Map<UUID, PlayerSpaceData> SERVER_CACHE = new ConcurrentHashMap<>();

    private int oxygen;
    private int researchPoints;
    private final Set<String> discoveries = new LinkedHashSet<>();
    private final Set<String> unlockedTechs = new LinkedHashSet<>();

    public PlayerSpaceData() {
        this.oxygen = ModConfig.get().maxPlayerOxygen;
        this.researchPoints = 0;
        this.unlockedTechs.add("metallurgy");
    }

    public static PlayerSpaceData get(PlayerEntity player) {
        return SERVER_CACHE.computeIfAbsent(player.getUuid(), id -> new PlayerSpaceData());
    }

    public static void remove(UUID playerId) {
        SERVER_CACHE.remove(playerId);
    }

    public int getOxygen() {
        return oxygen;
    }

    public void setOxygen(int oxygen) {
        this.oxygen = Math.max(0, Math.min(oxygen, ModConfig.get().maxPlayerOxygen));
    }

    public int getResearchPoints() {
        return researchPoints;
    }

    public void addResearchPoints(int points) {
        this.researchPoints += Math.max(0, points);
    }

    public Set<String> getDiscoveries() {
        return Collections.unmodifiableSet(discoveries);
    }

    public boolean unlockDiscovery(String discoveryId) {
        if (discoveries.add(discoveryId)) {
            DiscoveryRegistry.DiscoveryEntry entry = DiscoveryRegistry.get(discoveryId);
            if (entry != null && ModConfig.get().enableDiscoveryRewards) {
                addResearchPoints(entry.researchPoints());
            }
            return true;
        }
        return false;
    }

    public Set<String> getUnlockedTechs() {
        return Collections.unmodifiableSet(unlockedTechs);
    }

    public boolean unlockTech(String techId) {
        ResearchTechTree.TechNode node = ResearchTechTree.get(techId);
        if (node == null || unlockedTechs.contains(techId)) {
            return false;
        }
        if (!unlockedTechs.containsAll(node.prerequisites()) || researchPoints < node.cost()) {
            return false;
        }
        researchPoints -= node.cost();
        unlockedTechs.add(techId);
        return true;
    }

    public void applySyncedState(int oxygen, int researchPoints, Collection<String> discoveries, Collection<String> techs) {
        this.oxygen = oxygen;
        this.researchPoints = researchPoints;
        this.discoveries.clear();
        this.discoveries.addAll(discoveries);
        this.unlockedTechs.clear();
        this.unlockedTechs.addAll(techs);
    }
}

package com.dominioncore.faction;

import java.util.HashSet;
import java.util.Set;

/**
 * Minimal faction aggregate to seed integrated faction mechanics.
 */
public final class Faction {
    private final String id;
    private final Set<String> members = new HashSet<>();
    private int claimedChunks;
    private int builtStructures;

    public Faction(String id) {
        this.id = id;
    }

    public String id() {
        return id;
    }

    public int memberCount() {
        return members.size();
    }

    public void addMember(String playerId) {
        members.add(playerId);
    }

    public int claimedChunks() {
        return claimedChunks;
    }

    public void claimChunk() {
        claimedChunks++;
    }

    public int builtStructures() {
        return builtStructures;
    }

    public void incrementStructures() {
        builtStructures++;
    }
}

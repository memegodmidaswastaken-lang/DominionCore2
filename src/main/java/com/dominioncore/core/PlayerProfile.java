package com.dominioncore.core;

import java.util.Objects;

/**
 * Runtime player progression state.
 */
public final class PlayerProfile {
    private final String playerId;
    private String bloodlineId;
    private String primaryDominionId;
    private String secondaryDominionId;

    public PlayerProfile(String playerId) {
        this.playerId = Objects.requireNonNull(playerId, "playerId");
    }

    public String playerId() {
        return playerId;
    }

    public String bloodlineId() {
        return bloodlineId;
    }

    public void bloodlineId(String bloodlineId) {
        this.bloodlineId = bloodlineId;
    }

    public String primaryDominionId() {
        return primaryDominionId;
    }

    public void primaryDominionId(String primaryDominionId) {
        this.primaryDominionId = primaryDominionId;
    }

    public String secondaryDominionId() {
        return secondaryDominionId;
    }

    public void secondaryDominionId(String secondaryDominionId) {
        this.secondaryDominionId = secondaryDominionId;
    }
}

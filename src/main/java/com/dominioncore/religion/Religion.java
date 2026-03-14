package com.dominioncore.religion;

import java.util.HashSet;
import java.util.Set;

/**
 * Basic religion model with follower-based faith generation.
 */
public final class Religion {
    private final String id;
    private final String deityPlayerId;
    private final Set<String> followers = new HashSet<>();
    private int faith;

    public Religion(String id, String deityPlayerId) {
        this.id = id;
        this.deityPlayerId = deityPlayerId;
    }

    public String id() {
        return id;
    }

    public String deityPlayerId() {
        return deityPlayerId;
    }

    public int followerCount() {
        return followers.size();
    }

    public int faith() {
        return faith;
    }

    public void addFollower(String playerId) {
        followers.add(playerId);
    }

    public void onPrayerEvent(int onlineFollowers, boolean nearTemple, boolean ritualCompleted) {
        int gain = Math.max(1, onlineFollowers);
        if (nearTemple) {
            gain += 3;
        }
        if (ritualCompleted) {
            gain += 10;
        }
        faith += gain;
    }
}

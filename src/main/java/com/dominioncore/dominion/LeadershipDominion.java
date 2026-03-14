package com.dominioncore.dominion;

import com.dominioncore.api.ScalingContext;

/**
 * Leadership formula from vision docs:
 * Authority = (Members * 2) + (Chunks * 3) + (Online * 5)
 */
public final class LeadershipDominion implements Dominion {

    @Override
    public String id() {
        return "leadership";
    }

    @Override
    public DominionType type() {
        return DominionType.LEADERSHIP;
    }

    @Override
    public int computeScore(ScalingContext context) {
        return (context.factionMembers() * 2)
                + (context.claimedChunks() * 3)
                + (context.onlineFollowers() * 5);
    }
}

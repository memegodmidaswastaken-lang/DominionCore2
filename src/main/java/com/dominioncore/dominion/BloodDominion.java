package com.dominioncore.dominion;

import com.dominioncore.api.ScalingContext;

/**
 * Blood-based dominion: grows from combat and survival pressure.
 */
public final class BloodDominion implements Dominion {

    @Override
    public String id() {
        return "blood";
    }

    @Override
    public DominionType type() {
        return DominionType.BLOOD;
    }

    @Override
    public int computeScore(ScalingContext context) {
        return (context.kills() * 5) + (context.damageDealt() / 10) + (context.survivalTicks() / 1200);
    }
}

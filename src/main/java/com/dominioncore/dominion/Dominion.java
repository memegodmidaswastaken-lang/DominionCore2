package com.dominioncore.dominion;

import com.dominioncore.api.ScalingContext;

/**
 * Dominion defines how a player's power scales.
 */
public interface Dominion {
    String id();

    DominionType type();

    int computeScore(ScalingContext context);
}

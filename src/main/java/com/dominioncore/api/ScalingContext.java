package com.dominioncore.api;

/**
 * Runtime values used by scaling formulas.
 */
public record ScalingContext(
        int kills,
        int damageDealt,
        int survivalTicks,
        int factionMembers,
        int claimedChunks,
        int onlineFollowers,
        int faith,
        int souls,
        int donationsReceived
) {
}

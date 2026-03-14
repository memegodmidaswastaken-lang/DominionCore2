package com.dominioncore.core;

import com.dominioncore.api.ScalingContext;

public final class EngineSmokeTest {
    public static void main(String[] args) {
        DominionCoreEngine engine = Bootstrap.createEngineWithDefaults();

        PlayerProfile profile = new PlayerProfile("player-1");
        profile.bloodlineId("hemoknight");
        profile.primaryDominionId("leadership");
        profile.secondaryDominionId("blood");

        ScalingContext context = new ScalingContext(
                12,     // kills
                540,    // damage
                72000,  // survival ticks
                8,      // faction members
                25,     // claimed chunks
                4,      // online followers
                0,
                0,
                0
        );

        int power = engine.totalPower(profile, context);
        if (power <= 0) {
            throw new AssertionError("Expected positive power score, got " + power);
        }

        System.out.println("EngineSmokeTest passed with power=" + power);
    }
}

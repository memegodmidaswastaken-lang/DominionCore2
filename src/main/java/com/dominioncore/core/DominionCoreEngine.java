package com.dominioncore.core;

import com.dominioncore.api.ScalingContext;
import com.dominioncore.bloodline.Bloodline;
import com.dominioncore.dominion.Dominion;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Headless core engine for progression logic.
 * Minecraft integration layer can call into this service.
 */
public final class DominionCoreEngine {
    private final Map<String, Bloodline> bloodlines = new HashMap<>();
    private final Map<String, Dominion> dominions = new HashMap<>();

    public void registerBloodline(Bloodline bloodline) {
        bloodlines.put(bloodline.id(), bloodline);
    }

    public void registerDominion(Dominion dominion) {
        dominions.put(dominion.id(), dominion);
    }

    public Optional<Bloodline> bloodline(String id) {
        return Optional.ofNullable(bloodlines.get(id));
    }

    public Optional<Dominion> dominion(String id) {
        return Optional.ofNullable(dominions.get(id));
    }

    public int totalPower(PlayerProfile player, ScalingContext context) {
        int bloodlinePower = bloodline(player.bloodlineId())
                .map(value -> value.scalingScore(context))
                .orElse(0);

        int primaryPower = dominion(player.primaryDominionId())
                .map(value -> value.computeScore(context))
                .orElse(0);

        int secondaryPower = dominion(player.secondaryDominionId())
                .map(value -> value.computeScore(context) / 2)
                .orElse(0);

        return bloodlinePower + primaryPower + secondaryPower;
    }
}

package com.dominioncore.core;

import com.dominioncore.bloodline.Bloodline;
import com.dominioncore.dominion.BloodDominion;
import com.dominioncore.dominion.LeadershipDominion;

import java.util.List;

/**
 * Registers built-in content for early development.
 */
public final class Bootstrap {
    private Bootstrap() {
    }

    public static DominionCoreEngine createEngineWithDefaults() {
        DominionCoreEngine engine = new DominionCoreEngine();

        engine.registerBloodline(new Bloodline(
                "hemoknight",
                "Hemo Knight",
                List.of("Blood Sense", "Rage Shield"),
                List.of("Crimson Lunge", "Vein Burst"),
                "blood",
                ctx -> ctx.kills() * 3 + ctx.damageDealt() / 20
        ));

        engine.registerDominion(new BloodDominion());
        engine.registerDominion(new LeadershipDominion());
        return engine;
    }
}

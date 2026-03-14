package com.dominioncore.bloodline;

import com.dominioncore.api.ScalingContext;

import java.util.List;
import java.util.Objects;
import java.util.function.ToIntFunction;

/**
 * A bloodline defines innate powers and a scaling condition.
 */
public final class Bloodline {
    private final String id;
    private final String displayName;
    private final List<String> passives;
    private final List<String> actives;
    private final String uniqueResource;
    private final ToIntFunction<ScalingContext> scalingFunction;

    public Bloodline(
            String id,
            String displayName,
            List<String> passives,
            List<String> actives,
            String uniqueResource,
            ToIntFunction<ScalingContext> scalingFunction
    ) {
        this.id = Objects.requireNonNull(id, "id");
        this.displayName = Objects.requireNonNull(displayName, "displayName");
        this.passives = List.copyOf(passives);
        this.actives = List.copyOf(actives);
        this.uniqueResource = Objects.requireNonNull(uniqueResource, "uniqueResource");
        this.scalingFunction = Objects.requireNonNull(scalingFunction, "scalingFunction");
    }

    public String id() {
        return id;
    }

    public String displayName() {
        return displayName;
    }

    public List<String> passives() {
        return passives;
    }

    public List<String> actives() {
        return actives;
    }

    public String uniqueResource() {
        return uniqueResource;
    }

    public int scalingScore(ScalingContext context) {
        return Math.max(0, scalingFunction.applyAsInt(context));
    }
}

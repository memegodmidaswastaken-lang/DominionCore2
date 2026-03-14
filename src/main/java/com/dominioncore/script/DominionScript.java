package com.dominioncore.script;

import java.util.ArrayList;
import java.util.List;

/**
 * Parsed representation of a DominionScript declaration.
 */
public record DominionScript(String dominionName, List<String> rules) {
    public DominionScript {
        rules = List.copyOf(rules);
    }

    public static DominionScript empty(String dominionName) {
        return new DominionScript(dominionName, new ArrayList<>());
    }
}

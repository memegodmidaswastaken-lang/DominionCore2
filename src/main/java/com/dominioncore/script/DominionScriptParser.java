package com.dominioncore.script;

import java.util.ArrayList;
import java.util.List;

/**
 * Tiny parser seed for DominionScript.
 *
 * Supported v0 format:
 * dominion "Name":
 *     <rule>
 *     <rule>
 */
public final class DominionScriptParser {

    public DominionScript parse(String source) {
        String[] lines = source.split("\\R");
        if (lines.length == 0) {
            throw new IllegalArgumentException("Empty script");
        }

        String header = lines[0].trim();
        if (!header.startsWith("dominion \"") || !header.endsWith("\":")) {
            throw new IllegalArgumentException("Script must start with: dominion \"Name\":");
        }

        String dominionName = header.substring("dominion \"".length(), header.length() - 2);
        List<String> rules = new ArrayList<>();
        for (int i = 1; i < lines.length; i++) {
            String line = lines[i].strip();
            if (!line.isBlank()) {
                rules.add(line);
            }
        }

        return new DominionScript(dominionName, rules);
    }
}

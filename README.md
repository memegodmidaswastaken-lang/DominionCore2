# DominionCore2

DominionCore2 is an early-stage foundation for the DominionCore Minecraft mod vision.

## Implemented in this commit

- Core progression engine (`DominionCoreEngine`) for calculating total player power.
- Bloodline model with passives, actives, unique resource, and scaling function.
- Dominion system with pluggable dominions and built-in:
  - Blood dominion
  - Leadership dominion (using `Authority = Members*2 + Chunks*3 + Online*5`)
- Basic faction and religion domain models.
- Initial DominionScript parser for `dominion "Name":` blocks.
- Bootstrap content registration with a starter bloodline.
- Smoke test executable for engine validation.

## Project layout

- `src/main/java/com/dominioncore/core` — engine and bootstrap
- `src/main/java/com/dominioncore/bloodline` — bloodline domain
- `src/main/java/com/dominioncore/dominion` — dominion domain
- `src/main/java/com/dominioncore/faction` — faction domain
- `src/main/java/com/dominioncore/religion` — religion domain
- `src/main/java/com/dominioncore/script` — DominionScript parser seed
- `src/test/java/com/dominioncore/core` — smoke test

## Run local smoke test

```bash
mkdir -p out
javac -d out $(find src/main/java src/test/java -name "*.java")
java -cp out com.dominioncore.core.EngineSmokeTest
```

## Next milestones

1. Integrate with Minecraft mod loader lifecycle (Fabric/NeoForge target).
2. Add JSON-driven content loading for bloodlines/dominions.
3. Expand DominionScript parser into a typed AST + evaluator.
4. Build first in-game custom GUI screens.
5. Add persistence and multiplayer-safe state sync.

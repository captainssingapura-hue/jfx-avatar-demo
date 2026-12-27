# jfx-avatar-demo

The first engine's game, drawn by JavaFX, and all that is tied to it. It was taken out of
[innocent-melons](https://github.com/captainssingapura-hue/innocent-melons) whole on 27 December 2026, with its history:
each file's goes back through where it was there.

| Folder | What it is |
|---|---|
| `avatar-demo` | the game: a robot built of boxes that walks, flies, drives and fights, and its benches ([its README](avatar-demo/README.md)) |
| `lifts-lab`, `buildings-lab` | the first labs: lifts, and office towers |
| `marina-bay` | Singapore's Marina Bay with its 81 towers ([its README](marina-bay/README.md)) |
| `qingming` | the river of the Qingming scroll ([its README](qingming/README.md)) |
| `campus` | the campus: its emblem and its headquarters |
| `the-buildings` | every building there is, the older ones among them, in one catalogue |
| `body-bench` | the body's benches, in the game's model view |
| `legacy` | maps set aside: the melons' village, the melon town, the forest road |

## The engine it is built on

All of it is built on one version of innocent-melons, `0.1.0`: the engine as it was the day this was taken out, which never
changes. It is said in one place, `engine.version` in `pom.xml`. What is done in the engine since is not here until that
is moved to a later version, and nothing in the engine is built on anything here.

That version is the tag `v0.1.0` in innocent-melons, and is not on Maven Central: it is installed once on each machine.
From a checkout of that repository:

```
git worktree add ../engine-0.1.0 v0.1.0
```

```
mvn -f ../engine-0.1.0/pom.xml install -DskipTests
```

## Build

Java 25 and Maven, on Windows (the JavaFX and LWJGL it carries are Windows').

```
mvn install
```

The tests that take five seconds or more are left out; `-DexcludedGroups=none` runs them too. Then, for the game:

```
java -jar avatar-demo/target/avatar-demo.jar
```

Map data © OpenStreetMap contributors, available under the Open Database License (ODbL).

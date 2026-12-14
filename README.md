# Orbit HitColor

Tint the living entity under your crosshair with a configurable color and opacity.

## Features

- **Enabled** toggle, custom **Color**, and **Opacity** slider (0.01 steps)
- **Players Only** — restrict the tint to players instead of every living entity
- **With Armor** *(new in the 1.20.4 port)* — also tint the armor worn by the
  targeted entity. Works for players **and** other living entities (e.g. a zombie
  in diamond armor highlights together with its armor). Off by default = body only,
  exactly like the original mod
- **Toggle Key** keybind to switch the tint on/off in-game

## Supported versions

- Minecraft 1.8.9 on Ornithe (upstream 1.0.0)
- **Minecraft 1.20.4 on Fabric** — this repository, tag `v1.1.0+1.20.4`

## Requirements (1.20.4)

- Minecraft 1.20.4, Fabric Loader ≥ 0.16.10, **Java 17**
- [OneConfig](../oneconfig) 1.11.3 and [PolyCompose](../polycompose) 3.1.7
  (both built for 1.20.4)

## Building (1.20.4)

JDK 21+ to run Gradle (the mod targets Java 17). Publish the sibling ports
first, then build:

```sh
cd ../polycompose && ./gradlew ":1.20.4-fabric:publishToMavenLocal" :core:publishToMavenLocal :compose-ui:publishToMavenLocal
cd ../oneconfig && ./gradlew :modules:config:publishToMavenLocal :modules:config-impl:publishToMavenLocal :modules:hud:publishToMavenLocal :modules:events:publishToMavenLocal :modules:notifications:publishToMavenLocal :modules:ui:publishToMavenLocal :modules:ui-compat:publishToMavenLocal :modules:internal:publishToMavenLocal :modules:utils:publishToMavenLocal :modules:mod-toggles:publishToMavenLocal :minecraft:1.20.4-fabric:publishToMavenLocal
cd ../orbithitcolor && ./gradlew build
```

Full port notes: [PORTING.md](PORTING.md)

## License

No license file is included with the original mod; treat the sources as
all-rights-reserved unless the author adds a `LICENSE` file.

# Orbit HitColor 1.20.4 Fabric port (+ "With Armor" feature)

This copy of Orbit HitColor (upstream 1.0.0 for 1.8.9/Ornithe) is ported to
**Minecraft 1.20.4 on Fabric** (Java 21), in `../` alongside the other ports.
Build `../polycompose` and `../oneconfig` first (publishToMavenLocal), then this.

The port was written source-only: **nothing was built** (no Gradle run).

## New feature: "With Armor"

New config toggle **`With Armor`** (default off, so existing behavior is unchanged):

- **Off (original behavior):** only the entity's body model is tinted. The living
  renderer mixin marks the crosshair target while it renders, and the new
  `EntityModelMixin` applies the tint only during that entity's
  `model.renderToBuffer(...)` draw — armor layer draws afterwards are untouched.
- **On:** the tint is applied for the whole `LivingEntityRenderer.render(...)`
  call (HEAD→RETURN), so **body + armor + held items** all get the color/opacity
  tint. This works for **every living entity**, not just players — a zombie in
  diamond armor highlights with its armor too. `Players Only` still filters
  *which* entities qualify, exactly as before; `With Armor` only widens *what*
  gets tinted on a qualifying entity.

Tinting uses `RenderSystem.setShaderColor` + blend state (saved/restored around
each draw, mirroring the 1.8.9 GL state handling).

## What changed for 1.20.4

- **Mappings/packages:** Feather 1.8.9 names → Mojang 1.20.4
  (`world.entity.LivingEntity`, `world.entity.player.Player`, `minecraft.level`,
  `getCameraEntity()`, `hitResult` + `EntityHitResult.getEntity()`).
- **Renderer hook:** 1.8.9's `renderModel(...)` doesn't exist on 1.20.4, so the
  body tint now hooks `EntityModel.renderToBuffer(...)` (see above) and the full
  tint hooks `LivingEntityRenderer.render(...)`. Legacy `GlStateManager` calls
  replaced with `RenderSystem` equivalents.
- **Keybinds:** LWJGL 2 polling (`org.lwjgl.input.*`) → **LWJGL 3 GLFW**
  (`glfwGetKey`/`glfwGetMouseButton` on the window handle). OneConfig's
  `keybind.test(keys, mouse, mods)` contract is unchanged (GLFW key codes;
  mods bitmask 1=Shift, 2=Ctrl, 4=Alt, 8=Meta — verified against the sibling
  OneConfig 1.11.3 sources).
- **Build:** Ploceus/Feather → Loom **1.14.5** + official Mojang mappings,
  Gradle wrapper **9.9.3** (Loom 1.14.5 needs plugin api-version 9.2+; the
  original Loom 1.7.4 + Gradle 8.10.2 pairing no longer resolves its plugin
  marker), Loader **0.16.10**, **Java 21** (OneConfig's `design-ui` is Java 21
  bytecode; refmap renamed to `orbit-hitcolor-refmap.json`). The Groovy DSL
  build cannot run its daemon on JDK 25 (old Gradle/Groovy), so CI publishes the
  siblings on JDK 25 and switches to JDK 21 for this build. OneConfig modules
  and polycompose-core pinned to the sibling builds (`1.11.3` / `3.1.7`) via
  Maven Local. Mod version bumped to **1.1.0** for the new feature.
- **`fabric.mod.json`:** `minecraft: 1.20.4`, `oneconfig >= 1.11.3`, `java >= 21`.

## First-build checklist

1. Publish `../polycompose` (:1.20.4-fabric:publishToMavenLocal), then
   `../oneconfig` (:minecraft:1.20.4-fabric:publishToMavenLocal).
2. `./gradlew build` (JDK 21 to run Gradle; the mod targets Java 21).
3. In-game check: aim at a player/zombie in armor — tint covers the body only
   by default; flip **With Armor** on in the OneConfig screen and confirm the
   armor pieces take the same color/opacity; combine with **Players Only** to
   confirm zombies drop out again.

# Anchor PvP Client 1.2 — Fabric 1.21.11

This revision adds actual client-side combat interactions to the three modules that were previously UI-only.

## Modules

- **Anchor Aura:** scans nearby target positions, places respawn anchors from the hotbar, charges them with glowstone, and detonates charged anchors outside the Nether. It skips anchor positions inside the configured minimum distance from the local player. This is a basic implementation and is not a full competitive-grade anchor solver.
- **Totem Hit:** repeatedly sends normal Minecraft attack interactions to the nearest player within configured range. It does not bypass server reach, invulnerability frames, shields, or anti-cheat.
- **Fast Crystal:** attacks end crystals near the selected target and attempts crystal placement on nearby valid obsidian/bedrock bases when an end crystal is in the hotbar.
- **Auto JumpReset:** basic jump on the first eligible damage tick.
- **ClickGUI:** Right Shift opens/closes the dark sidebar menu. Select a module, click the enable row, then click settings. Left click toggles/cycles/increases; right click decreases numeric settings.

## Build and install

Requirements: Java 21, Gradle 9.2+, Fabric Loader 0.18.1+, Fabric API for 1.21.11.

```bash
gradle build
```

Copy `build/libs/anchor-pvp-client-1.2.0.jar` to `.minecraft/mods` alongside Fabric API, then launch Minecraft 1.21.11 Fabric. Press Right Shift.

## Important

This is source code, not a prebuilt JAR. I cannot run Minecraft or a Gradle build in this environment, so compilation/runtime compatibility is not verified. The combat logic depends on normal client interactions and server acceptance; many servers prohibit automation. Test in a private world or a server where it is allowed. Anchor placement/detonation and crystal placement are timing- and geometry-sensitive; this starter implementation may need server-specific tuning.

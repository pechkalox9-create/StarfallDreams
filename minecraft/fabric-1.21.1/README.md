# StarfallDreams — Fabric 1.21.1

A client-side Fabric mod for Minecraft Java 1.21.1. This module adds a compact HUD and singleplayer combat-practice readouts. It does not automate attacks or alter server-side gameplay.

## Included

- **HUD:** player coordinates and click statistics.
- **CPS counter:** counts attack-button press transitions and reports the latest one-second window.
- **Practice overlay:** in singleplayer only, shows the entity under the crosshair, its health, and distance.
- **Keybinds:** F8 toggles the HUD, F7 toggles practice information, F6 resets click statistics.
- **Client-only:** no server plugin or protocol changes.

## Build

Requirements: JDK 21 and Gradle 8.8 or compatible.

From this directory:

```bash
gradle build
```

The remapped mod jar is written to `build/libs/starfalldreams-0.1.0.jar`.

## Install

1. Install Fabric Loader for Minecraft 1.21.1.
2. Install the matching Fabric API release.
3. Copy the built StarfallDreams jar into the instance's `mods` directory.
4. Launch the Fabric 1.21.1 profile.

## Controls

| Key | Action |
|---|---|
| F8 | Toggle HUD |
| F7 | Toggle singleplayer practice overlay |
| F6 | Reset click statistics |

The practice overlay is intentionally limited to singleplayer worlds. The project is an original implementation; it does not copy source code from third-party clients.

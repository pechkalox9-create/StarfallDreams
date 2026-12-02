# zxcSOFTINA — Liquid Glass add-on

A separate client-side Fabric add-on for Minecraft 1.21.11. It is intentionally isolated from the original zxcSOFTINA menu: it does not replace, patch, or rearrange that menu.

## Included
- Liquid-glass inspired HUD panels with translucent layers, fine borders, and highlights.
- Coordinates and FPS panel.
- Crosshair target information (name, health, and distance) for local practice and awareness.
- No automated attacks, target rotation, or combat actions.

## Build

Requires Java 21 and Gradle:

```bash
gradle build
```

The JAR is created in `build/libs/`.

## Install

Copy the built JAR into `.minecraft/mods`. Requires Fabric Loader and Fabric API for Minecraft 1.21.11.

## Compatibility note

This is a standalone visual add-on, not a reconstruction of the original closed-source JAR. The original menu and original modules remain untouched. The target panel only reports the entity currently under the crosshair.

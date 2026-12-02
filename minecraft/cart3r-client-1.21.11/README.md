# CART3R CLIENT — Fabric 1.21.11

A client-side Minecraft Fabric mod featuring an original dark/crimson Click GUI.

## Requirements

- Minecraft Java Edition 1.21.11
- Fabric Loader 0.18.4 or newer
- Fabric API 0.141.1+1.21.11
- Java 21

## Build

From this directory, run:

```bash
gradle --no-daemon clean build
```

The remapped mod JAR is written to `build/libs/`. Use the JAR without the `-sources` or `-dev` classifier.

## Controls

- Right Shift: open/close the CART3R menu.
- Click a category to switch panels.
- Click a module row to toggle its local UI state.

## Current scope

This initial release provides the menu framework and local module toggles. Module labels are UI placeholders until their individual HUD or accessibility behavior is implemented. Mouse input uses the Minecraft 1.21.11 event API. It does not include anti-cheat bypasses or server-side exploits.

## License

MIT. See [LICENSE](LICENSE).

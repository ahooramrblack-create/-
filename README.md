# MRBLACK AutoCombo

Meteor addon source project for Minecraft 1.21.11 / Fabric / Java 21.

## What it does
- Detects the rising edge of the normal attack key.
- Locks the entity currently under the crosshair (so another Reach module can provide the crosshair target).
- Repeats client-side attack attempts against that same entity at the configured tick interval.
- Does not change Reach settings, packet range, or server validation.

## Important limitations
This is client-side automation, not a server-side range bypass. A server decides whether an attack is valid and may reject hits outside its accepted reach or block the player with anti-cheat. A displayed Reach value does not guarantee a hit at that distance. Use only where you have permission.

## Build
Use JDK 21 and Gradle 9.x, then run:

```bat
gradle build
```

The JAR, if the build succeeds, will be in `build\libs\`.

The Meteor dependency/version and Loom version may need to be aligned with the exact Meteor 1.21.11 build installed in your launcher. The official Meteor addon guide recommends Java 21 and keeping the template dependencies aligned with the client.

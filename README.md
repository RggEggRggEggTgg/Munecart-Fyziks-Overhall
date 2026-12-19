# Minecart Physics Overhaul
Minecraft Java 1.20.1, Fabric Loader, Fabric API, Java 17.

## Settings
Anyone can check settings with `/minecartphysics check` (or `/minecartphysics`). Only the world host can change settings, even if other players have operator permissions. On a dedicated server without a singleplayer host, these changes are unavailable.
- /minecartphysics check
- /minecartphysics speed 40
- /minecartphysics acceleration 2
- /minecartphysics loss 0.5
- /minecartphysics momentum on
- /minecartphysics momentum off

Speed is in blocks per second. Acceleration and loss are additional changes in blocks per second squared, applied on powered and unpowered rails respectively (in addition to vanilla physics). Momentum off adds extra drag. Vanilla slope physics remain active. Settings reset on server restart. Very high speeds may cause derailments or compatibility issues.

## Build
GitHub Actions builds the mod with Java 17 and Gradle 8.7. Download the minecart-physics-fabric-1.20.1 artifact from the successful Build Minecart Physics run. Install the remapped mod jar and Fabric API in the mods folder. Install on both client and server for multiplayer.

## Vanilla defaults
Set any numeric setting to -1 to use vanilla Minecraft behavior for that setting. All three numeric settings now default to -1. Momentum on/off remains a separate toggle.

Examples:
- /minecartphysics speed -1
- /minecartphysics acceleration -1
- /minecartphysics loss -1

# Minecart Physics Overhaul
Minecraft Java 1.20.1, Fabric Loader, Fabric API, Java 17.

## Settings
Use these commands with cheats enabled or operator permissions:
- /minecartphysics
- /minecartphysics speed 40
- /minecartphysics acceleration 2
- /minecartphysics loss 0.5
- /minecartphysics momentum on
- /minecartphysics momentum off

Speed is in blocks per second. Acceleration and loss are additional changes in blocks per second squared, applied on powered and unpowered rails respectively (in addition to vanilla physics). Momentum off adds extra drag. Vanilla slope physics remain active. Settings reset on server restart. Very high speeds may cause derailments or compatibility issues.

## Build
GitHub Actions builds the mod with Java 17 and Gradle 8.7. Download the minecart-physics-fabric-1.20.1 artifact from the successful Build Minecart Physics run. Install the remapped mod jar and Fabric API in the mods folder. Install on both client and server for multiplayer.

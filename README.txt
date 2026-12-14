DONUT CLIENT 1.1 — Minecraft 1.20.1 / Fabric

What is implemented in this source project:
- F12 opens/closes the DONUT menu.
- Dark purple GUI.
- Working toggles for FPS HUD, coordinates HUD, and crosshair-target block info.
- Target Block Info reports only the block currently hit by the player's normal crosshair raycast.
  It does not reveal blocks hidden by server Anti-Xray or blocks not sent to the client.

Build requirements:
- JDK 17
- Gradle 8.x
- Fabric Loader for Minecraft 1.20.1

Build:
1. Open this folder in IntelliJ IDEA.
2. Allow Gradle to sync.
3. Run the Gradle task: build
4. Find the mod JAR in build/libs/.
5. Put the JAR into .minecraft/mods/ alongside Fabric API.

Note:
This is a source project, not a prebuilt JAR. The project has not been compiled in this environment.
No Anti-Xray bypass is included. No software can guarantee access to block data the server does not send.

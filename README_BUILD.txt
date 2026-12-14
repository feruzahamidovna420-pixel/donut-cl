DONUT Client 1.1 - Fabric 1.20.1 source project

Requirements:
- JDK 17 or newer (21 works too; bytecode is compiled for Java 17)
- Gradle 8.6+ (IntelliJ IDEA downloads it automatically)

Build with IntelliJ IDEA (easiest):
1. File > Open > select this folder, wait for Gradle sync.
2. Gradle panel > Tasks > build > build
3. JAR: build/libs/donut-client-1.1.0.jar  (NOT the -sources.jar)

Build from terminal (if Gradle 8.6+ is installed):
  gradle build --no-daemon

Install:
- Fabric Loader 0.15.x for Minecraft 1.20.1
- Fabric API 0.92.2+1.20.1 in .minecraft/mods/
- Put donut-client-1.1.0.jar in .minecraft/mods/
- Press F12 in-game (rebindable in Controls > DONUT Client)

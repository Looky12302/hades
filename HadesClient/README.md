# Hades Client 0.1.0

A fresh Fabric client-side starter for Minecraft 1.21.11.

## Requirements
- Java 21 JDK
- IntelliJ IDEA (recommended)
- Internet access for Gradle to download Minecraft/Fabric dependencies

## Open the project
1. Extract the ZIP.
2. Open the `HadesClient` folder in IntelliJ IDEA.
3. Trust the Gradle project and allow Gradle to sync.
4. Set the project SDK and Gradle JVM to Java 21.
5. Run the Gradle task `build`.

The remapped mod JAR will be in `build/libs/` (use the JAR without `-sources`).

## In-game
- Install Fabric Loader 0.18.1 for Minecraft 1.21.11.
- Install Fabric API 0.141.7+1.21.11.
- Copy the built Hades JAR into `.minecraft/mods`.
- Press Right Shift to open the menu.

## Important
The four visible module buttons are UI placeholders right now. They toggle their state,
but their actual HUD features have not been implemented yet. This clean first build gives
us a working base to test before adding features one at a time.

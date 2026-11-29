# Reusable Wind Charges (Fabric 1.21.1)

## How to Compile into a Mod `.jar`
Because compiling a Fabric mod requires downloading Minecraft mappings and libraries via Gradle, follow these steps on your computer:

1. Extract this ZIP file into a folder.
2. Open a terminal/command prompt inside that folder.
3. Ensure you have **Java 21** installed (`java -version`).
4. Run Gradle build (if you have Gradle installed, run `gradle build`; otherwise generate the wrapper or open the folder in IntelliJ IDEA with the Minecraft Development plugin):
   ```bash
   gradle build
   ```
5. Once finished, your ready-to-use mod file will be located at:
   `build/libs/reusable-wind-charges-1.0.0.jar`
6. Drop that `.jar` file into your Modrinth instance's `mods` folder!

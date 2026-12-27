# Natural Disasters — Fabric 1.21.1 (prototype)

This is a **starter prototype source project**, not a finished disaster simulation. It adds the `/disaster` command family and visual particle effects around the player.

## Requirements
- Minecraft Java Edition 1.21.1
- Fabric Loader
- Fabric API for Minecraft 1.21.1
- Java Development Kit (JDK) 21 to build

## Commands
- `/disaster help`
- `/disaster status`
- `/disaster tornado`
- `/disaster storm`
- `/disaster hail`
- `/disaster lightning`
- `/disaster earthquake`
- `/disaster meteor`
- `/disaster flood`
- `/disaster blizzard`
- `/disaster wildfire`

**Important:** These commands currently display themed particle effects and messages. They do not yet create full physical disasters, damage terrain, spawn actual tornado funnels, or simulate floods/meteors. Those features need further development and in-game testing.

## Build locally
Install Gradle 8.10.2 and JDK 21, then run in this folder:
```bash
gradle build
```
The mod JAR will be in `build/libs/`.

## Build with GitHub
1. Upload the contents of this folder to a GitHub repository.
2. Add `.github/workflows/build.yml` (provided in this project).
3. Open the repository's **Actions** tab and run the workflow.
4. Download the `NaturalDisasters-JAR` artifact from the completed workflow.

Always back up Minecraft worlds before testing experimental mods.

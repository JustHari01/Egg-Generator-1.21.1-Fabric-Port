# Egg Generator (UNOFFICIAL)

Build a compact egg farm for your bakery or dispenser setup. Place a generator above a hopper that feeds into a chest. The chicken inside the model is decorative. The server produces eggs without spawning chickens.

## Crafting and upgrades

- **Iron** produces one egg every 40 ticks. Fill the top row with glass. Place wheat seeds between two eggs in the middle and dirt between two iron ingots at the bottom.
- **Gold** takes 30 ticks. Surround the iron generator with four gold ingots in the corners, wheat seeds above and below, and eggs on either side.
- **Diamond** takes 20 ticks. Repeat the gold recipe with a gold generator and diamonds in the corners.
- **Netherite** takes 10 ticks. Use a smithing table with a netherite upgrade template, a diamond generator and a netherite ingot.

## Port changes

Each machine stores up to 16 eggs. A full machine pauses production until space opens up. Breaking a machine releases any stored eggs. Use a pickaxe to collect the block.

## Installation

Install on the client and server with Minecraft 1.21.1, Java 21, Fabric Loader 0.16.14 or newer and [Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api).

Dedicated server tests covered production, hopper extraction, storage across restarts and block drops using commands. Client rendering and manual crafting remain untested.

## Build

Run `gradle build` with Gradle 8.14.3 and JDK 21.

## Credits

Unofficial port of [Egg Generator by OffsetMonkey538](https://modrinth.com/mod/egg-generator), based on [the MIT-licensed 1.20.1 source](https://github.com/OffsetMods538/Egg-Generator/tree/791211a8ad3f0c731c3e7898ed9fbd2e3e359f92). [Port source and issues](https://github.com/JustHari01/Egg-Generator-1.21.1-Fabric-Port).

AI tools assisted with porting, testing, icon preparation and documentation.
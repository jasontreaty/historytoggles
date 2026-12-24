# History Toggles

A Fabric mod for Minecraft 26.4.1 that brings back fixed bugs and exploits from Minecraft's history, chosen per world.

## Install

1. Install Fabric Loader (0.20.1 or newer) and Fabric API for 26.4.1.
2. Download [`download/historytoggles-0.2.0.jar`](download/historytoggles-0.2.0.jar) (open it, then use the download button). The first build, 0.1.0, is kept in the same folder.
3. Put the jar in your `.minecraft/mods` folder.

## Use

Create World → **More** tab → **History Toggles...**

- **Default view:** the changes that work so far, with the preset turned on.
- **Advanced view:** all 1,643 changes from the bug sheet, grouped by update in release order, searchable. It starts with everything off except the first update, so you can go through and build the version you want. Each update has All on / All off buttons. Ones without code yet are greyed out.

Choices are saved in the world folder as `historytoggles.json`.

## Working toggles

Added in 0.2.0, oldest first:

- Classic: breaking TNT in Survival makes it vanish
- Indev: infinite reach (64 blocks)
- Infdev: hostile mobs spawn in bright light
- Alpha 1.2: zombified piglins and ghasts hurt by fire and lava; ridden pigs and minecarts twice as fast
- 1.2: cows and mooshrooms breed together
- 1.3: explosions don't push players; no damage from 4-block falls
- 1.4: zombies don't burn in sunlight

From 0.1.0:


- Mobs spawn on honey blocks (MC-312717)
- Mobs spawn on moving piston blocks (MC-163978)
- Turtle eggs hatch in the Nether and End (MC-305888)
- Nether portal search one block wider (MC-101556)
- Angry zombified piglins give player-kill drops and XP however they die (MC-56653)
- Shields don't block TNT (MC-261433)
- Shields don't block end crystal, bed, respawn anchor or ghast fireball explosions (MC-188247)

## Build

Java 25: `./gradlew build`, output in `build/libs/`.

# History Toggles

A Fabric mod for Minecraft 26.4.1 that brings back fixed bugs and exploits from Minecraft's history, chosen per world.

## Install

1. Install Fabric Loader (0.20.1 or newer) and Fabric API for 26.4.1.
2. Download [`download/historytoggles-0.34.0.jar`](download/historytoggles-0.34.0.jar) (open it, then use the download button). Earlier builds are kept in the same folder.
3. Put the jar in your `.minecraft/mods` folder.

## Use

Create World → **More** tab → **History Toggles...**

Each toggle is one fix from Minecraft's history. **On** applies the fix, as in today's game. **Off** brings back the behavior from before it.

- **Default view:** every fix is on, so the game plays like normal 26.4.1. Turn off the ones you want back.
- **Advanced view:** all 1,643 changes, grouped by update in release order and searchable. It starts with only the first update's fixes on, so you add updates to build the version you want. Each update has All on / All off buttons. Changes whose old behavior isn't coded yet stay on and are greyed out.

Choices are saved in the world folder as `historytoggles.json` (the list of fixes that are off). Worlds saved by 0.1.0 or 0.2.0 keep the same behavior.

## Playable changes (turn the fix off to get the old behavior)

Added in 0.34.0:

- Floating redstone torches
- Hoppers can't take empty buckets out of furnaces
- Flowing water pushes flying players
- Horses climb ladders and vines

Added in 0.33.0:

- Skeleton arrows hurt in Peaceful
- Wild wolves can be bred
- Efficiency speeds up mining every block

Added in 0.32.0:

- Repeaters above 1 tick ignore short pulses
- Burning endermen don't teleport

Added in 0.31.0:

- Tipped arrows in the ground keep their effect

Added in 0.30.0:

- The wither can take potion effects
- Ores and spawners blown up by players drop no XP

Added in 0.29.0:

- Flaming arrows light waterlogged campfires

Added in 0.28.0:

- Endermen place blocks on bedrock
- Minecarts don't burn in lava
- Breaking a furnace gives no XP
- Shearing a snow golem drops no pumpkin

Added in 0.27.0:

- Fishing line never snaps from distance

Added in 0.26.0:

- Lightning burns and damages armor stands
- Invulnerable boats and minecarts can still be broken
- Endermen pick up blocks through walls

Added in 0.25.0:

- Nether portals can be lit in the End
- Skeleton horse traps ignore the mob spawning rule
- Tamed wolves attack tamed cats

Added in 0.24.0:

- Bone meal doesn't grow saplings on farmland
- Grown-up animals keep following their parent
- Endermen place blocks where they couldn't normally stay

Added in 0.23.0:

- Nether portals spawn zombified piglins with monster spawning off
- Baby zombies drop no loot or XP
- Lightning pigmen have no gold sword
- Angry wolves can be leashed

Added in 0.22.0:

- Boats and minecarts broken in Creative drop as items
- Changing dimension clears potion effects
- Naturally spawned iron golems and tamed wolves can despawn
- Feeding an animal already in love still uses the food
- Weapons don't lose durability on the ender dragon

Added in 0.20.0:

- Redstone dust, repeaters and comparators float on opened trapdoors (only a real block update pops them)

Added in 0.19.0:

- Creepers that were about to blow can explode while dying
- Tame wolves attack tamed horses
- Breeding gives XP with doMobLoot off
- Enchanting offers reroll when you die

Added in 0.18.0 (Classic to 1.4, second look):

- Anvils apply any enchanted book to any item
- Walls are one block high for collision
- Every skeleton picks up items
- Burning animals don't panic
- Minecarts can't use Nether portals
- Placed boats always face the same way
- Creative players can drown
- Flaming arrows don't light TNT from the top

Added in 0.17.0:

- Update suppression (instant, recursive block updates; a suppressed player action is cut off instead of kicking you)
- Item shadowing, mob inventory shadowing and suppression block placement (these turn on update suppression)

Added in 0.16.0:

- Village iron golems spawn on leaves, glass and sea lanterns

Added in 0.15.0:

- Zero-tick farms for sugar cane, cactus, bamboo and chorus flowers

Added in 0.14.0:

- Carrots and warped fungus on a stick never break
- Sleeping always resets the rain timer
- Mobs drop XP with doMobLoot off

Added in 0.13.0:

- Lighting TNT doesn't use flint and steel durability
- Fire charges don't light TNT directly
- Blaze fireballs start fires with mobGriefing off
- Turtle eggs only hatch on regular sand

Added in 0.12.0:

- Mobs trample farmland with mobGriefing off
- Baby cows can be milked
- Grass and mycelium survive underwater

Added in 0.11.0:

- Jump Boost doesn't reduce fall damage
- Totems of Undying aren't used up
- Passive mob spawn eggs aren't used up

Added in 0.10.0 (redstone):

- Pistons push obsidian and reinforced deepslate
- Pistons push blocks past the world border
- Flaming arrows don't set off TNT minecarts
- Flowing water doesn't push minecarts or lit TNT

Added in 0.9.0 (dupes):

- Tall plants, tall flowers, tall grass and large ferns drop twice when the block under them breaks

Added in 0.8.0 (1.17 to 1.20):

- Undead riding minecarts don't burn
- Mobs spawn on scaffolding and chorus flowers
- Any block between a bookshelf and an enchanting table blocks it
- Fire charges aren't used up lighting creepers

Added in 0.7.0 (1.13 to 1.16):

- Baby zombies don't burn in daylight
- Drowned never spawn naturally in rivers
- Hostile mobs spawn on glowstone and sea lanterns
- Furnace minecarts take any item as fuel
- Baby pigs struck by lightning become adult zombified piglins
- Items, minecarts and XP orbs break turtle eggs
- Llamas eat hay bales while already in love mode

Added in 0.6.0 (1.9 to 1.12):

- A dragon egg from every dragon kill
- Ender dragon breaks End portals and gateways
- Cactus survives underwater
- Silverfish hide in blocks with mobGriefing off
- Explosions don't push Creative players
- Undead in boats don't burn
- All hostile mobs spawn on magma blocks
- Wither breaks structure blocks, structure voids, piston heads and End gateways
- Pets riding vehicles still teleport to you
- Ladders and tripwire hooks on any block

Added in 0.5.0 (1.5 to 1.8):

- Golems and the wither only use up their head blocks
- Hoppers put any item in any slot
- Bone meal always grows huge mushrooms
- Ender dragon and silverfish ignore mobGriefing
- Sugar cane without water
- Unpickable arrows never despawn
- Dropped items trample farmland
- Infested blocks release two silverfish
- Spawner monsters ignore light

Added in 0.4.0:

- Alpha 1.2.6: opening a chest uses up the held item
- Beta 1.5: climb ladders touching your head
- Beta 1.6: furnaces and dispensers keep their contents when broken
- Beta 1.9 pre-release: Silk Touch picks up spawners
- 1.2: zombies break iron doors
- 1.4: wither spawn explosion ignores mobGriefing; falling anvils repair themselves; any item in armor slots; exploded TNT drops as an item; wither breaks End portals

Changes that can't be brought back, or aren't coded yet, give the reason in their tooltip in the menu.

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

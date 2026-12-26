package net.historytoggles;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * The toggles that actually change the game. Each id matches a row of the bug sheet
 * (the row's first MC- bug number). A row without code here is listed in the menu but greyed out.
 */
public final class Toggles {
	public static final String HONEY_SPAWNS = "mc-312717";
	public static final String MOVING_BLOCK_SPAWNS = "mc-163978";
	public static final String TURTLE_EGGS_ANYWHERE = "mc-305888";
	public static final String WIDER_PORTAL_SEARCH = "mc-101556";
	public static final String PIGLIN_PLAYER_LOOT = "mc-56653";
	public static final String SHIELDS_IGNORE_TNT = "mc-261433";
	public static final String SHIELDS_IGNORE_OTHER_EXPLOSIONS = "mc-188247";

	// Earliest changes, oldest first (ids are slugs because these rows have no bug numbers).
	public static final String TNT_VANISHES = "tnt_disappearing_when_hit_in_survival";
	public static final String INFINITE_REACH = "infinite_reach";
	public static final String BRIGHT_SPAWNS = "hostile_mobs_spawning_in_bright_areas";
	public static final String NETHER_MOBS_BURN = "zombie_pigmen_and_ghasts_hurt_by_fire_and_lava";
	public static final String FAST_RIDING = "ridden_minecarts_and_pigs_moving_twice_as_fast";
	public static final String COW_MOOSHROOM_BREEDING = "cows_breeding_with_mooshrooms";
	public static final String NO_EXPLOSION_KNOCKBACK = "explosions_not_pushing_players_back";
	public static final String SAFE_FOUR_BLOCK_FALLS = "no_fall_damage_from_4_block_falls";
	public static final String ZOMBIES_DONT_BURN = "zombies_not_burning_in_sunlight";

	// Batch 2: Alpha to 1.4.
	public static final String CHESTS_EAT_ITEMS = "items_used_up_when_opening_chests";
	public static final String LADDERS_ANY_PART = "climbing_ladders_with_any_part_of_the_body";
	public static final String CONTAINERS_KEEP_ITEMS = "furnaces_and_dispensers_not_dropping_contents_wh";
	public static final String SILK_TOUCH_SPAWNERS = "silk_touch_picking_up_spawners";
	public static final String ZOMBIES_BREAK_IRON_DOORS = "zombies_breaking_iron_doors";
	public static final String WITHER_SPAWN_GRIEFS = "wither_s_spawn_explosion_ignoring_mobgriefing";
	public static final String ANVIL_RESET_ON_FALL = "anvil_reset_to_undamaged_when_the_block_under_it";
	public static final String FALLING_ANVILS_REPAIR = "falling_anvils_repairing_themselves";
	public static final String ANY_ITEM_ARMOR = "any_item_in_armour_slots";
	public static final String EXPLODED_TNT_DROPS = "mc-647";
	public static final String WITHER_BREAKS_PORTALS = "mc-1243";

	// Batch 3: 1.5 to 1.8.
	public static final String GOLEMS_KEEP_BODY = "mc-5729";
	public static final String HOPPERS_ANY_SLOT = "mc-5748";
	public static final String HUGE_MUSHROOMS_ALWAYS = "mc-8389";
	public static final String DRAGON_IGNORES_GRIEFING = "mc-250";
	public static final String SILVERFISH_IGNORE_GRIEFING = "mc-7134";
	public static final String SUGAR_CANE_NO_WATER = "mc-30615";
	public static final String ARROWS_NEVER_DESPAWN = "mc-31577";
	public static final String ITEMS_TRAMPLE_FARMLAND = "mc-44370";
	public static final String TWO_SILVERFISH = "mc-31081";
	public static final String SPAWNERS_IGNORE_LIGHT = "mc-57831";

	// Batch 4: 1.9 to 1.12.
	public static final String DRAGON_EGG_EVERY_KILL = "mc-83702";
	public static final String DRAGON_BREAKS_PORTALS = "mc-85542";
	public static final String CACTUS_UNDERWATER = "mc-72368";
	public static final String SILVERFISH_ENTER_BLOCKS = "mc-80586";
	public static final String CREATIVE_NO_EXPLOSION_PUSH = "mc-79604";
	public static final String BOAT_UNDEAD_DONT_BURN = "mc-90272";
	public static final String MAGMA_SPAWNS = "mc-102835";
	public static final String EXPLODED_ORES_NO_XP = "mc-176840";
	public static final String WITHER_TAKES_EFFECTS = "mc-226948";
	public static final String ARROWS_LIGHT_WET_CAMPFIRES = "mc-151365";
	public static final String ENDERMEN_PLACE_ON_BEDROCK = "endermen_placing_held_blocks_on_bedrock";
	public static final String MINECARTS_SURVIVE_LAVA = "mc-173526";
	public static final String FURNACE_BREAK_NO_XP = "mc-1601";
	public static final String SHEARED_GOLEM_NO_PUMPKIN = "mc-94094";
	public static final String UNLIMITED_FISHING_LINE = "mc-109255";
	public static final String LIGHTNING_BREAKS_ARMOR_STANDS = "mc-38307";
	public static final String INVULNERABLE_BOATS_BREAK = "mc-18995";
	public static final String ENDERMEN_TAKE_THROUGH_WALLS = "mc-39098";
	public static final String END_NETHER_PORTALS = "mc-7169";
	public static final String SKELETON_TRAPS_IGNORE_RULE = "mc-89064";
	public static final String WOLVES_ATTACK_TAMED_CATS = "mc-109663";
	public static final String FARMLAND_SAPLING_BONEMEAL = "mc-4482";
	public static final String ADULTS_FOLLOW_PARENTS = "mc-40615";
	public static final String ENDERMAN_PLACE_ANYWHERE = "mc-5860";
	public static final String PORTAL_PIGMEN_IGNORE_RULE = "mc-4973";
	public static final String BABY_ZOMBIES_NO_LOOT = "mc-4150";
	public static final String SWORDLESS_LIGHTNING_PIGMEN = "mc-10257";
	public static final String LEASH_ANGRY_WOLVES = "mc-15707";
	public static final String WHEAT_WHILE_IN_LOVE = "mc-562";
	public static final String PETS_DESPAWN = "mc-1407";
	public static final String DRAGON_SWORD_DURABILITY = "mc-5588";
	public static final String CREATIVE_VEHICLE_DROPS = "mc-2503";
	public static final String PORTALS_CLEAR_EFFECTS = "mc-3668";
	public static final String VILLAGE_GOLEMS_DESPAWN = "mc-67538";
	public static final String FLOATING_REDSTONE = "floating_redstone_on_top_of_trapdoors";
	public static final String WOLVES_ATTACK_HORSES = "mc-22879";
	public static final String BREEDING_XP_IGNORES_LOOT_RULE = "mc-28400";
	public static final String ENCHANT_SEED_RESETS_ON_DEATH = "mc-64082";
	public static final String DEAD_CREEPERS_EXPLODE = "creepers_exploding_after_they_die";
	public static final String NO_TNT_FROM_ABOVE_ARROWS = "mc-541";
	public static final String LOW_WALLS = "mc-1745";
	public static final String SKELETONS_ALWAYS_LOOT = "mc-3003";
	public static final String FIRE_DOESNT_PANIC = "mc-721";
	public static final String ANVIL_ANY_ENCHANT = "mc-4203";
	public static final String NO_MINECART_PORTALS = "mc-1969";
	public static final String BOATS_FACE_ONE_WAY = "mc-1140";
	public static final String CREATIVE_DROWNING = "mc-2145";
	public static final String UPDATE_SUPPRESSION = "mc-249082";
	public static final String SUPPRESSION_BLOCK_PLACEMENT = "arbitrary_block_placement_via_suppression";
	public static final String ITEM_SHADOWING = "item_shadowing";
	public static final String MOB_ITEM_SHADOWING = "shadow_items_in_a_mob_inventory";
	public static final String GOLEMS_ON_GLASS_AND_LEAVES = "mc-251650";
	public static final String ZERO_TICK_FARMS = "mc-113809";
	public static final String XP_IGNORES_MOB_LOOT_RULE = "mc-8510";
	public static final String UNBREAKABLE_STEERING_STICKS = "mc-112630";
	public static final String SLEEP_ALWAYS_RESETS_WEATHER = "mc-63340";
	public static final String TNT_LIGHTING_FREE = "mc-17935";
	public static final String FIRE_CHARGES_DONT_LIGHT_TNT = "mc-9275";
	public static final String FIREBALL_FIRE_IGNORES_GRIEFING = "mc-9664";
	public static final String TURTLE_EGGS_ONLY_ON_SAND = "mc-185616";
	public static final String MOBS_TRAMPLE_DESPITE_GRIEFING = "mc-256";
	public static final String MILK_BABY_COWS = "mc-63370";
	public static final String GRASS_LIVES_UNDERWATER = "mc-130137";
	public static final String JUMP_BOOST_NO_FALL_HELP = "mc-268";
	public static final String TOTEM_NOT_USED_UP = "mc-108348";
	public static final String PASSIVE_SPAWN_EGGS_KEPT = "mc-3501";
	public static final String WATER_DOESNT_PUSH_TNT_CARTS = "mc-665";
	public static final String PUSHABLE_OBSIDIAN = "mc-88428";
	public static final String PUSHABLE_REINFORCED_DEEPSLATE = "reinforced_deepslate_movable_by_pistons";
	public static final String PISTONS_IGNORE_BORDER = "mc-54366";
	public static final String FLAME_ARROWS_DONT_LIGHT_TNT_CARTS = "mc-8987";
	public static final String TALL_PLANT_DOUBLE_DROP = "mc-59259";
	public static final String TALL_FLOWER_DOUBLE_DROP = "mc-62758";
	public static final String DOUBLE_PLANT_DOUBLE_DROP = "mc-122163";
	public static final String TALL_GRASS_DOUBLE_DROP = "mc-138453";
	public static final String MINECART_UNDEAD_DONT_BURN = "mc-143732";
	public static final String SCAFFOLDING_SPAWNS = "mc-150488";
	public static final String CHORUS_FLOWER_SPAWNS = "mc-160610";
	public static final String ONLY_AIR_PASSES_ENCHANT_POWER = "mc-2474";
	public static final String FREE_FIRE_CHARGE_CREEPERS = "mc-257875";
	public static final String BABY_ZOMBIES_DONT_BURN = "mc-3115";
	public static final String NO_RIVER_DROWNED = "mc-136327";
	public static final String GLOWING_BLOCK_SPAWNS = "mc-148610";
	public static final String ANY_FURNACE_MINECART_FUEL = "mc-163375";
	public static final String ADULT_LIGHTNING_PIGMEN = "mc-82235";
	public static final String ANYTHING_BREAKS_TURTLE_EGGS = "mc-134162";
	public static final String LLAMAS_EAT_HAY_IN_LOVE = "mc-119607";
	public static final String WITHER_BREAKS_STRUCTURE_BLOCKS = "mc-106747";
	public static final String RIDING_PETS_TELEPORT = "mc-95367";
	public static final String LADDERS_ANY_BLOCK = "mc-117331";
	public static final String WITHER_BREAKS_PISTON_HEADS = "mc-113429";

	static final Map<String, String> DESCRIPTIONS = new LinkedHashMap<>();

	static {
		DESCRIPTIONS.put(DRAGON_EGG_EVERY_KILL, "Every ender dragon kill leaves a dragon egg, not just the first, as before 15w31c.");
		DESCRIPTIONS.put(DRAGON_BREAKS_PORTALS, "The ender dragon can destroy End portal and End gateway blocks, as before 15w33a.");
		DESCRIPTIONS.put(CACTUS_UNDERWATER, "Cactus can survive with water above it, as before 15w49a.");
		DESCRIPTIONS.put(SILVERFISH_ENTER_BLOCKS, "Silverfish hide in blocks even with mobGriefing off, as before 15w51b.");
		DESCRIPTIONS.put(CREATIVE_NO_EXPLOSION_PUSH, "Explosions don't push players in Creative, as before 16w02a.");
		DESCRIPTIONS.put(BOAT_UNDEAD_DONT_BURN, "Zombies, skeletons and other undead don't burn in sunlight while riding a boat, as before 16w04a.");
		DESCRIPTIONS.put(MAGMA_SPAWNS, "All hostile mobs can spawn on magma blocks, as before 1.10-pre2.");
		DESCRIPTIONS.put(EXPLODED_ORES_NO_XP, "Ores and spawners blown up by a player's explosion drop no XP, as before 22w17a (1.19).");
		DESCRIPTIONS.put(WITHER_TAKES_EFFECTS, "The wither can be given potion effects, as before 1.17.1.");
		DESCRIPTIONS.put(ARROWS_LIGHT_WET_CAMPFIRES, "Flaming arrows can light waterlogged campfires, as before 1.14.2.");
		DESCRIPTIONS.put(ENDERMEN_PLACE_ON_BEDROCK, "Endermen can put their held block down on bedrock, as before 1.16.2-pre1.");
		DESCRIPTIONS.put(MINECARTS_SURVIVE_LAVA, "Minecarts don't burn up in lava, as before 20w27a (1.16).");
		DESCRIPTIONS.put(FURNACE_BREAK_NO_XP, "Breaking a furnace gives no XP for what it smelted, as before 20w17a (1.16).");
		DESCRIPTIONS.put(SHEARED_GOLEM_NO_PUMPKIN, "Shearing a snow golem doesn't drop its pumpkin, as before 20w07a (1.16).");
		DESCRIPTIONS.put(UNLIMITED_FISHING_LINE, "Fishing line never snaps however far away the bobber gets, as before 16w44a (1.11).");
		DESCRIPTIONS.put(LIGHTNING_BREAKS_ARMOR_STANDS, "Lightning sets armor stands on fire and damages them, as before 15w49a (1.9).");
		DESCRIPTIONS.put(INVULNERABLE_BOATS_BREAK, "Boats and minecarts marked Invulnerable can still be broken, as before 1.9.2.");
		DESCRIPTIONS.put(ENDERMEN_TAKE_THROUGH_WALLS, "Endermen can pick up blocks through walls, as before 15w49a (1.9).");
		DESCRIPTIONS.put(END_NETHER_PORTALS, "Nether portals can be lit in the End, as before 15w45a (1.9).");
		DESCRIPTIONS.put(SKELETON_TRAPS_IGNORE_RULE, "Lightning can spawn skeleton horse traps even with mob spawning off, as before 16w32a (1.11).");
		DESCRIPTIONS.put(WOLVES_ATTACK_TAMED_CATS, "Tamed wolves attack tamed cats, as before 17w15a (1.12).");
		DESCRIPTIONS.put(FARMLAND_SAPLING_BONEMEAL, "Bone meal doesn't grow saplings planted on farmland, as before 1.7.2.");
		DESCRIPTIONS.put(ADULTS_FOLLOW_PARENTS, "Baby animals keep following their parent after they grow up, as before 14w17a (1.8).");
		DESCRIPTIONS.put(ENDERMAN_PLACE_ANYWHERE, "Endermen can put blocks down where they couldn't normally stay, like cactus next to other blocks, as before 1.8-pre1.");
		DESCRIPTIONS.put(PORTAL_PIGMEN_IGNORE_RULE, "Nether portals keep spawning zombified piglins even with monster spawning off, as before 13w37a (1.7).");
		DESCRIPTIONS.put(BABY_ZOMBIES_NO_LOOT, "Baby zombies drop no loot or XP, as before 1.7.2.");
		DESCRIPTIONS.put(SWORDLESS_LIGHTNING_PIGMEN, "Pigs struck by lightning turn into zombified piglins with no gold sword, as before 1.7.2.");
		DESCRIPTIONS.put(LEASH_ANGRY_WOLVES, "Angry wolves can be put on a lead, as before 14w31a (1.8).");
		DESCRIPTIONS.put(WHEAT_WHILE_IN_LOVE, "Feeding an animal that's already in love still uses up the food, as before 13w04a (1.5).");
		DESCRIPTIONS.put(PETS_DESPAWN, "Tamed wolves can despawn when you're far away, as before 13w17a (1.6).");
		DESCRIPTIONS.put(DRAGON_SWORD_DURABILITY, "Weapons don't lose durability when hitting the ender dragon, as before 13w09c (1.5).");
		DESCRIPTIONS.put(CREATIVE_VEHICLE_DROPS, "Boats and minecarts broken in Creative drop as items, as before 13w04a (1.5).");
		DESCRIPTIONS.put(PORTALS_CLEAR_EFFECTS, "Going to another dimension removes your potion effects, as before 14w04a (1.8).");
		DESCRIPTIONS.put(VILLAGE_GOLEMS_DESPAWN, "Iron golems that weren't built by a player can despawn, as before 1.8.");
		DESCRIPTIONS.put(FLOATING_REDSTONE, "Redstone dust, repeaters and comparators stay put when the block under them changes shape, like a trapdoor opening, and only pop off on a real block update, as before 23w35a (1.20.2).");
		DESCRIPTIONS.put(WOLVES_ATTACK_HORSES, "Tame wolves attack tamed horses, as before 1.6.2.");
		DESCRIPTIONS.put(BREEDING_XP_IGNORES_LOOT_RULE, "Breeding gives XP even with doMobLoot off, as before 13w37a (1.7).");
		DESCRIPTIONS.put(ENCHANT_SEED_RESETS_ON_DEATH, "Your enchanting table offers reroll when you die, as before 1.8.1.");
		DESCRIPTIONS.put(DEAD_CREEPERS_EXPLODE, "A creeper that was about to blow can still explode while dying, as before 12w06a (1.2).");
		DESCRIPTIONS.put(NO_TNT_FROM_ABOVE_ARROWS, "Flaming arrows don't light TNT when they hit its top, as before 1.4.4.");
		DESCRIPTIONS.put(LOW_WALLS, "Walls are only one block high for collision, so you can jump over them, as before 1.4.4.");
		DESCRIPTIONS.put(SKELETONS_ALWAYS_LOOT, "Every skeleton picks up items, as before 1.4.6.");
		DESCRIPTIONS.put(FIRE_DOESNT_PANIC, "Burning animals don't run around in panic, as before 12w49a (1.4.6).");
		DESCRIPTIONS.put(ANVIL_ANY_ENCHANT, "Anvils put any enchantment from a book on any item, as before 12w50a (1.4.6).");
		DESCRIPTIONS.put(NO_MINECART_PORTALS, "Minecarts can't go through Nether portals, as before 12w50a (1.4.6).");
		DESCRIPTIONS.put(BOATS_FACE_ONE_WAY, "Placed boats always face the same way, as before 12w49a (1.4.6).");
		DESCRIPTIONS.put(CREATIVE_DROWNING, "Creative players can drown, as before 12w49a (1.4.6).");
		DESCRIPTIONS.put(UPDATE_SUPPRESSION, "Update suppression works: block updates run instantly and can overflow, and a player action that overflows is cut off halfway instead of kicking you, as before 22w11a (1.19). A suppressor set off by a tick still crashes the world, as it did then.");
		DESCRIPTIONS.put(SUPPRESSION_BLOCK_PLACEMENT, "Placing blocks in odd places by cutting off updates works, as before 22w11a (1.19). Turns on update suppression.");
		DESCRIPTIONS.put(ITEM_SHADOWING, "Item shadowing works: suppressing the update while swapping an item out of a container leaves the same item in two places, as in 1.17. Turns on update suppression.");
		DESCRIPTIONS.put(MOB_ITEM_SHADOWING, "Shadow items in mob inventories work, as before 22w44a (1.19.3). Turns on update suppression.");
		DESCRIPTIONS.put(GOLEMS_ON_GLASS_AND_LEAVES, "Village iron golems can spawn on leaves, glass and sea lanterns, as before 1.19-pre1.");
		DESCRIPTIONS.put(ZERO_TICK_FARMS, "Zero-tick farms work: a scheduled tick also grows sugar cane, cactus, bamboo and chorus flowers, as before 20w12a (1.16).");
		DESCRIPTIONS.put(XP_IGNORES_MOB_LOOT_RULE, "Mobs still drop XP with doMobLoot off, as before 13w05a (1.5).");
		DESCRIPTIONS.put(UNBREAKABLE_STEERING_STICKS, "Carrots and warped fungus on a stick never break, as before 20w06a (1.16).");
		DESCRIPTIONS.put(SLEEP_ALWAYS_RESETS_WEATHER, "Sleeping resets the rain timer even when it isn't raining, as before 21w44a (1.18).");
		DESCRIPTIONS.put(TNT_LIGHTING_FREE, "Lighting TNT doesn't use up flint and steel durability, as before 13w25a (1.6).");
		DESCRIPTIONS.put(FIRE_CHARGES_DONT_LIGHT_TNT, "Clicking TNT with a fire charge doesn't light it directly, as before 14w31a (1.8).");
		DESCRIPTIONS.put(FIREBALL_FIRE_IGNORES_GRIEFING, "Blaze fireballs start fires even with mobGriefing off, as before 14w31a (1.8).");
		DESCRIPTIONS.put(TURTLE_EGGS_ONLY_ON_SAND, "Turtle eggs only hatch on regular sand, not red sand, as before 1.16.");
		DESCRIPTIONS.put(MOBS_TRAMPLE_DESPITE_GRIEFING, "Mobs trample farmland even with mobGriefing off, as in the 12w49a snapshot (1.4.6).");
		DESCRIPTIONS.put(MILK_BABY_COWS, "Baby cows can be milked, as before 1.8.");
		DESCRIPTIONS.put(GRASS_LIVES_UNDERWATER, "Grass and mycelium don't turn to dirt underwater, as before 20w12a (1.16).");
		DESCRIPTIONS.put(JUMP_BOOST_NO_FALL_HELP, "Jump Boost doesn't reduce fall damage, as before 14w32a (1.8).");
		DESCRIPTIONS.put(TOTEM_NOT_USED_UP, "A Totem of Undying isn't used up when it saves you, as in the 16w39 snapshots (1.11).");
		DESCRIPTIONS.put(PASSIVE_SPAWN_EGGS_KEPT, "Spawn eggs for passive mobs aren't used up, as in the 12w49a snapshot (1.4.6).");
		DESCRIPTIONS.put(WATER_DOESNT_PUSH_TNT_CARTS, "Flowing water doesn't push minecarts or lit TNT, as before 14w29a (1.8).");
		DESCRIPTIONS.put(PUSHABLE_OBSIDIAN, "Pistons can push obsidian, as in 15w37a and earlier 1.9 snapshots.");
		DESCRIPTIONS.put(PUSHABLE_REINFORCED_DEEPSLATE, "Pistons can push reinforced deepslate, as in the 22w13a snapshot.");
		DESCRIPTIONS.put(PISTONS_IGNORE_BORDER, "Pistons can push blocks past the world border, as before 1.8.7.");
		DESCRIPTIONS.put(FLAME_ARROWS_DONT_LIGHT_TNT_CARTS, "Flaming arrows don't set off TNT minecarts, as before 14w26a (1.8).");
		DESCRIPTIONS.put(TALL_PLANT_DOUBLE_DROP, "Tall plants drop twice when the block under them breaks, as before 14w30a (1.8).");
		DESCRIPTIONS.put(TALL_FLOWER_DOUBLE_DROP, "Tall flowers drop twice when the block under them breaks, as before 1.8.1.");
		DESCRIPTIONS.put(DOUBLE_PLANT_DOUBLE_DROP, "Double plants drop twice when they pop off, as before 17w47b (1.13).");
		DESCRIPTIONS.put(TALL_GRASS_DOUBLE_DROP, "Tall grass and large ferns drop twice when they pop off, as before 18w44b (1.14).");
		DESCRIPTIONS.put(MINECART_UNDEAD_DONT_BURN, "Undead riding minecarts don't burn in daylight, as before 20w45a (1.17).");
		DESCRIPTIONS.put(SCAFFOLDING_SPAWNS, "Mobs can spawn on scaffolding, as before 22w42a (1.19.3).");
		DESCRIPTIONS.put(CHORUS_FLOWER_SPAWNS, "Mobs can spawn on chorus flowers, as before 22w42a (1.19.3).");
		DESCRIPTIONS.put(ONLY_AIR_PASSES_ENCHANT_POWER, "Any block between a bookshelf and an enchanting table, even a torch or carpet, blocks it, as before 23w14a (1.20).");
		DESCRIPTIONS.put(FREE_FIRE_CHARGE_CREEPERS, "Lighting a creeper with a fire charge doesn't use it up, as before 23w03a (1.19.4).");
		DESCRIPTIONS.put(BABY_ZOMBIES_DONT_BURN, "Baby zombies don't burn in daylight, as before 18w10d (1.13).");
		DESCRIPTIONS.put(NO_RIVER_DROWNED, "Drowned never spawn naturally in rivers, as before 19w12b (1.14).");
		DESCRIPTIONS.put(GLOWING_BLOCK_SPAWNS, "Hostile mobs spawn on glowstone and sea lanterns, as before 1.14.3-pre1.");
		DESCRIPTIONS.put(ANY_FURNACE_MINECART_FUEL, "Furnace minecarts take any item as fuel, as before 19w46a (1.15).");
		DESCRIPTIONS.put(ADULT_LIGHTNING_PIGMEN, "Baby pigs struck by lightning become adult zombified piglins, as before 20w06a (1.16).");
		DESCRIPTIONS.put(ANYTHING_BREAKS_TURTLE_EGGS, "Items, minecarts and XP orbs break turtle eggs, as before 20w06a (1.16).");
		DESCRIPTIONS.put(LLAMAS_EAT_HAY_IN_LOVE, "Llamas eat hay bales even when already in love mode, as before 18w32a (1.13.1).");
		DESCRIPTIONS.put(WITHER_BREAKS_STRUCTURE_BLOCKS, "The wither can break structure blocks and structure voids, as before 16w38a.");
		DESCRIPTIONS.put(RIDING_PETS_TELEPORT, "Tamed pets riding a minecart or boat still teleport to you, as before 1.12-pre1.");
		DESCRIPTIONS.put(LADDERS_ANY_BLOCK, "Ladders and tripwire hooks can be placed on any block, as before 1.12-pre3.");
		DESCRIPTIONS.put(WITHER_BREAKS_PISTON_HEADS, "The wither can break piston heads and End gateways, as before 1.12-pre3.");
		DESCRIPTIONS.put(GOLEMS_KEEP_BODY, "Building an iron golem, snow golem or wither only uses up the pumpkin or skulls, so the body blocks stay, as before 13w01b.");
		DESCRIPTIONS.put(HOPPERS_ANY_SLOT, "Hoppers can put any item into any slot of a container, as before 13w01b.");
		DESCRIPTIONS.put(HUGE_MUSHROOMS_ALWAYS, "Bone meal always grows a mushroom into a huge mushroom, as before 13w05a.");
		DESCRIPTIONS.put(DRAGON_IGNORES_GRIEFING, "The ender dragon breaks blocks even with mobGriefing off, as before 1.5.1.");
		DESCRIPTIONS.put(SILVERFISH_IGNORE_GRIEFING, "Silverfish break and hide in blocks even with mobGriefing off, as before 13w17a.");
		DESCRIPTIONS.put(SUGAR_CANE_NO_WATER, "Sugar cane can be planted and stay without water next to it, as before 13w37a.");
		DESCRIPTIONS.put(ARROWS_NEVER_DESPAWN, "Arrows you can't pick up, like Infinity and skeleton arrows, never despawn, as before 13w42a.");
		DESCRIPTIONS.put(ITEMS_TRAMPLE_FARMLAND, "Dropped items falling on farmland can trample it, as before 14w02c.");
		DESCRIPTIONS.put(TWO_SILVERFISH, "Breaking an infested block releases two silverfish, as before 14w04a.");
		DESCRIPTIONS.put(SPAWNERS_IGNORE_LIGHT, "Monsters from spawners ignore light level, as before 14w28b.");
		DESCRIPTIONS.put(CHESTS_EAT_ITEMS, "Opening a chest in Survival uses up one of the item in your hand, as before Alpha 1.2.6.");
		DESCRIPTIONS.put(LADDERS_ANY_PART, "You can climb a ladder or vine touching your head, not just your feet, as before Beta 1.5.");
		DESCRIPTIONS.put(CONTAINERS_KEEP_ITEMS, "Broken furnaces, smokers, blast furnaces, dispensers and droppers don't drop what's inside them, as before Beta 1.6.");
		DESCRIPTIONS.put(SILK_TOUCH_SPAWNERS, "Mining a spawner with Silk Touch drops the spawner, as in Beta 1.9 Prerelease 4.");
		DESCRIPTIONS.put(ZOMBIES_BREAK_IRON_DOORS, "Zombies can break down iron doors, as in the 1.2 snapshots.");
		DESCRIPTIONS.put(WITHER_SPAWN_GRIEFS, "The wither's spawn explosion breaks blocks even with mobGriefing off, as before 12w40a.");
		DESCRIPTIONS.put(ANVIL_RESET_ON_FALL, "A damaged anvil that falls lands as a brand-new anvil, as before 12w41a.");
		DESCRIPTIONS.put(FALLING_ANVILS_REPAIR, "Same old falling-anvil repair as above, as before 12w41b.");
		DESCRIPTIONS.put(ANY_ITEM_ARMOR, "Any item can go in your armor slots, as before 1.4.2.");
		DESCRIPTIONS.put(EXPLODED_TNT_DROPS, "TNT caught in an explosion drops as an item instead of being lit, as before 1.4.3.");
		DESCRIPTIONS.put(WITHER_BREAKS_PORTALS, "The wither can break End portal frames and End portals, as before 1.4.3.");
		DESCRIPTIONS.put(TNT_VANISHES, "Breaking TNT in Survival makes it vanish with no drop, as in Classic before 0.30.");
		DESCRIPTIONS.put(INFINITE_REACH, "Players can reach blocks and mobs up to 64 blocks away, as in early Indev.");
		DESCRIPTIONS.put(BRIGHT_SPAWNS, "Hostile mobs can spawn in bright light, as in early Infdev.");
		DESCRIPTIONS.put(NETHER_MOBS_BURN, "Zombified piglins and ghasts take fire and lava damage, as before Alpha 1.2.2.");
		DESCRIPTIONS.put(FAST_RIDING, "Ridden pigs and minecarts with a player go twice as fast, as before Alpha 1.2.3_05.");
		DESCRIPTIONS.put(COW_MOOSHROOM_BREEDING, "Cows and mooshrooms can breed with each other, as in the 1.2 snapshots.");
		DESCRIPTIONS.put(NO_EXPLOSION_KNOCKBACK, "Explosions don't push players back, as before 1.3.");
		DESCRIPTIONS.put(SAFE_FOUR_BLOCK_FALLS, "Players take no damage from 4-block falls, as before 1.3.2.");
		DESCRIPTIONS.put(ZOMBIES_DONT_BURN, "Zombies don't burn in sunlight, as in the early 1.4 snapshots.");
		DESCRIPTIONS.put(HONEY_SPAWNS, "Mobs can spawn on top of honey blocks again, as they could before 26.4.");
		DESCRIPTIONS.put(MOVING_BLOCK_SPAWNS, "Mobs can spawn on blocks that pistons are moving, as they could before 26.1.");
		DESCRIPTIONS.put(TURTLE_EGGS_ANYWHERE, "Turtle eggs hatch in the Nether and the End too, as they did before 26.1.");
		DESCRIPTIONS.put(WIDER_PORTAL_SEARCH, "Nether portals look for an existing portal one block further out, as they did before 1.21.5.");
		DESCRIPTIONS.put(PIGLIN_PLAYER_LOOT, "Angry zombified piglins drop XP and player-kill loot however they die, which gold farms relied on before 1.21.5.");
		DESCRIPTIONS.put(SHIELDS_IGNORE_TNT, "Shields don't block TNT explosions, as before 1.20.");
		DESCRIPTIONS.put(SHIELDS_IGNORE_OTHER_EXPLOSIONS, "Shields don't block end crystal, bed, respawn anchor or ghast fireball explosions, as before 1.19.3.");
	}

	private Toggles() {
	}

	/** Update suppression is on if it, or anything that relies on it, is switched to its old behavior. */
	public static boolean suppressionOn() {
		return WorldToggles.isOld(UPDATE_SUPPRESSION) || WorldToggles.isOld(SUPPRESSION_BLOCK_PLACEMENT)
			|| WorldToggles.isOld(ITEM_SHADOWING) || WorldToggles.isOld(MOB_ITEM_SHADOWING);
	}
}

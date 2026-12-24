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

	static final Map<String, String> DESCRIPTIONS = new LinkedHashMap<>();

	static {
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
}

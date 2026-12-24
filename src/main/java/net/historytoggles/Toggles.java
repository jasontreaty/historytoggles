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

	static final Map<String, String> DESCRIPTIONS = new LinkedHashMap<>();

	static {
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

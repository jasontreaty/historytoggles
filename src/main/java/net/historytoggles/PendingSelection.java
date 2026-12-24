package net.historytoggles;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Holds what the player picked on the world creation screen until the new world's server starts.
 * Only armed when the Create button is pressed, so opening an old world never picks it up.
 */
public final class PendingSelection {
	private static Set<String> selection = null;
	private static boolean armed = false;

	private PendingSelection() {
	}

	public static synchronized Set<String> current() {
		if (selection == null) {
			selection = new LinkedHashSet<>(ToggleRegistry.presetIds());
		}
		return selection;
	}

	public static synchronized void reset() {
		selection = new LinkedHashSet<>(ToggleRegistry.presetIds());
		armed = false;
	}

	public static synchronized void set(Set<String> ids) {
		selection = new LinkedHashSet<>(ids);
	}

	public static synchronized void arm() {
		current();
		armed = true;
	}

	static synchronized Set<String> take() {
		if (!armed) {
			return null;
		}
		armed = false;
		Set<String> result = new LinkedHashSet<>(selection);
		selection = null;
		return result;
	}
}

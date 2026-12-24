package net.historytoggles;

/** One historical change, loaded from toggles.json (built from the bug sheet). */
public record Toggle(String id, String name, String category, String patchedIn, String update, String bugs, boolean technical, String description, boolean implemented) {
	/** Whether this toggle is part of the default preset. */
	public boolean inPreset() {
		return implemented && technical;
	}
}

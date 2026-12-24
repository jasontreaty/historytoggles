package net.historytoggles;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Every change from the bug sheet, in release order. */
public final class ToggleRegistry {
	private static final Map<String, Toggle> TOGGLES = new LinkedHashMap<>();

	private ToggleRegistry() {
	}

	static void load() {
		try (InputStream in = ToggleRegistry.class.getResourceAsStream("/historytoggles/toggles.json")) {
			if (in == null) {
				throw new IllegalStateException("toggles.json missing from the mod jar");
			}
			JsonArray array = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonArray();
			for (JsonElement element : array) {
				JsonObject o = element.getAsJsonObject();
				String id = o.get("id").getAsString();
				String name = o.get("name").getAsString();
				String patchedIn = o.get("patchedIn").getAsString();
				String custom = Toggles.DESCRIPTIONS.get(id);
				String description = custom != null ? custom : defaultDescription(name, patchedIn);
				TOGGLES.put(id, new Toggle(id, name, o.get("category").getAsString(), patchedIn, o.get("bugs").getAsString(),
					o.get("technical").getAsBoolean(), description, Toggles.DESCRIPTIONS.containsKey(id)));
			}
		} catch (Exception e) {
			throw new RuntimeException("History Toggles could not read its toggle list", e);
		}
		HistoryToggles.LOGGER.info("Loaded {} historical changes, {} of them playable", TOGGLES.size(),
			TOGGLES.values().stream().filter(Toggle::implemented).count());
	}

	private static String defaultDescription(String name, String patchedIn) {
		if (patchedIn.isBlank() || patchedIn.toLowerCase().contains("check")) {
			return name + ".";
		}
		return name + ". Fixed in " + patchedIn + ".";
	}

	public static List<Toggle> all() {
		return Collections.unmodifiableList(new ArrayList<>(TOGGLES.values()));
	}

	public static Toggle get(String id) {
		return TOGGLES.get(id);
	}

	public static Set<String> presetIds() {
		Set<String> ids = new LinkedHashSet<>();
		for (Toggle t : TOGGLES.values()) {
			if (t.inPreset()) {
				ids.add(t.id());
			}
		}
		return ids;
	}
}

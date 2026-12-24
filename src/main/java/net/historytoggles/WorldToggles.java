package net.historytoggles;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.LevelResource;

/**
 * Which fixes are on in the world that is running now. A toggle that is on applies that update's fix,
 * as in the current game. A toggle that is off brings back the behavior from before the fix.
 * Saved as historytoggles.json in the world folder.
 */
public final class WorldToggles {
	private static final String FILE_NAME = "historytoggles.json";
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	/** Playable changes whose fix is off in this world, so the old behavior is back. */
	private static volatile Set<String> oldBehavior = Collections.emptySet();

	private WorldToggles() {
	}

	/** True when this change's fix is turned off, so the mod should bring back the old behavior. */
	public static boolean isOld(String id) {
		return oldBehavior.contains(id);
	}

	static void onServerStarting(MinecraftServer server) {
		Path file = server.getWorldPath(LevelResource.ROOT).resolve(FILE_NAME);
		Set<String> fixesOff;
		if (Files.exists(file)) {
			fixesOff = read(file);
		} else {
			Set<String> pending = PendingSelection.take();
			fixesOff = new LinkedHashSet<>();
			for (Toggle t : ToggleRegistry.all()) {
				boolean on = pending != null ? pending.contains(t.id()) : t.inPreset();
				if (t.implemented() && !on) {
					fixesOff.add(t.id());
				}
			}
		}
		// Stored as the fixes that are off, so changes added in later versions of the mod start with their fix on.
		write(file, fixesOff);
		oldBehavior = Collections.unmodifiableSet(fixesOff);
		HistoryToggles.LOGGER.info("History Toggles: old behavior back in this world for {}", fixesOff);
	}

	static void onServerStopped() {
		oldBehavior = Collections.emptySet();
	}

	private static Set<String> read(Path file) {
		Set<String> ids = new HashSet<>();
		try {
			JsonObject root = JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8)).getAsJsonObject();
			// 0.1.0 and 0.2.0 saved the old behaviors that were back under "enabled", which is the same list.
			String key = root.has("fixesOff") ? "fixesOff" : "enabled";
			if (root.has(key)) {
				for (JsonElement e : root.getAsJsonArray(key)) {
					ids.add(e.getAsString());
				}
			}
		} catch (Exception e) {
			HistoryToggles.LOGGER.error("Could not read {}, so every fix stays on", file, e);
		}
		return ids;
	}

	private static void write(Path file, Set<String> fixesOff) {
		JsonObject root = new JsonObject();
		root.addProperty("format", 2);
		JsonArray array = new JsonArray();
		fixesOff.stream().sorted().forEach(array::add);
		root.add("fixesOff", array);
		try {
			Files.writeString(file, GSON.toJson(root), StandardCharsets.UTF_8);
		} catch (IOException e) {
			HistoryToggles.LOGGER.error("Could not save {}", file, e);
		}
	}
}

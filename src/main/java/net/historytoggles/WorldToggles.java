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
import java.util.Set;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.LevelResource;

/** The toggles that are on in the world that is running now. Saved as historytoggles.json in the world folder. */
public final class WorldToggles {
	private static final String FILE_NAME = "historytoggles.json";
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static volatile Set<String> enabled = Collections.emptySet();

	private WorldToggles() {
	}

	public static boolean isOn(String id) {
		return enabled.contains(id);
	}

	static void onServerStarting(MinecraftServer server) {
		Path file = server.getWorldPath(LevelResource.ROOT).resolve(FILE_NAME);
		Set<String> ids;
		if (Files.exists(file)) {
			ids = read(file);
		} else {
			Set<String> pending = PendingSelection.take();
			ids = pending != null ? pending : ToggleRegistry.presetIds();
			write(file, ids);
		}
		enabled = Collections.unmodifiableSet(ids);
		HistoryToggles.LOGGER.info("History Toggles on in this world: {}", ids);
	}

	static void onServerStopped() {
		enabled = Collections.emptySet();
	}

	private static Set<String> read(Path file) {
		Set<String> ids = new HashSet<>();
		try {
			JsonObject root = JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8)).getAsJsonObject();
			for (JsonElement e : root.getAsJsonArray("enabled")) {
				ids.add(e.getAsString());
			}
		} catch (Exception e) {
			HistoryToggles.LOGGER.error("Could not read {}, so no history toggles are on", file, e);
		}
		return ids;
	}

	private static void write(Path file, Set<String> ids) {
		JsonObject root = new JsonObject();
		JsonArray array = new JsonArray();
		ids.stream().sorted().forEach(array::add);
		root.add("enabled", array);
		try {
			Files.writeString(file, GSON.toJson(root), StandardCharsets.UTF_8);
		} catch (IOException e) {
			HistoryToggles.LOGGER.error("Could not save {}", file, e);
		}
	}
}

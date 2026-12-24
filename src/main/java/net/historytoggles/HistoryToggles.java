package net.historytoggles;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HistoryToggles implements ModInitializer {
	public static final String MOD_ID = "historytoggles";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ToggleRegistry.load();
		ServerLifecycleEvents.SERVER_STARTING.register(WorldToggles::onServerStarting);
		ServerLifecycleEvents.SERVER_STOPPED.register(server -> WorldToggles.onServerStopped());
	}
}

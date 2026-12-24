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
		EarlyToggleEvents.register();
		if (Boolean.getBoolean("historytoggles.audit")) {
			// Dev check: load every mixin target now so a broken injection fails at startup.
			ServerLifecycleEvents.SERVER_STARTED.register(server -> org.spongepowered.asm.mixin.MixinEnvironment.getCurrentEnvironment().audit());
		}
		ServerLifecycleEvents.SERVER_STARTING.register(WorldToggles::onServerStarting);
		ServerLifecycleEvents.SERVER_STOPPED.register(server -> WorldToggles.onServerStopped());
	}
}

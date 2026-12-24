package net.historytoggles;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.block.Blocks;

/** Toggles that hook Fabric events instead of mixins. */
final class EarlyToggleEvents {
	private static final Identifier REACH_ID = Identifier.fromNamespaceAndPath(HistoryToggles.MOD_ID, "infinite_reach");

	private EarlyToggleEvents() {
	}

	static void register() {
		// Classic: TNT broken in Survival just disappears.
		PlayerBlockBreakEvents.BEFORE.register((level, player, pos, state, blockEntity) -> {
			if (state.is(Blocks.TNT) && !player.isCreative() && WorldToggles.isOld(Toggles.TNT_VANISHES)) {
				level.removeBlock(pos, false);
				return false;
			}
			return true;
		});
		// Indev: reach as far as the interaction attributes allow (64 blocks). The client reads the same attributes.
		ServerTickEvents.END_SERVER_TICK.register(EarlyToggleEvents::updateReach);
	}

	private static void updateReach(MinecraftServer server) {
		if (server.getTickCount() % 20 != 0) {
			return;
		}
		boolean on = WorldToggles.isOld(Toggles.INFINITE_REACH);
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			apply(player.getAttribute(Attributes.BLOCK_INTERACTION_RANGE), on);
			apply(player.getAttribute(Attributes.ENTITY_INTERACTION_RANGE), on);
		}
	}

	private static void apply(AttributeInstance attribute, boolean on) {
		if (attribute == null) {
			return;
		}
		if (on && !attribute.hasModifier(REACH_ID)) {
			attribute.addOrUpdateTransientModifier(new AttributeModifier(REACH_ID, 64.0, AttributeModifier.Operation.ADD_VALUE));
		} else if (!on && attribute.hasModifier(REACH_ID)) {
			attribute.removeModifier(REACH_ID);
		}
	}
}

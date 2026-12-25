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
		// Before 12w50a an anvil applied any enchanted book to any item.
		net.fabricmc.fabric.api.item.v1.EnchantmentEvents.ALLOW_ENCHANTING.register((enchantment, target, context) ->
			context == net.fabricmc.fabric.api.item.v1.EnchantingContext.ACCEPTABLE && WorldToggles.isOld(Toggles.ANVIL_ANY_ENCHANT)
				? net.fabricmc.fabric.api.util.TriState.TRUE
				: net.fabricmc.fabric.api.util.TriState.DEFAULT);

		// Classic: TNT broken in Survival just disappears.
		PlayerBlockBreakEvents.BEFORE.register((level, player, pos, state, blockEntity) -> {
			if (state.is(Blocks.TNT) && !player.isCreative() && WorldToggles.isOld(Toggles.TNT_VANISHES)) {
				level.removeBlock(pos, false);
				return false;
			}
			return true;
		});
		// Alpha: opening a chest used up the held item.
		net.fabricmc.fabric.api.event.player.UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
			if (!level.isClientSide() && !player.isCreative() && WorldToggles.isOld(Toggles.CHESTS_EAT_ITEMS)
				&& level.getBlockState(hit.getBlockPos()).getBlock() instanceof net.minecraft.world.level.block.ChestBlock) {
				player.getItemInHand(hand).shrink(1);
			}
			return net.minecraft.world.InteractionResult.PASS;
		});
		// Beta 1.9 Prerelease 4: Silk Touch picked up spawners.
		PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, blockEntity) -> {
			if (state.is(Blocks.SPAWNER) && !player.isCreative() && WorldToggles.isOld(Toggles.SILK_TOUCH_SPAWNERS)) {
				var silk = level.registryAccess().lookupOrThrow(net.minecraft.core.registries.Registries.ENCHANTMENT)
					.getOrThrow(net.minecraft.world.item.enchantment.Enchantments.SILK_TOUCH);
				if (net.minecraft.world.item.enchantment.EnchantmentHelper.getItemEnchantmentLevel(silk, player.getMainHandItem()) > 0) {
					net.minecraft.world.level.block.Block.popResource(level, pos, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.SPAWNER));
				}
			}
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

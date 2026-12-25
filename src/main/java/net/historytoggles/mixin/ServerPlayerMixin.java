package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin {
	@Inject(method = "restoreFrom", at = @At("TAIL"))
	private void historytoggles$newSeed(ServerPlayer oldPlayer, boolean restoreAll, CallbackInfo ci) {
		if (!restoreAll && WorldToggles.isOld(Toggles.ENCHANT_SEED_RESETS_ON_DEATH)) {
			// A zero-cost enchant only picks a new seed.
			((ServerPlayer) (Object) this).onEnchantmentPerformed(ItemStack.EMPTY, 0);
		}
	}

	@Inject(method = "triggerDimensionChangeTriggers", at = @At("HEAD"))
	private void historytoggles$clearEffects(net.minecraft.server.level.ServerLevel oldLevel, CallbackInfo ci) {
		if (WorldToggles.isOld(Toggles.PORTALS_CLEAR_EFFECTS)) {
			((ServerPlayer) (Object) this).removeAllEffects();
		}
	}
}

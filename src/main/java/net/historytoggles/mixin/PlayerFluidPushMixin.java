package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerFluidPushMixin {
	@Inject(method = "isPushedByFluid", at = @At("HEAD"), cancellable = true)
	private void historytoggles$pushFlying(CallbackInfoReturnable<Boolean> cir) {
		if (WorldToggles.isOld(Toggles.WATER_PUSHES_FLYING_PLAYERS)) {
			cir.setReturnValue(true);
		}
	}
}

package net.historytoggles.client.mixin;

import net.historytoggles.PendingSelection;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CreateWorldScreen.class)
public abstract class CreateWorldScreenMixin {
	/** Every fresh world creation screen starts from the preset. */
	@Inject(method = "<init>", at = @At("TAIL"))
	private void historytoggles$startFromPreset(CallbackInfo ci) {
		PendingSelection.reset();
	}

	/** Only a world made with the Create button picks up the selection. */
	@Inject(method = "createNewWorld", at = @At("HEAD"))
	private void historytoggles$arm(CallbackInfoReturnable<Boolean> cir) {
		PendingSelection.arm();
	}
}

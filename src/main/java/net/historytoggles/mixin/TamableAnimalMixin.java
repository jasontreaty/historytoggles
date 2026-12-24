package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.TamableAnimal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TamableAnimal.class)
public abstract class TamableAnimalMixin {
	/** Riding a vehicle used not to stop a pet from teleporting to its owner. */
	@Inject(method = "unableToMoveToOwner", at = @At("RETURN"), cancellable = true)
	private void historytoggles$ridingPetsTeleport(CallbackInfoReturnable<Boolean> cir) {
		TamableAnimal self = (TamableAnimal) (Object) this;
		if (cir.getReturnValueZ() && self.isPassenger() && !self.isOrderedToSit() && !self.mayBeLeashed()
			&& !(self.getOwner() != null && self.getOwner().isSpectator()) && WorldToggles.isOld(Toggles.RIDING_PETS_TELEPORT)) {
			cir.setReturnValue(false);
		}
	}
}

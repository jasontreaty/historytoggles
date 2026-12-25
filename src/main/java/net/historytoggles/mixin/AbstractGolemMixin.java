package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.animal.golem.AbstractGolem;
import net.minecraft.world.entity.animal.golem.IronGolem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractGolem.class)
public abstract class AbstractGolemMixin {
	@Inject(method = "removeWhenFarAway", at = @At("HEAD"), cancellable = true)
	private void historytoggles$golemsDespawn(double distSqr, CallbackInfoReturnable<Boolean> cir) {
		if ((Object) this instanceof IronGolem golem && !golem.isPlayerCreated() && WorldToggles.isOld(Toggles.VILLAGE_GOLEMS_DESPAWN)) {
			cir.setReturnValue(true);
		}
	}
}

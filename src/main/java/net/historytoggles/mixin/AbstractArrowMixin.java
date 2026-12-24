package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractArrow.class)
public abstract class AbstractArrowMixin {
	@Inject(method = "tickDespawn", at = @At("HEAD"), cancellable = true)
	private void historytoggles$neverDespawn(CallbackInfo ci) {
		AbstractArrow self = (AbstractArrow) (Object) this;
		if (self.pickup != AbstractArrow.Pickup.ALLOWED && WorldToggles.isOld(Toggles.ARROWS_NEVER_DESPAWN)) {
			ci.cancel();
		}
	}
}

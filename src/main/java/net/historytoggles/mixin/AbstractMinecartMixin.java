package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractMinecart.class)
public abstract class AbstractMinecartMixin {
	@Inject(method = "getMaxSpeed", at = @At("RETURN"), cancellable = true)
	private void historytoggles$fastMinecart(ServerLevel level, CallbackInfoReturnable<Double> cir) {
		AbstractMinecart self = (AbstractMinecart) (Object) this;
		if (self.getFirstPassenger() instanceof Player && WorldToggles.isOld(Toggles.FAST_RIDING)) {
			cir.setReturnValue(cir.getReturnValueD() * 2.0);
		}
	}
}

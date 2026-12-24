package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Mob.class)
public abstract class MobMixin {
	@Inject(method = "isSunBurnTick", at = @At("HEAD"), cancellable = true)
	private void historytoggles$boatShade(CallbackInfoReturnable<Boolean> cir) {
		if (((Mob) (Object) this).getVehicle() instanceof AbstractBoat && WorldToggles.isOld(Toggles.BOAT_UNDEAD_DONT_BURN)) {
			cir.setReturnValue(false);
		} else if (((Mob) (Object) this).getVehicle() instanceof net.minecraft.world.entity.vehicle.minecart.AbstractMinecart
			&& WorldToggles.isOld(Toggles.MINECART_UNDEAD_DONT_BURN)) {
			cir.setReturnValue(false);
		}
	}
}

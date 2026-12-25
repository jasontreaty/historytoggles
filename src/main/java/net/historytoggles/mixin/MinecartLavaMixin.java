package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class MinecartLavaMixin {
	@Inject(method = {"lavaHurt", "lavaIgnite"}, at = @At("HEAD"), cancellable = true)
	private void historytoggles$cartsSurvive(CallbackInfo ci) {
		if ((Object) this instanceof AbstractMinecart && WorldToggles.isOld(Toggles.MINECARTS_SURVIVE_LAVA)) {
			ci.cancel();
		}
	}
}

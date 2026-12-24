package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.monster.zombie.Zombie;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Zombie.class)
public abstract class ZombieMixin {
	@Inject(method = "isSunSensitive", at = @At("HEAD"), cancellable = true)
	private void historytoggles$noSunburn(CallbackInfoReturnable<Boolean> cir) {
		if (WorldToggles.isOld(Toggles.ZOMBIES_DONT_BURN)
			|| (((net.minecraft.world.entity.monster.zombie.Zombie) (Object) this).isBaby() && WorldToggles.isOld(Toggles.BABY_ZOMBIES_DONT_BURN))) {
			cir.setReturnValue(false);
		}
	}
}

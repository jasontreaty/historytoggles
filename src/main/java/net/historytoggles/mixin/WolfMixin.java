package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.animal.wolf.Wolf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Wolf.class)
public abstract class WolfMixin {
	@Inject(method = "wantsToAttack", at = @At("RETURN"), cancellable = true)
	private void historytoggles$attackHorses(LivingEntity target, LivingEntity owner, CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValueZ() && target instanceof AbstractHorse horse && horse.isTamed() && WorldToggles.isOld(Toggles.WOLVES_ATTACK_HORSES)) {
			cir.setReturnValue(true);
		}
	}

	@Inject(method = "canBeLeashed", at = @At("HEAD"), cancellable = true)
	private void historytoggles$leashAngry(CallbackInfoReturnable<Boolean> cir) {
		if (WorldToggles.isOld(Toggles.LEASH_ANGRY_WOLVES)) {
			cir.setReturnValue(true);
		}
	}

	@Inject(method = "wantsToAttack", at = @At("RETURN"), cancellable = true)
	private void historytoggles$tamedCats(net.minecraft.world.entity.LivingEntity target, net.minecraft.world.entity.LivingEntity owner, CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValueZ() && target instanceof net.minecraft.world.entity.animal.feline.Cat && WorldToggles.isOld(Toggles.WOLVES_ATTACK_TAMED_CATS)) {
			cir.setReturnValue(true);
		}
	}
}

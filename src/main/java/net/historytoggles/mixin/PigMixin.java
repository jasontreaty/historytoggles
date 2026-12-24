package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Pig.class)
public abstract class PigMixin {
	@Inject(method = "getRiddenSpeed", at = @At("RETURN"), cancellable = true)
	private void historytoggles$fastPig(Player controller, CallbackInfoReturnable<Float> cir) {
		if (WorldToggles.isOld(Toggles.FAST_RIDING)) {
			cir.setReturnValue(cir.getReturnValueF() * 2.0F);
		}
	}

	@org.spongepowered.asm.mixin.injection.ModifyVariable(method = "thunderHit", at = @At("STORE"))
	private net.minecraft.world.entity.monster.zombie.ZombifiedPiglin historytoggles$adultPigman(net.minecraft.world.entity.monster.zombie.ZombifiedPiglin piglin) {
		if (piglin != null && WorldToggles.isOld(Toggles.ADULT_LIGHTNING_PIGMEN)) {
			piglin.setBaby(false);
		}
		return piglin;
	}
}

package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.animal.equine.Llama;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Llama.class)
public abstract class LlamaMixin {
	@Redirect(method = "handleEating", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/equine/Llama;canFallInLove()Z"))
	private boolean historytoggles$eatHayInLove(Llama llama) {
		return llama.canFallInLove() || WorldToggles.isOld(Toggles.LLAMAS_EAT_HAY_IN_LOVE);
	}
}

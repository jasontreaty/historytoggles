package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.level.block.MushroomBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MushroomBlock.class)
public abstract class MushroomBlockMixin {
	@Inject(method = "isBonemealSuccess", at = @At("HEAD"), cancellable = true)
	private void historytoggles$alwaysGrow(CallbackInfoReturnable<Boolean> cir) {
		if (WorldToggles.isOld(Toggles.HUGE_MUSHROOMS_ALWAYS)) {
			cir.setReturnValue(true);
		}
	}
}

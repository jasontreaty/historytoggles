package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.animal.cow.AbstractCow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AbstractCow.class)
public abstract class AbstractCowMixin {
	@Redirect(method = "mobInteract", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/cow/AbstractCow;isBaby()Z", ordinal = 0))
	private boolean historytoggles$milkBabies(AbstractCow cow) {
		return cow.isBaby() && !WorldToggles.isOld(Toggles.MILK_BABY_COWS);
	}
}

package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PanicGoal.class)
public abstract class PanicGoalMixin {
	@Shadow
	@Final
	protected PathfinderMob mob;

	@Inject(method = "shouldPanic", at = @At("HEAD"), cancellable = true)
	private void historytoggles$fireNoPanic(CallbackInfoReturnable<Boolean> cir) {
		DamageSource source = this.mob.getLastDamageSource();
		if (source != null && source.is(DamageTypeTags.IS_FIRE) && WorldToggles.isOld(Toggles.FIRE_DOESNT_PANIC)) {
			cir.setReturnValue(false);
		}
	}
}

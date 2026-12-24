package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityClimbMixin {
	@Inject(method = "onClimbable", at = @At("RETURN"), cancellable = true)
	private void historytoggles$climbWithHead(CallbackInfoReturnable<Boolean> cir) {
		LivingEntity self = (LivingEntity) (Object) this;
		if (!cir.getReturnValueZ() && !self.isSpectator() && self.getBbHeight() > 1.0F && WorldToggles.isOld(Toggles.LADDERS_ANY_PART)
			&& self.level().getBlockState(self.blockPosition().above()).is(BlockTags.CLIMBABLE)) {
			cir.setReturnValue(true);
		}
	}
}

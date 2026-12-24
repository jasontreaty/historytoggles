package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.level.block.SpreadingSnowyBlock;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(SpreadingSnowyBlock.class)
public abstract class SpreadingSnowyBlockMixin {
	@Redirect(method = "canStayAlive", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/material/FluidState;isFull()Z"))
	private static boolean historytoggles$liveUnderwater(FluidState fluid) {
		return fluid.isFull() && !WorldToggles.isOld(Toggles.GRASS_LIVES_UNDERWATER);
	}
}

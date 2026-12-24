package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TurtleEggBlock;
import net.minecraft.world.level.dimension.DimensionDefaults;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TurtleEggBlock.class)
public abstract class TurtleEggBlockMixin {
	/** In dimensions where eggs never hatch now, fall back to the normal Overworld chance. */
	@Inject(method = "shouldUpdateHatchLevel", at = @At("RETURN"), cancellable = true)
	private void historytoggles$hatchAnywhere(Level level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValueZ() && WorldToggles.isOld(Toggles.TURTLE_EGGS_ANYWHERE)
			&& level.environmentAttributes().getValue(net.minecraft.world.attribute.EnvironmentAttributes.TURTLE_EGG_HATCH_CHANCE, pos) <= 0.0F) {
			cir.setReturnValue(level.getRandom().nextFloat() < DimensionDefaults.TURTLE_EGG_HATCH_CHANCE);
		}
	}
}

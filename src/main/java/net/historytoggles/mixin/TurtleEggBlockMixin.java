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

	/** Before 1.16 anything landing on or walking over eggs could break them, not just living mobs. */
	@Inject(method = "canDestroyEgg", at = @At("HEAD"), cancellable = true)
	private void historytoggles$anythingBreaksEggs(net.minecraft.server.level.ServerLevel level, BlockPos pos, net.minecraft.world.entity.Entity entity, CallbackInfoReturnable<Boolean> cir) {
		if (!(entity instanceof net.minecraft.world.entity.LivingEntity) && WorldToggles.isOld(Toggles.ANYTHING_BREAKS_TURTLE_EGGS)) {
			cir.setReturnValue(true);
		}
	}

	@Inject(method = "onSand", at = @At("HEAD"), cancellable = true)
	private static void historytoggles$onlySand(net.minecraft.world.level.BlockGetter level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
		if (level.getBlockState(pos.below()).is(net.minecraft.world.level.block.Blocks.RED_SAND) && WorldToggles.isOld(Toggles.TURTLE_EGGS_ONLY_ON_SAND)) {
			cir.setReturnValue(false);
		}
	}
}

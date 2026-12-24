package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CactusBlock.class)
public abstract class CactusBlockMixin {
	/** Same check as today, minus "no liquid above". */
	@Inject(method = "canSurvive", at = @At("RETURN"), cancellable = true)
	private void historytoggles$underwater(BlockState state, LevelReader level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
		if (cir.getReturnValueZ() || !WorldToggles.isOld(Toggles.CACTUS_UNDERWATER)) {
			return;
		}
		for (Direction direction : Direction.Plane.HORIZONTAL) {
			if (level.getBlockState(pos.relative(direction)).isSolid() || level.getFluidState(pos.relative(direction)).is(FluidTags.LAVA)) {
				return;
			}
		}
		BlockState below = level.getBlockState(pos.below());
		if (below.is((CactusBlock) (Object) this) || below.is(BlockTags.SUPPORTS_CACTUS)) {
			cir.setReturnValue(true);
		}
	}
}

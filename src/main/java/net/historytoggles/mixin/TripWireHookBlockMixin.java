package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.TripWireHookBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TripWireHookBlock.class)
public abstract class TripWireHookBlockMixin {
	@Inject(method = "canSurvive", at = @At("RETURN"), cancellable = true)
	private void historytoggles$anyBlock(BlockState state, LevelReader level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValueZ() && WorldToggles.isOld(Toggles.LADDERS_ANY_BLOCK)) {
			var facing = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
			if (!level.getBlockState(pos.relative(facing.getOpposite())).isAir()) {
				cir.setReturnValue(true);
			}
		}
	}
}

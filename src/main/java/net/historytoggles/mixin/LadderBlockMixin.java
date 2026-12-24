package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.LadderBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LadderBlock.class)
public abstract class LadderBlockMixin {
	@Inject(method = "canAttachTo", at = @At("HEAD"), cancellable = true)
	private void historytoggles$anyBlock(BlockGetter level, BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
		if (!level.getBlockState(pos).isAir() && WorldToggles.isOld(Toggles.LADDERS_ANY_BLOCK)) {
			cir.setReturnValue(true);
		}
	}
}

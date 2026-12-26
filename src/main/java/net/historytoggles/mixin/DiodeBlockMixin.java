package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DiodeBlock;
import net.minecraft.world.level.block.RepeaterBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Before 1.4.4, a repeater with a delay above 1 tick dropped any pulse that ended before its delay ran out. */
@Mixin(DiodeBlock.class)
public abstract class DiodeBlockMixin {
	@Shadow
	protected abstract boolean shouldTurnOn(Level level, BlockPos pos, BlockState state);

	@Inject(method = "tick", at = @At("HEAD"), cancellable = true)
	private void historytoggles$ignoreShortPulse(BlockState state, ServerLevel level, BlockPos pos, RandomSource random, CallbackInfo ci) {
		if ((Object) this instanceof RepeaterBlock && state.getValue(RepeaterBlock.DELAY) > 1 && !state.getValue(BlockStateProperties.POWERED)
				&& !((DiodeBlock) (Object) this).isLocked(level, pos, state) && !this.shouldTurnOn(level, pos, state)
				&& WorldToggles.isOld(Toggles.REPEATERS_IGNORE_SHORT_PULSES)) {
			ci.cancel();
		}
	}
}

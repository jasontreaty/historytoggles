package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.ComparatorBlock;
import net.minecraft.world.level.block.RedstoneWireBlock;
import net.minecraft.world.level.block.RepeaterBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Before 23w35a, a shape change below (a trapdoor opening, say) didn't pop redstone off; only a real block update did.
 * Trapdoors change state without sending block updates, so redstone on them floated.
 */
@Mixin({RedstoneWireBlock.class, RepeaterBlock.class, ComparatorBlock.class})
public abstract class FloatingRedstoneMixin {
	@Inject(method = "updateShape", at = @At("RETURN"), cancellable = true)
	private void historytoggles$float(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction direction,
			BlockPos neighbourPos, BlockState neighbourState, RandomSource random, CallbackInfoReturnable<BlockState> cir) {
		if (direction == Direction.DOWN && cir.getReturnValue().isAir() && !state.isAir() && WorldToggles.isOld(Toggles.FLOATING_REDSTONE)) {
			cir.setReturnValue(state);
		}
	}
}

package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.BambooStalkBlock;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.ChorusFlowerBlock;
import net.minecraft.world.level.block.SugarCaneBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Before 1.16 a scheduled tick ran the same growth code as a random tick, which zero-tick farms forced with pistons. */
@Mixin({SugarCaneBlock.class, CactusBlock.class, BambooStalkBlock.class, ChorusFlowerBlock.class})
public abstract class ZeroTickMixin {
	@Inject(method = "tick", at = @At("TAIL"))
	private void historytoggles$zeroTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random, CallbackInfo ci) {
		if (WorldToggles.isOld(Toggles.ZERO_TICK_FARMS)) {
			BlockState now = level.getBlockState(pos);
			if (now.is(state.getBlock()) && now.isRandomlyTicking()) {
				now.randomTick(level, pos, random);
			}
		}
	}
}

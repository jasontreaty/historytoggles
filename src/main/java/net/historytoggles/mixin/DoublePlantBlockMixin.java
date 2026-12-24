package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DoublePlantBlock.class)
public abstract class DoublePlantBlockMixin {
	/** Old versions dropped the plant from the top half too when the bottom half disappeared. */
	@Inject(method = "updateShape", at = @At("RETURN"))
	private void historytoggles$doubleDrop(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction direction,
			BlockPos neighbourPos, BlockState neighbourState, RandomSource random, CallbackInfoReturnable<BlockState> cir) {
		if (state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER && direction == Direction.DOWN && cir.getReturnValue().isAir()
			&& !neighbourState.is(state.getBlock()) && level instanceof ServerLevel serverLevel && historytoggles$oldDrop(state)) {
			Block.dropResources(state.setValue(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER), serverLevel, pos);
		}
	}

	private static boolean historytoggles$oldDrop(BlockState state) {
		if (WorldToggles.isOld(Toggles.TALL_PLANT_DOUBLE_DROP) || WorldToggles.isOld(Toggles.DOUBLE_PLANT_DOUBLE_DROP)) {
			return true;
		}
		String path = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(state.getBlock()).getPath();
		boolean grass = path.equals("tall_grass") || path.equals("large_fern");
		return grass ? WorldToggles.isOld(Toggles.TALL_GRASS_DOUBLE_DROP) : WorldToggles.isOld(Toggles.TALL_FLOWER_DOUBLE_DROP);
	}
}

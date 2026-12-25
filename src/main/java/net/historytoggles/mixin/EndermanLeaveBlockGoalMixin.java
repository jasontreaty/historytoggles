package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "net.minecraft.world.entity.monster.Enderman$EndermanLeaveBlockGoal")
public abstract class EndermanLeaveBlockGoalMixin {
	@Redirect(method = "canPlaceBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;canSurvive(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;)Z"))
	private boolean historytoggles$anywhere(BlockState carried, LevelReader level, BlockPos pos) {
		return WorldToggles.isOld(Toggles.ENDERMAN_PLACE_ANYWHERE) || carried.canSurvive(level, pos);
	}

	@Redirect(method = "canPlaceBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;is(Ljava/lang/Object;)Z"))
	private boolean historytoggles$bedrock(BlockState state, Object block) {
		if (block == net.minecraft.world.level.block.Blocks.BEDROCK && WorldToggles.isOld(Toggles.ENDERMEN_PLACE_ON_BEDROCK)) {
			return false;
		}
		return state.is((net.minecraft.world.level.block.Block) block);
	}
}

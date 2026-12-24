package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.BreakDoorGoal;
import net.minecraft.world.entity.ai.goal.DoorInteractGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DoorBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(DoorInteractGoal.class)
public abstract class DoorInteractGoalMixin {
	@Redirect(method = "canUse", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/DoorBlock;isWoodenDoor(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)Z"), require = 1, allow = 2)
	private boolean historytoggles$ironDoors(Level level, BlockPos pos) {
		if ((Object) this instanceof BreakDoorGoal && WorldToggles.isOld(Toggles.ZOMBIES_BREAK_IRON_DOORS)
			&& level.getBlockState(pos).getBlock() instanceof DoorBlock) {
			return true;
		}
		return DoorBlock.isWoodenDoor(level, pos);
	}
}

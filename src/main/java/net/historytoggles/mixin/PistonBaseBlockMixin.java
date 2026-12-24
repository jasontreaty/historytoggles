package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PistonBaseBlock.class)
public abstract class PistonBaseBlockMixin {
	@Inject(method = "isPushable", at = @At("HEAD"), cancellable = true)
	private static void historytoggles$oldPushable(BlockState state, Level level, BlockPos pos, Direction direction, boolean allowDestroyable,
			Direction connectionDirection, CallbackInfoReturnable<Boolean> cir) {
		boolean old = (state.is(Blocks.OBSIDIAN) && WorldToggles.isOld(Toggles.PUSHABLE_OBSIDIAN))
			|| (state.is(Blocks.REINFORCED_DEEPSLATE) && WorldToggles.isOld(Toggles.PUSHABLE_REINFORCED_DEEPSLATE));
		if (old && pos.getY() >= level.getMinY() && pos.getY() <= level.getMaxY()
			&& !(direction == Direction.DOWN && pos.getY() == level.getMinY())
			&& !(direction == Direction.UP && pos.getY() == level.getMaxY())) {
			cir.setReturnValue(true);
		}
	}

	@Redirect(method = "isPushable", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/border/WorldBorder;isWithinBounds(Lnet/minecraft/core/BlockPos;)Z"))
	private static boolean historytoggles$ignoreBorder(WorldBorder border, BlockPos pos) {
		return border.isWithinBounds(pos) || WorldToggles.isOld(Toggles.PISTONS_IGNORE_BORDER);
	}
}

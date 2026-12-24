package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.item.FallingBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(FallingBlockEntity.class)
public abstract class FallingBlockEntityMixin {
	@ModifyVariable(method = "fall", at = @At("HEAD"), argsOnly = true)
	private static BlockState historytoggles$repairAnvil(BlockState state, Level level, BlockPos pos) {
		if ((state.is(Blocks.CHIPPED_ANVIL) || state.is(Blocks.DAMAGED_ANVIL))
			&& (WorldToggles.isOld(Toggles.FALLING_ANVILS_REPAIR) || WorldToggles.isOld(Toggles.ANVIL_RESET_ON_FALL))) {
			return Blocks.ANVIL.defaultBlockState().setValue(AnvilBlock.FACING, state.getValue(AnvilBlock.FACING));
		}
		return state;
	}
}

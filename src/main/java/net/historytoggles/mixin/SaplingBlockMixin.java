package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SaplingBlock.class)
public abstract class SaplingBlockMixin {
	@Inject(method = "isValidBonemealTarget", at = @At("HEAD"), cancellable = true)
	private void historytoggles$farmland(LevelReader level, BlockPos pos, BlockState state,
			net.minecraft.world.level.block.BonemealSource source, CallbackInfoReturnable<Boolean> cir) {
		if (level.getBlockState(pos.below()).is(Blocks.FARMLAND) && WorldToggles.isOld(Toggles.FARMLAND_SAPLING_BONEMEAL)) {
			cir.setReturnValue(false);
		}
	}
}

package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.BlockStateBase.class)
public abstract class BlockStateBaseMixin {
	@Shadow
	public abstract Block getBlock();

	@Inject(method = "isValidSpawn", at = @At("HEAD"), cancellable = true)
	private void historytoggles$oldSpawnBlocks(BlockGetter level, BlockPos pos, EntityType<?> type, CallbackInfoReturnable<Boolean> cir) {
		Block block = this.getBlock();
		if (block == Blocks.HONEY_BLOCK && WorldToggles.isOld(Toggles.HONEY_SPAWNS)) {
			cir.setReturnValue(true);
		} else if (block == Blocks.MOVING_PISTON && WorldToggles.isOld(Toggles.MOVING_BLOCK_SPAWNS)) {
			cir.setReturnValue(true);
		} else if ((block == Blocks.GLOWSTONE || block == Blocks.SEA_LANTERN) && WorldToggles.isOld(Toggles.GLOWING_BLOCK_SPAWNS)) {
			cir.setReturnValue(true);
		} else if (block == Blocks.SCAFFOLDING && WorldToggles.isOld(Toggles.SCAFFOLDING_SPAWNS)) {
			cir.setReturnValue(true);
		} else if (block == Blocks.CHORUS_FLOWER && WorldToggles.isOld(Toggles.CHORUS_FLOWER_SPAWNS)) {
			cir.setReturnValue(true);
		} else if (block == Blocks.MAGMA_BLOCK && WorldToggles.isOld(Toggles.MAGMA_SPAWNS)) {
			cir.setReturnValue(true);
		}
	}
}

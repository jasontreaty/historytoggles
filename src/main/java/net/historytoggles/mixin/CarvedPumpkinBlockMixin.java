package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CarvedPumpkinBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.pattern.BlockInWorld;
import net.minecraft.world.level.block.state.pattern.BlockPattern;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CarvedPumpkinBlock.class)
public abstract class CarvedPumpkinBlockMixin {
	/** Before 13w01b only the head blocks were used up; the body stayed in the world. */
	@Inject(method = "clearPatternBlocks", at = @At("HEAD"), cancellable = true)
	private static void historytoggles$keepBody(Level level, BlockPattern.BlockPatternMatch match, CallbackInfo ci) {
		if (!WorldToggles.isOld(Toggles.GOLEMS_KEEP_BODY)) {
			return;
		}
		for (int x = 0; x < match.getWidth(); x++) {
			for (int y = 0; y < match.getHeight(); y++) {
				for (int z = 0; z < match.getDepth(); z++) {
					BlockInWorld block = match.getBlock(x, y, z);
					BlockState state = block.getState();
					if (state.getBlock() instanceof CarvedPumpkinBlock || state.is(Blocks.WITHER_SKELETON_SKULL) || state.is(Blocks.WITHER_SKELETON_WALL_SKULL)) {
						level.setBlock(block.getPos(), Blocks.AIR.defaultBlockState(), 2);
						level.levelEvent(2001, block.getPos(), net.minecraft.world.level.block.Block.getId(state));
					}
				}
			}
		}
		ci.cancel();
	}
}

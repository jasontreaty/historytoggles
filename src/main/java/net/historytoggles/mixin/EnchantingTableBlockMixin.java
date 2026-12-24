package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EnchantingTableBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnchantingTableBlock.class)
public abstract class EnchantingTableBlockMixin {
	@Inject(method = "isValidBookShelf", at = @At("RETURN"), cancellable = true)
	private static void historytoggles$onlyAir(Level level, BlockPos pos, BlockPos offset, CallbackInfoReturnable<Boolean> cir) {
		if (cir.getReturnValueZ() && WorldToggles.isOld(Toggles.ONLY_AIR_PASSES_ENCHANT_POWER)
			&& !level.isEmptyBlock(pos.offset(offset.getX() / 2, offset.getY(), offset.getZ() / 2))) {
			cir.setReturnValue(false);
		}
	}
}

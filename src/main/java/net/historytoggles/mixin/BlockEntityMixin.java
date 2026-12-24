package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockEntity.class)
public abstract class BlockEntityMixin {
	@Inject(method = "preRemoveSideEffects", at = @At("HEAD"), cancellable = true)
	private void historytoggles$keepContents(BlockPos pos, BlockState state, CallbackInfo ci) {
		Object self = this;
		if ((self instanceof AbstractFurnaceBlockEntity || self instanceof DispenserBlockEntity) && WorldToggles.isOld(Toggles.CONTAINERS_KEEP_ITEMS)) {
			ci.cancel();
		}
	}
}

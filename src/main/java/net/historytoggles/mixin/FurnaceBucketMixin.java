package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractFurnaceBlockEntity.class)
public abstract class FurnaceBucketMixin {
	@Inject(method = "canTakeItemThroughFace", at = @At("HEAD"), cancellable = true)
	private void historytoggles$keepBucket(int slot, ItemStack stack, Direction direction, CallbackInfoReturnable<Boolean> cir) {
		if (direction == Direction.DOWN && slot == 1 && WorldToggles.isOld(Toggles.FURNACE_KEEPS_EMPTY_BUCKETS)) {
			cir.setReturnValue(false);
		}
	}
}

package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.Direction;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HopperBlockEntity.class)
public abstract class HopperBlockEntityMixin {
	@Inject(method = "canPlaceItemInContainer", at = @At("HEAD"), cancellable = true)
	private static void historytoggles$anySlot(Container container, ItemStack stack, int slot, Direction direction, CallbackInfoReturnable<Boolean> cir) {
		if (WorldToggles.isOld(Toggles.HOPPERS_ANY_SLOT)) {
			cir.setReturnValue(true);
		}
	}
}

package net.historytoggles.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Arrow.class)
public abstract class ArrowMixin {
	@WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/projectile/arrow/Arrow;setPickupItemStack(Lnet/minecraft/world/item/ItemStack;)V"))
	private void historytoggles$keepEffect(Arrow arrow, ItemStack stack, Operation<Void> original) {
		if (!WorldToggles.isOld(Toggles.TIPPED_ARROWS_KEEP_EFFECT)) {
			original.call(arrow, stack);
		}
	}
}

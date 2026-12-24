package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.FoodOnAStickItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(FoodOnAStickItem.class)
public abstract class FoodOnAStickItemMixin {
	@Redirect(method = "use", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;hurtAndConvertOnBreak(ILnet/minecraft/world/level/ItemLike;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;"))
	private ItemStack historytoggles$neverBreak(ItemStack stack, int amount, ItemLike newItem, LivingEntity owner, EquipmentSlot slot) {
		if (WorldToggles.isOld(Toggles.UNBREAKABLE_STEERING_STICKS)) {
			return stack;
		}
		return stack.hurtAndConvertOnBreak(amount, newItem, owner, slot);
	}
}

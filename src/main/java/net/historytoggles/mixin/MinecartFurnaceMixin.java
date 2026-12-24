package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.vehicle.minecart.MinecartFurnace;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MinecartFurnace.class)
public abstract class MinecartFurnaceMixin {
	@Redirect(method = "addFuel", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/tags/TagKey;)Z"))
	private boolean historytoggles$anyFuel(ItemStack stack, TagKey<Item> tag) {
		return stack.is(tag) || (!stack.isEmpty() && WorldToggles.isOld(Toggles.ANY_FURNACE_MINECART_FUEL));
	}
}

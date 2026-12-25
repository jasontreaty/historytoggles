package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Creeper.class)
public abstract class CreeperMixin {
	@Redirect(method = "mobInteract", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;shrink(I)V"))
	private void historytoggles$freeFireCharge(ItemStack stack, int amount) {
		if (!(stack.is(Items.FIRE_CHARGE) && WorldToggles.isOld(Toggles.FREE_FIRE_CHARGE_CREEPERS))) {
			stack.shrink(amount);
		}
	}

	@Redirect(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/Creeper;isAlive()Z"))
	private boolean historytoggles$explodeWhileDying(Creeper creeper) {
		return creeper.isAlive() || (!creeper.isRemoved() && creeper.getSwellDir() > 0 && WorldToggles.isOld(Toggles.DEAD_CREEPERS_EXPLODE));
	}
}

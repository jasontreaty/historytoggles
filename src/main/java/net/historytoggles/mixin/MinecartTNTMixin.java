package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.vehicle.minecart.MinecartTNT;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MinecartTNT.class)
public abstract class MinecartTNTMixin {
	@Redirect(method = "hurtServer", at = @At(value = "INVOKE", target = "isOnFire()Z", ordinal = 0))
	private boolean historytoggles$flameArrowsIgnored(AbstractArrow arrow) {
		return arrow.isOnFire() && !WorldToggles.isOld(Toggles.FLAME_ARROWS_DONT_LIGHT_TNT_CARTS);
	}
}

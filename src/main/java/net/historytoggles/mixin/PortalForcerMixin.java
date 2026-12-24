package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.level.portal.PortalForcer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(PortalForcer.class)
public abstract class PortalForcerMixin {
	@ModifyVariable(method = "findClosestPortalPosition", at = @At("STORE"), ordinal = 0)
	private int historytoggles$widerSearch(int radius) {
		return WorldToggles.isOld(Toggles.WIDER_PORTAL_SEARCH) ? radius + 1 : radius;
	}
}

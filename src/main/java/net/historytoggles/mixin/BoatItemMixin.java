package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.item.BoatItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(BoatItem.class)
public abstract class BoatItemMixin {
	@Redirect(method = "use", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/vehicle/boat/AbstractBoat;setYRot(F)V"))
	private void historytoggles$oneWay(AbstractBoat boat, float yRot) {
		boat.setYRot(WorldToggles.isOld(Toggles.BOATS_FACE_ONE_WAY) ? 0.0F : yRot);
	}
}

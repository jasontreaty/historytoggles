package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.vehicle.VehicleEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(VehicleEntity.class)
public abstract class VehicleEntityMixin {
	@Shadow
	protected abstract void destroy(ServerLevel level, DamageSource source);

	@Redirect(method = "hurtServer", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/vehicle/VehicleEntity;discard()V"))
	private void historytoggles$creativeDrops(VehicleEntity vehicle, ServerLevel level, DamageSource source, float damage) {
		if (WorldToggles.isOld(Toggles.CREATIVE_VEHICLE_DROPS)) {
			this.destroy(level, source);
		} else {
			vehicle.discard();
		}
	}

	@com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation(method = "hurtServer", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/vehicle/VehicleEntity;isInvulnerableToBase(Lnet/minecraft/world/damagesource/DamageSource;)Z"))
	private boolean historytoggles$invulnerableBreaks(VehicleEntity vehicle, DamageSource source, com.llamalad7.mixinextras.injector.wrapoperation.Operation<Boolean> original) {
		if (WorldToggles.isOld(Toggles.INVULNERABLE_BOATS_BREAK)) {
			return false;
		}
		return original.call(vehicle, source);
	}
}

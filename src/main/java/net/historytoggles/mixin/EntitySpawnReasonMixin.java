package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.EntitySpawnReason;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntitySpawnReason.class)
public abstract class EntitySpawnReasonMixin {
	@Inject(method = "ignoresLightRequirements", at = @At("HEAD"), cancellable = true)
	private static void historytoggles$spawnersIgnoreLight(EntitySpawnReason reason, CallbackInfoReturnable<Boolean> cir) {
		if (reason == EntitySpawnReason.SPAWNER && WorldToggles.isOld(Toggles.SPAWNERS_IGNORE_LIGHT)) {
			cir.setReturnValue(true);
		}
	}
}

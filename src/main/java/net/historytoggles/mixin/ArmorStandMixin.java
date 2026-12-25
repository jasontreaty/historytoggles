package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.decoration.ArmorStand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArmorStand.class)
public abstract class ArmorStandMixin {
	@Inject(method = "thunderHit", at = @At("HEAD"))
	private void historytoggles$lightning(ServerLevel level, LightningBolt bolt, CallbackInfo ci) {
		if (WorldToggles.isOld(Toggles.LIGHTNING_BREAKS_ARMOR_STANDS)) {
			ArmorStand self = (ArmorStand) (Object) this;
			self.igniteForSeconds(8.0F);
			self.hurtServer(level, self.damageSources().lightningBolt(), 5.0F);
		}
	}
}

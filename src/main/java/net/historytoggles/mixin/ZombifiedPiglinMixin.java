package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ZombifiedPiglin.class)
public abstract class ZombifiedPiglinMixin {
	/** Before 1.21.5, an angry zombified piglin kept counting as hurt by the player it was angry at. */
	@Inject(method = "customServerAiStep", at = @At("TAIL"))
	private void historytoggles$keepPlayerCredit(ServerLevel level, CallbackInfo ci) {
		ZombifiedPiglin self = (ZombifiedPiglin) (Object) this;
		if (WorldToggles.isOld(Toggles.PIGLIN_PLAYER_LOOT) && self.isAngry()) {
			LivingEntity target = self.getTarget();
			if (target instanceof Player player) {
				self.setLastHurtByPlayer(player, 100);
			}
		}
	}
}

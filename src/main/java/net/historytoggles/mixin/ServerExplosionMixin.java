package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ServerExplosion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ServerExplosion.class)
public abstract class ServerExplosionMixin {
	@Redirect(method = "hurtEntities", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;isPushedByExplosions()Z"))
	private boolean historytoggles$noPlayerKnockback(Entity entity) {
		if (entity instanceof Player && WorldToggles.isOld(Toggles.NO_EXPLOSION_KNOCKBACK)) {
			return false;
		}
		if (entity instanceof Player player && player.isCreative() && WorldToggles.isOld(Toggles.CREATIVE_NO_EXPLOSION_PUSH)) {
			return false;
		}
		return entity.isPushedByExplosions();
	}
}

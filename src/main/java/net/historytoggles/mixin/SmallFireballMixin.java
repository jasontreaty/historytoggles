package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.projectile.hurtingprojectile.SmallFireball;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(SmallFireball.class)
public abstract class SmallFireballMixin {
	@Redirect(method = "onHitBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/gamerules/GameRules;get(Lnet/minecraft/world/level/gamerules/GameRule;)Ljava/lang/Object;"))
	private Object historytoggles$fireAnyway(GameRules rules, GameRule<?> rule) {
		if (rule == GameRules.MOB_GRIEFING && WorldToggles.isOld(Toggles.FIREBALL_FIRE_IGNORES_GRIEFING)) {
			return Boolean.TRUE;
		}
		return rules.get(rule);
	}
}

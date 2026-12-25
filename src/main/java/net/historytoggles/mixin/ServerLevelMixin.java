package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin {
	@Redirect(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;isRaining()Z", ordinal = 0))
	private boolean historytoggles$alwaysReset(ServerLevel level) {
		return level.isRaining() || WorldToggles.isOld(Toggles.SLEEP_ALWAYS_RESETS_WEATHER);
	}

	@Redirect(method = "tickThunder", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/gamerules/GameRules;get(Lnet/minecraft/world/level/gamerules/GameRule;)Ljava/lang/Object;"))
	private Object historytoggles$trapsIgnoreRule(net.minecraft.world.level.gamerules.GameRules rules, net.minecraft.world.level.gamerules.GameRule<?> rule) {
		if (rule == net.minecraft.world.level.gamerules.GameRules.SPAWN_MOBS && WorldToggles.isOld(Toggles.SKELETON_TRAPS_IGNORE_RULE)) {
			return Boolean.TRUE;
		}
		return rules.get(rule);
	}
}

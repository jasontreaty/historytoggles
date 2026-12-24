package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "net.minecraft.world.entity.monster.Silverfish$SilverfishMergeWithStoneGoal")
public abstract class SilverfishMergeWithStoneGoalMixin {
	@Redirect(method = "canUse", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/gamerules/GameRules;get(Lnet/minecraft/world/level/gamerules/GameRule;)Ljava/lang/Object;"))
	private Object historytoggles$ignoreGriefing(GameRules rules, GameRule<?> rule) {
		if (rule == GameRules.MOB_GRIEFING && (WorldToggles.isOld(Toggles.SILVERFISH_IGNORE_GRIEFING) || WorldToggles.isOld(Toggles.SILVERFISH_ENTER_BLOCKS))) {
			return Boolean.TRUE;
		}
		return rules.get(rule);
	}
}

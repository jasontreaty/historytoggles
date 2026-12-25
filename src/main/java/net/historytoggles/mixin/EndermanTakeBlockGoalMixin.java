package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(targets = "net.minecraft.world.entity.monster.Enderman$EndermanTakeBlockGoal")
public abstract class EndermanTakeBlockGoalMixin {
	@ModifyVariable(method = "tick", at = @At("STORE"), ordinal = 0)
	private boolean historytoggles$throughWalls(boolean reachable) {
		return reachable || WorldToggles.isOld(Toggles.ENDERMEN_TAKE_THROUGH_WALLS);
	}
}

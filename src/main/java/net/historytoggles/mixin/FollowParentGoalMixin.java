package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.animal.Animal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(FollowParentGoal.class)
public abstract class FollowParentGoalMixin {
	@Redirect(method = "canContinueToUse", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Animal;getAge()I"))
	private int historytoggles$keepFollowing(Animal animal) {
		return WorldToggles.isOld(Toggles.ADULTS_FOLLOW_PARENTS) ? -1 : animal.getAge();
	}
}

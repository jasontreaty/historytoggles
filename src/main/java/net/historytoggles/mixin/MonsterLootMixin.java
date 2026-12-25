package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.zombie.Zombie;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Monster.class)
public abstract class MonsterLootMixin {
	private boolean historytoggles$oldBaby() {
		return (Object) this instanceof Zombie zombie && zombie.isBaby() && WorldToggles.isOld(Toggles.BABY_ZOMBIES_NO_LOOT);
	}

	@Inject(method = "shouldDropExperience", at = @At("HEAD"), cancellable = true)
	private void historytoggles$noXp(CallbackInfoReturnable<Boolean> cir) {
		if (historytoggles$oldBaby()) {
			cir.setReturnValue(false);
		}
	}

	@Inject(method = "shouldDropLoot", at = @At("HEAD"), cancellable = true)
	private void historytoggles$noLoot(ServerLevel level, CallbackInfoReturnable<Boolean> cir) {
		if (historytoggles$oldBaby()) {
			cir.setReturnValue(false);
		}
	}
}

package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.cow.Cow;
import net.minecraft.world.entity.animal.cow.MushroomCow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Animal.class)
public abstract class AnimalMixin {
	@Inject(method = "canMate", at = @At("HEAD"), cancellable = true)
	private void historytoggles$cowMooshroom(Animal partner, CallbackInfoReturnable<Boolean> cir) {
		Animal self = (Animal) (Object) this;
		boolean mixedPair = (self instanceof Cow && partner instanceof MushroomCow) || (self instanceof MushroomCow && partner instanceof Cow);
		if (mixedPair && WorldToggles.isOld(Toggles.COW_MOOSHROOM_BREEDING)) {
			cir.setReturnValue(self.isInLove() && partner.isInLove());
		}
	}

	@org.spongepowered.asm.mixin.injection.Redirect(method = "finalizeSpawnChildFromBreeding", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/gamerules/GameRules;get(Lnet/minecraft/world/level/gamerules/GameRule;)Ljava/lang/Object;"))
	private Object historytoggles$breedingXp(net.minecraft.world.level.gamerules.GameRules rules, net.minecraft.world.level.gamerules.GameRule<?> rule) {
		if (rule == net.minecraft.world.level.gamerules.GameRules.MOB_DROPS && WorldToggles.isOld(Toggles.BREEDING_XP_IGNORES_LOOT_RULE)) {
			return Boolean.TRUE;
		}
		return rules.get(rule);
	}
}

package net.historytoggles.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.cow.MushroomCow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MushroomCow.class)
public abstract class MushroomCowMixin {
	/** A mooshroom bred with a plain cow has a mooshroom calf, without the variant mix that needs two mooshrooms. */
	@Inject(method = "getBreedOffspring", at = @At("HEAD"), cancellable = true)
	private void historytoggles$mixedCalf(ServerLevel level, AgeableMob partner, CallbackInfoReturnable<MushroomCow> cir) {
		if (!(partner instanceof MushroomCow)) {
			cir.setReturnValue(EntityTypes.MOOSHROOM.create(level, EntitySpawnReason.BREEDING));
		}
	}
}

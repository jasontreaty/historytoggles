package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.level.dimension.end.EnderDragonFight;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EnderDragonFight.class)
public abstract class EnderDragonFightMixin {
	@Redirect(method = "setDragonKilled", at = @At(value = "FIELD", target = "Lnet/minecraft/world/level/dimension/end/EnderDragonFight;hasPreviouslyKilledDragon:Z", opcode = org.objectweb.asm.Opcodes.GETFIELD))
	private boolean historytoggles$eggEveryTime(EnderDragonFight fight) {
		return !WorldToggles.isOld(Toggles.DRAGON_EGG_EVERY_KILL) && ((EnderDragonFightAccessor) fight).historytoggles$previouslyKilled();
	}
}

package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {
	@Shadow
	public abstract EntityType<?> getType();

	@Inject(method = "fireImmune", at = @At("HEAD"), cancellable = true)
	private void historytoggles$netherMobsBurn(CallbackInfoReturnable<Boolean> cir) {
		EntityType<?> type = this.getType();
		if ((type == EntityTypes.ZOMBIFIED_PIGLIN || type == EntityTypes.GHAST) && WorldToggles.isOld(Toggles.NETHER_MOBS_BURN)) {
			cir.setReturnValue(false);
		}
	}
}

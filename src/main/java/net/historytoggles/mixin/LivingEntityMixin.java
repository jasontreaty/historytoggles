package net.historytoggles.mixin;

import java.util.Optional;
import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
	@Inject(method = "applyItemBlocking", at = @At("HEAD"), cancellable = true)
	private void historytoggles$oldShieldGaps(ServerLevel level, DamageSource source, float damage, CallbackInfoReturnable<Optional<Float>> cir) {
		Entity direct = source.getDirectEntity();
		if (direct instanceof PrimedTnt && WorldToggles.isOn(Toggles.SHIELDS_IGNORE_TNT)) {
			cir.setReturnValue(Optional.empty());
		} else if ((direct instanceof EndCrystal || direct instanceof LargeFireball || source.is(DamageTypes.BAD_RESPAWN_POINT))
			&& WorldToggles.isOn(Toggles.SHIELDS_IGNORE_OTHER_EXPLOSIONS)) {
			cir.setReturnValue(Optional.empty());
		}
	}
}

package net.historytoggles.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.monster.Enderman;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Enderman.class)
public abstract class EndermanMixin {
	@WrapOperation(method = "hurtServer", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/Enderman;teleport()Z"))
	private boolean historytoggles$burningStay(Enderman enderman, Operation<Boolean> original, @Local(argsOnly = true) DamageSource source) {
		if (source.is(DamageTypeTags.IS_FIRE) && WorldToggles.isOld(Toggles.BURNING_ENDERMEN_STAY)) {
			return false;
		}
		return original.call(enderman);
	}
}
